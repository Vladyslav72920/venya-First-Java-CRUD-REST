package com.example.crud.api;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/** GET /api/info - basic information about the application. No authentication. */
@RestController
public class InfoController {

	/** JSON response; record components become the JSON field names. */
	public record InfoResponse(String studentId, String applicationName, String version) {
	}

	private final InfoResponse info;

	// values come from application.properties
	public InfoController(@Value("${app.student-id}") String studentId,
			@Value("${spring.application.name}") String applicationName,
			@Value("${app.version}") String version) {
		this.info = new InfoResponse(studentId, applicationName, version);
	}

	@GetMapping("/api/info")
	public InfoResponse info() {
		return info;
	}
}
