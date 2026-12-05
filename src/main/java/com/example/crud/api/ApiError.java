package com.example.crud.api;

import java.time.LocalDateTime;
import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

/**
 * JSON body for every error of the REST API.
 * fieldErrors is only present for validation errors (null fields are not written to JSON).
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiError(
		LocalDateTime timestamp,
		int status,
		String error,
		String message,
		String path,
		Map<String, String> fieldErrors) {
}
