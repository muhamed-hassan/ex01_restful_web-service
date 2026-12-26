package app.web.controllers.transformers;

import org.springframework.stereotype.Component;

import app.persistence.entities.BankTransaction;
import app.web.controllers.models.administrative.BankTransactionReadModel;
import lib.web.controllers.transformers.WebTransformer;

@Component
public class BankTransactionTransformer extends WebTransformer<BankTransaction, BankTransactionReadModel> {

}
