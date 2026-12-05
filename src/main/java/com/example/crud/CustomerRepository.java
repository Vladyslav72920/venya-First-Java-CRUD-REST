package com.example.crud;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Spring Data generates the implementation at runtime.
 * The SQL query is derived from the method name.
 */
public interface CustomerRepository extends JpaRepository<Customer, Long> {

	/** Used by the Vaadin filter field. */
	List<Customer> findByLastNameStartsWithIgnoreCase(String lastName);

	/** Used by GET /api/customers?name=... (first OR last name contains the text, case-insensitive). */
	List<Customer> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName,
			String lastName);
}
