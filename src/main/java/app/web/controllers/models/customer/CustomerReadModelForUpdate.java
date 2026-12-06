package app.web.controllers.models.customer;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({ "mobile", "email", "mailingAddress" })
public class CustomerReadModelForUpdate extends CustomerModel {
	
}
