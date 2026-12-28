package app.web.controllers.transformers;

import java.util.ArrayList;
import java.util.Date;

import javax.persistence.Tuple;

import org.springframework.stereotype.Component;

import app.persistence.entities.BankAccountInformation;
import app.persistence.entities.ContactInformation;
import app.persistence.entities.Customer;
import app.web.controllers.models.customer.BorrowedLoanReadModel;
import app.web.controllers.models.customer.CustomerCreateModel;
import app.web.controllers.models.customer.CustomerReadModelForUpdate;
import app.web.controllers.models.customer.DetailedViewOfCustomerReadModel;
import app.web.controllers.models.customer.InitiatedTransactionReadModel;
import app.web.controllers.models.customer.IssuedBankCardReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class CustomerTransformer extends WebTransformer<Customer, Object> {
		
	public Customer toEntity(CustomerCreateModel customerCreateModel) {
		
		Customer customer = super.toEntity(customerCreateModel);
		customer.setName(customerCreateModel.getName());
		customer.setNationalId(customerCreateModel.getNationalId());		
		customer.setDateOfBirth(toDate(customerCreateModel.getDateOfBirth()));
		customer.setJoinedOn(toDate(customerCreateModel.getJoinedOn()));
		
		ContactInformation contactInfo = new ContactInformation();
		contactInfo.setMobile(customerCreateModel.getMobile());
		contactInfo.setEmail(customerCreateModel.getEmail());
		contactInfo.setMailingAddress(customerCreateModel.getMailingAddress());
		customer.setContactInformation(contactInfo);
		
		BankAccountInformation bankAccountInformation = new BankAccountInformation();
		bankAccountInformation.setBalance(customerCreateModel.getBalance());
		customer.setBankAccountInformation(bankAccountInformation);
		
		return customer;
	}
	
	public DetailedViewOfCustomerReadModel toDetailedViewOfCustomerReadModel(Object[] rawRecord) {
				
		DetailedViewOfCustomerReadModel detailedViewOfCustomerReadModel = new DetailedViewOfCustomerReadModel();
		detailedViewOfCustomerReadModel.setName((String) rawRecord[0]);		
		detailedViewOfCustomerReadModel.setNationalId((String) rawRecord[1]);
		detailedViewOfCustomerReadModel.setDateOfBirth(toTextualValue((Date) rawRecord[2]));	
		detailedViewOfCustomerReadModel.setMobile((String) rawRecord[3]);
		detailedViewOfCustomerReadModel.setEmail((String) rawRecord[4]);
		detailedViewOfCustomerReadModel.setMailingAddress((String) rawRecord[5]);		
		detailedViewOfCustomerReadModel.setIban((String) rawRecord[6]);
		detailedViewOfCustomerReadModel.setBalance((Float) rawRecord[7]);
		detailedViewOfCustomerReadModel.setJoinedOn(toTextualValue((Date) rawRecord[8]));
		
		ArrayList<IssuedBankCardReadModel> last5IssuedBankCards = new ArrayList<IssuedBankCardReadModel>(); 
		ArrayList<Tuple> rawDataOfIssuedBankCards = (ArrayList<Tuple>) rawRecord[9];
		for (int cursor = 0; cursor < rawDataOfIssuedBankCards.size(); cursor++) {
			
			Tuple tuple = rawDataOfIssuedBankCards.get(cursor);
			
			IssuedBankCardReadModel issuedBankCardReadModel = new IssuedBankCardReadModel();
			issuedBankCardReadModel.setId(tuple.get(0, Integer.class));						
			issuedBankCardReadModel.setDateOfIssuance(toTextualValue(tuple.get(1, Date.class)));
			issuedBankCardReadModel.setType(tuple.get(2, String.class));
			
			last5IssuedBankCards.add(issuedBankCardReadModel);
		}
		detailedViewOfCustomerReadModel.setLast5IssuedBankCards(last5IssuedBankCards);
		
		ArrayList<BorrowedLoanReadModel> last5BorrowedLoans = new ArrayList<BorrowedLoanReadModel>(); 
		ArrayList<Tuple> rawDataOfBorrowedLoans = (ArrayList<Tuple>) rawRecord[10];
		for (int cursor = 0; cursor < rawDataOfBorrowedLoans.size(); cursor++) {
			
			Tuple tuple = rawDataOfBorrowedLoans.get(cursor);
			
			BorrowedLoanReadModel borrowedLoanReadModel = new BorrowedLoanReadModel();
			borrowedLoanReadModel.setId(tuple.get(0, Integer.class));
			borrowedLoanReadModel.setAmount(tuple.get(1, Float.class));			
			borrowedLoanReadModel.setBorrowingDate(toTextualValue(tuple.get(2, Date.class)));
			borrowedLoanReadModel.setType(tuple.get(3, String.class));
			
			last5BorrowedLoans.add(borrowedLoanReadModel);
		}
		detailedViewOfCustomerReadModel.setLast5BorrowedLoans(last5BorrowedLoans);
		
		ArrayList<InitiatedTransactionReadModel> last5InitiatedTransactions = new ArrayList<InitiatedTransactionReadModel>();
		ArrayList<Tuple> rawDataOfTransactions = (ArrayList<Tuple>) rawRecord[11];
		for (int cursor = 0; cursor < rawDataOfTransactions.size(); cursor++) {
			
			Tuple tuple = rawDataOfTransactions.get(cursor);
			
			InitiatedTransactionReadModel transactionReadModel = new InitiatedTransactionReadModel();
			transactionReadModel.setId(tuple.get(0, Integer.class));
			transactionReadModel.setAmount(tuple.get(1, Float.class));						
			transactionReadModel.setOccurredOn(toTextualValue(tuple.get(2, Date.class)));
			transactionReadModel.setType(tuple.get(3, String.class));
			
			last5InitiatedTransactions.add(transactionReadModel);
		}
		detailedViewOfCustomerReadModel.setLast5Transactions(last5InitiatedTransactions);
		
		return detailedViewOfCustomerReadModel;
	}
	
	public CustomerReadModelForUpdate toUpdateViewOfCustomerReadModel(Tuple rawRecord) {
		
		CustomerReadModelForUpdate customerReadModelForUpdate = new CustomerReadModelForUpdate();
		customerReadModelForUpdate.setMobile(rawRecord.get(0, String.class));
		customerReadModelForUpdate.setEmail(rawRecord.get(1, String.class));
		customerReadModelForUpdate.setMailingAddress(rawRecord.get(2, String.class));		
		return customerReadModelForUpdate;
	}

}
