package Lab1.model;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Transaction {
    private String TransactionID;
    private String refernceID;
    private double amount;
    private String TransactionTyoe;
    LocalDateTime Timestamp;
    List<Transaction>transact= new ArrayList<>();
    public Transaction(String transactionID, String refernceID,  String transactionTyoe) {
        TransactionID = transactionID;
        this.refernceID = refernceID;
//        this.amount = amount;
        TransactionTyoe = transactionTyoe;
//        Timestamp = timestamp;


    }


    public String getTransactionID() {
        return TransactionID;
    }

    public void setTransactionID(String transactionID) {
        TransactionID = transactionID;
    }

    public String getRefernceID() {
        return refernceID;
    }

    public void setRefernceID(String refernceID) {
        this.refernceID = refernceID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getTransactionTyoe() {
        return TransactionTyoe;
    }

    public void setTransactionTyoe(String transactionTyoe) {
        TransactionTyoe = transactionTyoe;
    }

//    public LocalDateTime getTimestamp() {
//        return Timestamp;
//    }
//
//    public void setTimestamp(LocalDateTime timestamp) {
//        Timestamp = timestamp;
//    }
    /*want to retreive amount deposisted or withdrwan ,as amoun */
    //amount==
//    public void List<Transaction> {
//        transact.add();
//
//    }

    @Override
    public String toString() {
        return "Transaction{" +
                "TransactionID='" + TransactionID + '\'' +
                ", refernceID='" + refernceID + '\'' +
                ", amount=" + amount +
                ", TransactionTyoe='" + TransactionTyoe + '\'' +
                ", Timestamp=" + Timestamp +
                '}';
    }
}
