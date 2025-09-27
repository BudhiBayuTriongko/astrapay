package com.astrapay.response;

import lombok.Data;

@Data
public class BaseResponse {

	private String code;
	private String message;
	
	public BaseResponse (String code, String message) {
		this.code = code;
		this.message = message;
	}
}
