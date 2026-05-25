package br.com.camel.quarkus.examples.rest.platform_http.domain;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

@JsonInclude(value = Include.NON_EMPTY)
public class Examples {

	private String text;
	private Map<String, Object> envs;
	private DateExamples dates;
	private List<Examples> items;
	
	public static Examples of() {
		return new Examples();
	}
	
	public static Examples of(Examples examples) {
		return Examples.of()
				.setText(examples.getText())
				.setDates(examples.getDates())
				.setEnvs(examples.getEnvs());
	}
	
	public String getText() {
		return text;
	}
	public Examples setText(String text) {
		this.text = text;
		return this;
	}
	
	public Map<String, Object> getEnvs() {
		return envs;
	}
	public Examples setEnvs(Map<String, Object> envs) {
		this.envs = envs;
		return this;
	}
	public Examples addEnv(String key, Object value) {
		if (this.getEnvs() == null) this.setEnvs(new HashMap<>());
		this.getEnvs().put(key, value);
		return this;
	}

	public DateExamples getDates() {
		return dates;
	}
	public Examples setDates(DateExamples dates) {
		this.dates = dates;
		return this;
	}

	public List<Examples> getItems() {
		return items;
		
	}
	public Examples addItems(List<Examples> items) {
		this.items = items;
		return this;
	}

}
