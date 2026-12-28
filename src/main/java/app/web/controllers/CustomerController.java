package app.web.controllers;

import javax.persistence.Tuple;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

import app.domain.CustomerService;
import app.persistence.entities.BorrowedLoan;
import app.persistence.entities.Customer;
import app.persistence.entities.InitiatedTransaction;
import app.persistence.entities.IssuedBankCard;
import app.web.controllers.models.customer.BorrowedLoanCreateModel;
import app.web.controllers.models.customer.CustomerCreateModel;
import app.web.controllers.models.customer.CustomerReadModelForUpdate;
import app.web.controllers.models.customer.CustomerUpdateModel;
import app.web.controllers.models.customer.DetailedViewOfCustomerReadModel;
import app.web.controllers.models.customer.InitiatedTransactionCreateModel;
import app.web.controllers.models.customer.IssuedBankCardCreateModel;
import app.web.controllers.transformers.BorrowedLoanTransformer;
import app.web.controllers.transformers.CustomerTransformer;
import app.web.controllers.transformers.InitiatedTransactionTransformer;
import app.web.controllers.transformers.IssuedBankCardTransformer;
import app.web.controllers.validators.CustomerValidator;

@RequestMapping("customers")
@RestController
public class CustomerController {

	@Autowired
	private CustomerValidator customerValidator;
	
	@Autowired
	private CustomerTransformer customerTransformer;
	
	@Autowired
	private IssuedBankCardTransformer issuedBankCardTransformer;
	
	@Autowired
	private BorrowedLoanTransformer borrowedLoanTransformer;
	
	@Autowired
	private InitiatedTransactionTransformer initiatedTransactionTransformer;
	
	@Autowired
	private CustomerService customerService;
	
	@RequestMapping(method = RequestMethod.POST)
	public ResponseEntity<Object> openBankAccount(@RequestBody CustomerCreateModel customerCreateModel) {
		
		customerValidator.validate(customerCreateModel);	
		
		Customer customer = customerTransformer.toEntity(customerCreateModel);
		
		customerService.openBankAccount(customer);
		
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
	
	@RequestMapping(method = RequestMethod.POST, value = "{customerId}/new-bank-cards/{bankCardTypeId}")
	public ResponseEntity<Object> issueBankCard(@PathVariable int customerId, @PathVariable int bankCardTypeId, @RequestBody IssuedBankCardCreateModel issuedBankCardCreateModel) {
		
		customerValidator.validate(issuedBankCardCreateModel);
		
		IssuedBankCard issuedBankCard = issuedBankCardTransformer.toEntity(issuedBankCardCreateModel);
		
		customerService.issueBankCard(customerId, bankCardTypeId, issuedBankCard);
		
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
	
	@RequestMapping(method = RequestMethod.POST, value = "{customerId}/new-loans/{loanTypeId}")
	public ResponseEntity<Object> borrowLoan(@PathVariable int customerId, @PathVariable int loanTypeId, @RequestBody BorrowedLoanCreateModel borrowedLoanCreateModel) {
		
		customerValidator.validate(borrowedLoanCreateModel);
		
		BorrowedLoan borrowedLoan = borrowedLoanTransformer.toEntity(borrowedLoanCreateModel);
		
		customerService.borrowLoan(customerId, loanTypeId, borrowedLoan);
		
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
	
	@RequestMapping(method = RequestMethod.POST, value = "{initiatorId}/new-transactions/{bankTransactionTypeId}")
	public ResponseEntity<Object> initiateTransaction(@PathVariable int initiatorId, @PathVariable int bankTransactionTypeId, @RequestBody InitiatedTransactionCreateModel initiatedTransactionCreateModel) {
		
		customerValidator.validate(initiatedTransactionCreateModel);
		
		InitiatedTransaction initiatedTransaction = initiatedTransactionTransformer.toEntity(initiatedTransactionCreateModel);
		
		customerService.initiateTransaction(initiatorId, bankTransactionTypeId, initiatedTransactionCreateModel.getBeneficiaryAccountNumber(), initiatedTransaction);
		
		return new ResponseEntity<Object>(HttpStatus.CREATED);
	}
	
	@RequestMapping(method = RequestMethod.GET, value = "{customerId}/read-only-detailed-view")
	public ResponseEntity<DetailedViewOfCustomerReadModel> getDetailedViewOfCustomerInformation(@PathVariable int customerId) {
		
		Object[] rawRecord = customerService.getDetailedViewOfCustomerInformation(customerId);
				
		DetailedViewOfCustomerReadModel detailedCustomerReadModel = customerTransformer.toDetailedViewOfCustomerReadModel(rawRecord);
		
		return new ResponseEntity<DetailedViewOfCustomerReadModel>(detailedCustomerReadModel, HttpStatus.OK);
	}
	
	@RequestMapping(method = RequestMethod.GET, value = "{customerId}/read-only-update-view")
	public ResponseEntity<CustomerReadModelForUpdate> getUpdateViewOfCustomerInformation(@PathVariable int customerId) {
		
		Tuple rawRecord = customerService.getUpdateViewOfCustomerInformation(customerId);
				
		CustomerReadModelForUpdate briefCustomerReadModel = customerTransformer.toUpdateViewOfCustomerReadModel(rawRecord);
		
		return new ResponseEntity<CustomerReadModelForUpdate>(briefCustomerReadModel, HttpStatus.OK);
	}
	
	@RequestMapping(method = RequestMethod.PUT, value = "{customerId}")
	public ResponseEntity<Object> updateCustomerInformation(@PathVariable int customerId, @RequestBody CustomerUpdateModel customerUpdateModel) {

		customerValidator.validate(customerUpdateModel);
		
		customerService.updateCustomerInformation(customerId, customerUpdateModel);
		
		return new ResponseEntity<Object>(HttpStatus.NO_CONTENT);
	}
	
}
