package com.payment.transaction.svcs.util;

public class Enums {

    public enum ERROR_MSG {
        AMOUNT_INVALID("Amount must be greater than 0 for customer id : %s & payment reference : %s"),
        DUPLICATE_PAYMENT_REF("Payment Reference : %s already exists"),
        INVALID_CURRENCY("Only Currency of type USD,INR,EUR,GBP,JPY are allowed"),
        INVALID_CUSTOMER_ID("%s is not a valid customer ID");

        public final String msgTxt;

        ERROR_MSG(String msgTxt){
            this.msgTxt = msgTxt;
        }
    }

    public enum ENTITY_FIELDS {
        AMOUNT("Amount"),
        PAYMENT_REF("Payment Reference"),
        CURRENCY("Currency"),
        CUSTOMER_ID("Customer Id");

        public final String msgTxt;

        ENTITY_FIELDS(String msgTxt) {
            this.msgTxt = msgTxt;
        }
    }
}




