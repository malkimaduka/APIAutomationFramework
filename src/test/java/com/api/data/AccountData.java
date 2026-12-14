package com.api.data;

import com.api.models.request.AccountRequest;

public class AccountData {
    public static final String ACCOUNT_TYPE = "SAVINGS";
    public static final String BRANCH = "branch";


    public static AccountRequest getAccountDetails(){
        return new AccountRequest(ACCOUNT_TYPE,BRANCH);
    }
}
