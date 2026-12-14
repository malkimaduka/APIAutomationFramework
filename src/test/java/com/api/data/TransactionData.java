package com.api.data;

import com.api.models.request.DepositAndWithdrawRequest;
import com.api.models.request.TransferRequest;

public class TransactionData {
    public static final String ACCOUNT_NUMBER = "6854300245";
    public static final int DEPOSIT_AMOUNT = 100;
    public static final String DESCRIPTION = "One hundred";
    public static final String TRANSACTION_TYPE = "DEPOSIT";
    public static final String EXPECTED_STATUS = "SUCCESS";
    public static final int PAGE = 0;
    public static final int SIZE = 10;
    public static final String TO_ACCOUNT = "6856518650";
    public static final int TRANSFER_AMOUNT = 50;
    public static final String TRANSFER_DESCRIPTION = "Weekly rent";
    public static final String TRANSFER_TYPE = "TRANSFER_OUT";
    public static final int WITHDRAW_AMOUNT = 20;
    public static final String WITHDRAW_DESCRIPTION = "food";
    public static final String WITHDRAW_TYPE = "WITHDRAWAL";

    public static DepositAndWithdrawRequest getDepositData(){
        return new DepositAndWithdrawRequest( ACCOUNT_NUMBER,
                DEPOSIT_AMOUNT,
                DESCRIPTION);
    }
    public static TransferRequest getTransferDetails(){
        return new TransferRequest(ACCOUNT_NUMBER,
                TO_ACCOUNT, TRANSFER_AMOUNT,TRANSFER_DESCRIPTION);
    }
    public static DepositAndWithdrawRequest getWithdrawDetails(){
        return  new DepositAndWithdrawRequest(TO_ACCOUNT, WITHDRAW_AMOUNT,WITHDRAW_DESCRIPTION);
    }
}
