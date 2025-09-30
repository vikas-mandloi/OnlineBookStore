package com.nareshit.model;

import java.util.List;
import java.util.Objects;

public class ResponseMessage {
   
	private Integer statusCode;
	private String status;
	private String message;
	private Object data;
	private List<?> list;
	
	public ResponseMessage(Integer statusCode, String status, String message) {
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
	}
	
	public ResponseMessage(Integer statusCode, String status, String message, Object data) {
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.data = data;
	}
	
	public ResponseMessage(Integer statusCode, String status, String message, List<?> list) {
		this.statusCode = statusCode;
		this.status = status;
		this.message = message;
		this.list = list;
	}

	public Integer getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(Integer statusCode) {
		this.statusCode = statusCode;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Object getData() {
		return data;
	}

	public void setData(Object data) {
		this.data = data;
	}

	public List<?> getList() {
		return list;
	}

	public void setList(List<?> list) {
		this.list = list;
	}

	@Override
	public int hashCode() {
		return Objects.hash(data, list, message, status, statusCode);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		ResponseMessage other = (ResponseMessage) obj;
		return Objects.equals(data, other.data) && Objects.equals(list, other.list)
				&& Objects.equals(message, other.message) && Objects.equals(status, other.status)
				&& Objects.equals(statusCode, other.statusCode);
	}
	
}
