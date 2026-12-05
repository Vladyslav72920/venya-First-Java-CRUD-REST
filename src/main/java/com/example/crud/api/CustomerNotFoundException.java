package com.example.crud.api;

/** Thrown when a customer id does not exist. Mapped to HTTP 404 by {@link GlobalExceptionHandler}. */
public class CustomerNotFoundException extends RuntimeException {

	public CustomerNotFoundException(Long id) {
		super("Customer with id " + id + " not found");
	}
}
