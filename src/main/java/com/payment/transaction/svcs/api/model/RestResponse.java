package com.payment.transaction.svcs.api.model;

import lombok.Data;

@Data
public class RestResponse<T> {
 private long code = 0;
 private String msg = "Ok";
 private String returnCode;
 private T data;

 public RestResponse (String returnCode,String msg){
     this.returnCode = returnCode;
     this.msg = msg;
 }

}
