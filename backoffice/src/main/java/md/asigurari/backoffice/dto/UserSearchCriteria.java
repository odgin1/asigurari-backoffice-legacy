package md.asigurari.backoffice.dto;

import lombok.Builder;
import lombok.Value;
import org.springframework.util.StringUtils;

@Value
@Builder
public class UserSearchCriteria {
    String username;
    String email;
    String lastName;
    String firstName;

    public boolean isEmpty() {
        return !StringUtils.hasText(username)
                && !StringUtils.hasText(email)
                && !StringUtils.hasText(lastName)
                && !StringUtils.hasText(firstName);
    }
}
