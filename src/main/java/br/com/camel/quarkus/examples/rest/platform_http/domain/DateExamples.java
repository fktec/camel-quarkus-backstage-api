package br.com.camel.quarkus.examples.rest.platform_http.domain;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

public class DateExamples {

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXX", timezone = "America/Sao_Paulo")
	private Date dateTimeBrazil;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd'T'HH:mm:ss.SSSXX", timezone = "UTC")
	private Date dateTimeUtc;
	
	public static DateExamples of() {
		return new DateExamples();
	}

	public Date getDateTimeBrazil() {
		return dateTimeBrazil;
	}
	public DateExamples setDateTimeBrazil(Date dateTime) {
		this.dateTimeBrazil = dateTime;
		return this;
	}
	
	public Date getDateTimeUtc() {
		return dateTimeUtc;
	}
	public DateExamples setDateTimeUtc(Date dateTime) {
		this.dateTimeUtc = dateTime;
		return this;
	}
	
	public DateExamples addDateTime(Date dateTime) {
		this.dateTimeUtc = dateTime;
		this.dateTimeBrazil = dateTime;
		return this;
	}

}
