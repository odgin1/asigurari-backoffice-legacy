package md.asigurari.backoffice.config;

import com.odgi.broker.RcaTokenHolderServiceImpl;
import com.odgi.broker.services.GreenCardDataService;
import com.odgi.broker.services.RcaDataService;
import com.odgi.broker.services.RcaTokenHolderService;
import com.odgi.broker.wsdl.GreenCardDataServicePort;
import com.odgi.broker.wsdl.RcaDataServicePort;
import com.odgi.broker.wsdl.RcaTokenHandler;
import md.rcaapi.generated.RcaExportService;
import md.rcaapi.generated.RcaExportServiceSoap;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.CustomizableThreadFactory;

import java.util.concurrent.Executors;

@Configuration
public class RcaAdapterConfiguration {

  @Bean
  public RcaExportServiceSoap rcaExportServiceSoap() {
    return new RcaExportService().getRcaExportServiceSoap();
  }

  @Bean(destroyMethod = "stop")
  public RcaTokenHandler rcaTokenHandler(
    RcaExportServiceSoap rcaExportServiceSoap,
    @Value("${rca.token.lifetime-seconds:55}") long tokenLifetimeSeconds
  ) {
    RcaTokenHandler handler = new RcaTokenHandler(
      tokenLifetimeSeconds,
      rcaExportServiceSoap,
      Executors.newSingleThreadScheduledExecutor(new CustomizableThreadFactory("rca-token-handler-"))
    );
    handler.startTokenManagement();
    handler.startRenewal();
    return handler;
  }

  @Bean
  public RcaDataService rcaDataService(RcaTokenHandler tokenHolder, RcaExportServiceSoap rcaExportServiceSoap) {
    return new RcaDataServicePort(tokenHolder, rcaExportServiceSoap);
  }

  @Bean
  public GreenCardDataService greenCardDataService(RcaTokenHandler tokenHolder, RcaExportServiceSoap rcaExportServiceSoap) {
    return new GreenCardDataServicePort(tokenHolder, rcaExportServiceSoap);
  }

  @Bean
  public RcaTokenHolderService rcaTokenHolderService(RcaTokenHandler handler) {
    return new RcaTokenHolderServiceImpl(handler);
  }
}
