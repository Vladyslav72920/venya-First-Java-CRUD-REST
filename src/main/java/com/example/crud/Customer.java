package com.example.crud;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/**
 * JPA entity = one row in the CUSTOMER table.
 * The same class is used by the Vaadin UI and by the REST API (as JSON).
 * The validation annotations are checked by the REST API (@Valid),
 * by the Vaadin form (BeanValidationBinder) and by Hibernate before saving.
 */
@Entity
public class Customer {

	@Id
	@GeneratedValue
	private Long id;

	@NotBlank(message = "First name is required")
	private String firstName;

	@NotBlank(message = "Last name is required")
	private String lastName;

	@NotBlank(message = "Email is required")
	@Email(message = "Email must be a valid email address")
	private String email;

	protected Customer() {
	}

	public Customer(String firstName, String lastName) {
		this(firstName, lastName, null);
	}

	public Customer(String firstName, String lastName, String email) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
	}

	public Long getId() {
		return id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return String.format("Customer[id=%d, firstName='%s', lastName='%s', email='%s']", id,
				firstName, lastName, email);
	}

}
