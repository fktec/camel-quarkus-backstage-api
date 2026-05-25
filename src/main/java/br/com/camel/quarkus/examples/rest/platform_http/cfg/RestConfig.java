package br.com.camel.quarkus.examples.rest.platform_http.cfg;

import org.apache.camel.PropertyInject;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class RestConfig extends RouteBuilder {
	
	@PropertyInject("app.context.name")
	private String appContextName;
	
	@PropertyInject("api-docs.host")
	private String apiDocsHost;
	
	@PropertyInject("api-docs.port")
	private String apiDocsPort;
	
	@Override
	public void configure() throws Exception 
	{
		restConfiguration()
			.contextPath("/" + appContextName)
			.apiContextPath("/openapi.yaml")
	            .apiProperty("api.title", appContextName)
	            .apiProperty("api.version", "1.0.0")
	            .apiProperty("host", apiDocsHost + ":" + apiDocsPort)
	            .apiProperty("cors", "true")
	            .apiProperty("schemes", "http")
	        .enableCORS(true)
			.component("platform-http")
	        .bindingMode(RestBindingMode.json)
	        .skipBindingOnErrorCode(false)
        ;
		
		log.info("restConfiguration aplicado com sucesso.");
	}
	
}
