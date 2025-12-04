package md.asigurari.backoffice;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class AuthentikPasswordSetter {

  private final String apiToken;
  // e.g. http://localhost:9000/api/v3
  private final String baseApiUrl;
  private final String initialPassword;
  private final RestTemplate restTemplate;

  public AuthentikPasswordSetter(String baseApiUrl, String apiToken, String initialPassword) {
    this.baseApiUrl = baseApiUrl.endsWith("/") ? baseApiUrl.substring(0, baseApiUrl.length() - 1) : baseApiUrl;
    this.apiToken = apiToken;
    this.initialPassword = initialPassword;
    this.restTemplate = new RestTemplate();
  }

  public void processCsv(String csvFilePath) {
    int total = 0;
    int success = 0;
    int fail = 0;
    int notFound = 0;

    try (BufferedReader br = getBr(csvFilePath)) {
      String line;

      // skip header
      br.readLine();

      while ((line = br.readLine()) != null) {
        if (line.trim().isEmpty()) continue;

        total++;

        String[] parts = line.split(";");
        if (parts.length < 6) {
          System.out.println("[WARN] Invalid CSV line: " + line);
          fail++;
          continue;
        }

        String username = parts[4].trim();  // UserName
        String email = parts[5].trim();     // Email

        System.out.println("[" + total + "] Setting password for: " + username + " (" + email + ")");

        String userPk = lookupUserPk(username);
        if (userPk == null) {
          System.out.println("  -> ERROR: user not found.");
          notFound++;
          fail++;
          continue;
        }

        System.out.println("  -> Resolved pk = " + userPk);

        boolean ok = setPassword(userPk, initialPassword);
        if (ok) {
          System.out.println("  -> OK");
          success++;
        } else {
          System.out.println("  -> ERROR setting password");
          fail++;
        }

        System.out.println();
      }

    } catch (Exception e) {
      e.printStackTrace();
    }

    System.out.println("====================================================");
    System.out.println("Finished processing CSV");
    System.out.println("Total processed:   " + total);
    System.out.println("Successfully set:  " + success);
    System.out.println("Failed:            " + fail);
    System.out.println("Not found:         " + notFound);
  }

  private static BufferedReader getBr(String csvFilePath) throws FileNotFoundException {
    ClassLoader classloader = Thread.currentThread().getContextClassLoader();
    InputStream is = classloader.getResourceAsStream(csvFilePath);
    if (is == null) {
      throw new FileNotFoundException("CSV resource not found on classpath: " + csvFilePath);
    }
    InputStreamReader streamReader = new InputStreamReader(is, StandardCharsets.UTF_8);
    return new BufferedReader(streamReader);
  }

  private String lookupUserPk(String username) {
    try {
      String url = baseApiUrl + "/core/users/?username=" + username;

      HttpHeaders headers = new HttpHeaders();
      headers.setBearerAuth(apiToken);
      headers.setAccept(java.util.List.of(MediaType.APPLICATION_JSON));

      HttpEntity<Void> entity = new HttpEntity<>(headers);

      ResponseEntity<String> response = restTemplate.exchange(
        url,
        HttpMethod.GET,
        entity,
        String.class
      );

      if (!response.getStatusCode().is2xxSuccessful()) {
//        System.err.println("lookupUserPk ERROR HTTP " + response.getStatusCodeValue() + " for " + url);
        System.err.println(response.getBody());
        return null;
      }

      String body = response.getBody();
      if (body == null || !body.contains("\"results\"") || !body.contains("\"pk\"")) {
        return null;
      }

      int resultsIndex = body.indexOf("\"results\"");
      int pkIndex = body.indexOf("\"pk\"", resultsIndex);
      if (pkIndex == -1) {
        return null;
      }

      int colonIndex = body.indexOf(":", pkIndex);
      if (colonIndex == -1) {
        return null;
      }

      int i = colonIndex + 1;
      int len = body.length();
      while (i < len && Character.isWhitespace(body.charAt(i))) {
        i++;
      }

      StringBuilder pkBuilder = new StringBuilder();
      while (i < len && Character.isDigit(body.charAt(i))) {
        pkBuilder.append(body.charAt(i));
        i++;
      }

      String pk = pkBuilder.toString().trim();
      return pk.isEmpty() ? null : pk;

    } catch (Exception e) {
      System.err.println("lookupUserPk ERROR: " + e.getMessage());
      return null;
    }
  }

  private boolean setPassword(String userPk, String password) {
    try {
      String url = baseApiUrl + "/core/users/" + userPk + "/set_password/";

      // Build the exact JSON that works with curl
      String json = "{\"password\":\"" + password.replace("\"", "\\\"") + "\"}";

      HttpHeaders headers = new HttpHeaders();
      headers.setBearerAuth(apiToken);
      headers.setContentType(MediaType.APPLICATION_JSON);
      headers.setAccept(java.util.List.of(MediaType.ALL));

      HttpEntity<String> entity = new HttpEntity<>(json, headers);

      System.out.println("  -> POST " + url);
      System.out.println("  -> Body: " + json);

      ResponseEntity<String> response = restTemplate.exchange(
        url,
        HttpMethod.POST,
        entity,
        String.class
      );

      if (!response.getStatusCode().is2xxSuccessful()) {
//        System.err.println("setPassword ERROR HTTP " + response.getStatusCodeValue() + " for " + url);
        System.err.println("Response: " + response.getBody());
        return false;
      }

      return true;

    } catch (Exception e) {
      System.err.println("setPassword ERROR: " + e.getMessage());
      return false;
    }
  }

  public static void main(String[] args) {
    String baseApiUrl = "http://localhost:9000/api/v3";
    String token = "dX48sEe60P76N3cvRBl8bjfk2vneCTaXQ92LdbqvqGLzWBWd3J77NadxKo9H";
    String csv = "users.csv";

    String initialPassword = "SchimbaMa123!";

    AuthentikPasswordSetter setter =
      new AuthentikPasswordSetter(baseApiUrl, token, initialPassword);

    setter.processCsv(csv);
  }
}
