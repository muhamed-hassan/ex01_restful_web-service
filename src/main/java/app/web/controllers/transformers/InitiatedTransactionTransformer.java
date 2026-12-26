package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.InitiatedTransaction;
import app.web.controllers.models.customer.InitiatedTransactionCreateModel;
import app.web.controllers.models.customer.InitiatedTransactionReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class InitiatedTransactionTransformer extends WebTransformer<InitiatedTransaction, InitiatedTransactionReadModel> {

	public InitiatedTransaction toEntity(InitiatedTransactionCreateModel initiatedTransactionCreateModel) {
		
		InitiatedTransaction initiatedTransaction = super.toEntity(initiatedTransactionCreateModel);
		initiatedTransaction.setAmount(initiatedTransactionCreateModel.getAmount());
		initiatedTransaction.setOccurredOn(toDate(initiatedTransactionCreateModel.getOccurredOn()));
		initiatedTransaction.setNotes(initiatedTransactionCreateModel.getNotes());
		return initiatedTransaction;
	}
	
}
