package app.web.controllers.validators;

import java.util.LinkedHashMap;

import org.springframework.stereotype.Component;

import app.web.controllers.models.customer.BorrowedLoanCreateModel;
import app.web.controllers.models.customer.CustomerCreateModel;
import app.web.controllers.models.customer.CustomerUpdateModel;
import app.web.controllers.models.customer.InitiatedTransactionCreateModel;
import app.web.controllers.models.customer.IssuedBankCardCreateModel;

@Component
public class CustomerValidator extends WebValidator {
	
	public void validateCustomerCreateModel(CustomerCreateModel customerCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(customerCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateIssuedBankCardCreateModel(IssuedBankCardCreateModel issuedBankCardCreateModel) {

		LinkedHashMap<String, String> errors = initializeModelValidation(issuedBankCardCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateBorrowedLoanCreateModel(BorrowedLoanCreateModel borrowedLoanCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(borrowedLoanCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateInitiatedTransactionCreateModel(InitiatedTransactionCreateModel initiatedTransactionCreateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(initiatedTransactionCreateModel);
		
		finalizeValidation(errors);
	}
	
	public void validateCustomerUpdateModel(CustomerUpdateModel customerUpdateModel) {
		
		LinkedHashMap<String, String> errors = initializeModelValidation(customerUpdateModel);
		
		finalizeValidation(errors);
	}
	
}
