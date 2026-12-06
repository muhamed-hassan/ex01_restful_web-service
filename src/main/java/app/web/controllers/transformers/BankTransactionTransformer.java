package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.BankTransaction;
import app.web.controllers.models.administrative.BankTransactionReadModel;

@Component
public class BankTransactionTransformer extends WebTransformer<BankTransaction, BankTransactionReadModel> {

}
