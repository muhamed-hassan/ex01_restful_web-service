package app.persistence.repositories;

import java.util.LinkedHashSet;

import javax.persistence.Tuple;

import org.springframework.stereotype.Repository;

import app.persistence.entities.Customer;
import app.web.controllers.models.customer.CustomerUpdateModel;
import lib.persistence.repositories.BaseRepository;

@Repository
public class CustomerRepository extends BaseRepository<Customer> {
	
	public Tuple findDetailedViewOfCustomerInformation(int customerId) {
		
		LinkedHashSet<String> pathsOfFields = new LinkedHashSet<String>();
		pathsOfFields.add("customer.name");
		pathsOfFields.add("customer.nationalId");
		pathsOfFields.add("customer.dateOfBirth");
		pathsOfFields.add("customer.contactInformation.mobile");
		pathsOfFields.add("customer.contactInformation.email");
		pathsOfFields.add("customer.contactInformation.mailingAddress");
		pathsOfFields.add("customer.bankAccountInformation.accountNumber");
		pathsOfFields.add("customer.bankAccountInformation.balance");
		pathsOfFields.add("customer.joinedOn");
		
		Tuple rawRecord = findById(customerId, pathsOfFields);		
		return rawRecord;
	}
	
	public Tuple findUpdateViewOfCustomerInformation(int customerId) {
		
		LinkedHashSet<String> pathsOfFields = new LinkedHashSet<String>();
		pathsOfFields.add("customer.contactInformation.mobile");
		pathsOfFields.add("customer.contactInformation.email");
		pathsOfFields.add("customer.contactInformation.mailingAddress");
		
		Tuple rawRecord = findById(customerId, pathsOfFields);		
		return rawRecord;
	}
	
	public Customer findByAccountNumber(String accountNumber) {
		
		String query = "SELECT customer " + 
					   "FROM   Customer customer " +
					   "WHERE  customer.bankAccountInformation.accountNumber = :accountNumberParam";

		Customer loadedCustomer = entityManager.createQuery(query, Customer.class)
												.setParameter("accountNumberParam", accountNumber)
												.getSingleResult();	
		return loadedCustomer;
	}
	
	public void update(int customerId, CustomerUpdateModel customerUpdateModel) {
		
		LinkedHashSet<String> pathsOfFields = new LinkedHashSet<String>();
		pathsOfFields.add("customer.contactInformation.mobile");
		pathsOfFields.add("customer.contactInformation.email");
		pathsOfFields.add("customer.contactInformation.mailingAddress");
		
		updateById(customerId, pathsOfFields, customerUpdateModel);		
	}

}
