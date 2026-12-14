package com.api.base;

import com.api.models.request.DepositAndWithdrawRequest;
import com.api.models.request.TransferRequest;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class TransactionControllerService extends BaseService {
    private static final String BASE_PATH ="/api/transactions/";

    public Response depositMoney(String token, DepositAndWithdrawRequest payload){
        setAuthToken(token);
        return postRequest(payload,BASE_PATH + "deposit");
    }
    public Response getTransactionDetails(String token, String accountNumber, int page, int size){
        Map<String,Object> queryParams = new HashMap<>();

        queryParams.put("accountNumber", accountNumber);
        queryParams.put("page", page);
        queryParams.put("size", size);
        setAuthToken(token);
        return getRequest(BASE_PATH + "history", queryParams);
    }
    public Response transferMoney(String token, TransferRequest payload){
        setAuthToken(token);
        return postRequest(payload, BASE_PATH + "transfer");
    }
    public Response withdrawMoney(String token, DepositAndWithdrawRequest payload){
        setAuthToken(token);
        return postRequest(payload, BASE_PATH + "withdraw");
    }
}
