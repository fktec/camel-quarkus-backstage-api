package br.com.camel.quarkus.examples.rest.platform_http.route;

import java.text.MessageFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import br.com.camel.quarkus.examples.rest.platform_http.domain.DateExamples;
import br.com.camel.quarkus.examples.rest.platform_http.domain.Examples;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TestRoute extends RouteBuilder {
	
	public static final String LOG_MESSAGE_URI = "direct:log-message";
	public static final String GENERATE_EXAMPLES_URI = "direct:generate-examples";
	public static final String RESPONSE_JSON_URI = "direct:test-response-json";
	
	@ConfigProperty(name = "env-string") 
	private String envString;
	@ConfigProperty(name = "env-integer")	
	private Integer envInteger;
	@ConfigProperty(name = "env-double")	
	private Double envDouble;
	@ConfigProperty(name = "env-boolean") 
	private Boolean envBoolean;
	@ConfigProperty(name = "env-environment") 
	private String envEnvironment;
	@ConfigProperty(name = "list-size-default") 
	private Integer listSizeDefault;

	@Override
	public void configure() throws Exception {
		
		from(RESPONSE_JSON_URI)
			.routeId("test-response-json")
			.to(GENERATE_EXAMPLES_URI)
			.wireTap(LOG_MESSAGE_URI)
		.end();
		
		from(GENERATE_EXAMPLES_URI)
			.routeId("generate-examples")
			.process(ex -> {
				Examples payloadExample = Examples.of()
					.setText("Casa, Coração, Mídia -*$%@!#!@$%, \n teste de caracteres especiais, êÉã")
					.setDates(DateExamples.of()
							.addDateTime(new Date())
					)
					.addEnv("env-string", envString)
					.addEnv("env-integer", envInteger)
					.addEnv("env-double", envDouble)
					.addEnv("env-boolean", envBoolean)
					.addEnv("env-environment", envEnvironment)
					.addEnv("env-custom", MessageFormat.format("{0}-{1} {2}", ex.getIn().getHeader("custom"), ex.getIn().getHeader("COMPLEMENT"), ex.getIn().getHeader("id")));
				
				Examples payloadExampleItem = Examples.of(payloadExample);
				List<Examples> items = new ArrayList<Examples>();
				items.add(payloadExampleItem);
				items.add(payloadExampleItem);
				items.add(payloadExampleItem);
				payloadExample.addItems(items);
				
				ex.getIn().setBody(payloadExample);
			})
		.end();
		
		from(LOG_MESSAGE_URI)
			.routeId("log-message")
			.filter(body().isNotNull())
				.marshal().json(JsonLibrary.Jackson, true)
				.log("# QUARKUS - BODY >>\n${body}")
			.end()
		.end();
	}
	
}
