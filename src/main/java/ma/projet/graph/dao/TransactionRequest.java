package ma.projet.graph.dao;

import lombok.Data;
import ma.projet.graph.entities.TypeTransaction;

import java.util.Date;

@Data
public class TransactionRequest {
    private Long compteId;
    private double montant;
    private Date date;
    private TypeTransaction type;
}

