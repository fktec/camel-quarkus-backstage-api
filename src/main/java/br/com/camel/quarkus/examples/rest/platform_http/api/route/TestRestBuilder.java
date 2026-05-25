package br.com.camel.quarkus.examples.rest.platform_http.api.route;


import org.apache.camel.builder.RouteBuilder;

import br.com.camel.quarkus.examples.rest.platform_http.route.TestRoute;
import jakarta.inject.Named;


@Named
public class TestRestBuilder extends RouteBuilder {
	
	@Override
	public void configure() throws Exception {
		
		rest("/test")
		
		.get("/response/json")
			.routeId("rest.test.response")
			.to(TestRoute.RESPONSE_JSON_URI)
		;
		
	}
	
}	
