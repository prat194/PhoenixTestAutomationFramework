package com.api.constants;

public enum Warrant_Status {
	INT_WARRANTY(1),OUT_WARRANTY(2);
	
	int code;
	
	Warrant_Status(int code){
		this.code =code;
	}
	
	public int getCode()
	{
		return code;
	}

}
