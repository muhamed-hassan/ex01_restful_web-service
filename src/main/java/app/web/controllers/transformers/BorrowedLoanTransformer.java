package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.BorrowedLoan;
import app.web.controllers.models.customer.BorrowedLoanCreateModel;
import app.web.controllers.models.customer.BorrowedLoanReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class BorrowedLoanTransformer extends WebTransformer<BorrowedLoan, BorrowedLoanReadModel> {

	public BorrowedLoan toEntity(BorrowedLoanCreateModel borrowedLoanCreateModel) {
		
		BorrowedLoan borrowedLoan = super.toEntity(borrowedLoanCreateModel);
		borrowedLoan.setAmount(borrowedLoanCreateModel.getAmount());
		borrowedLoan.setBorrowingDate(toDate(borrowedLoanCreateModel.getBorrowingDate()));		
		return borrowedLoan;
	}

}
