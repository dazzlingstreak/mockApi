package com.dw.mock_api.dto;

import java.io.Serializable;
import java.util.Optional;

/**
 * 与 zk-middleware 中 ResponseResult 字段及 {@code buildSuccess}/{@code buildFail} 行为保持一致（无 Lombok 手写版）。
 *
 * @author huangdawei
 */
@SuppressWarnings("all")
public class ResponseResult<T> implements Serializable {

	private static final long serialVersionUID = -4149524177946388459L;

	private Boolean success;

	private Integer code;

	private String message;

	private T data;

	public ResponseResult() {
	}

	private ResponseResult(ResultCode resultCode) {
		this(resultCode, null);
	}

	private ResponseResult(ResultCode resultCode, T data) {
		this(resultCode.isSuccess(), resultCode.getCode(), resultCode.getMessage(), data);
	}

	private ResponseResult(T data) {
		this(ResultCode.SUCCESS, data);
	}

	private ResponseResult(boolean success, int code, String message, T data) {
		this.success = success;
		this.code = code;
		this.message = message;
		this.data = data;
	}

	public static <T> ResponseResult<T> buildSuccess() {
		return buildSuccess(ResultCode.SUCCESS);
	}

	public static <T> ResponseResult<T> buildSuccess(ResultCode resultCode) {
		return buildSuccess(resultCode.getCode(), resultCode.getMessage());
	}

	public static <T> ResponseResult<T> buildSuccess(T data) {
		return buildSuccess(ResultCode.SUCCESS, data);
	}

	public static <T> ResponseResult<T> buildSuccess(ResultCode resultCode, T data) {
		return buildSuccess(resultCode.getCode(), resultCode.getMessage(), data);
	}

	public static <T> ResponseResult<T> buildSuccess(ResultCode resultCode, String message, T data) {
		return buildSuccess(resultCode.getCode(), Optional.ofNullable(message).orElse(resultCode.getMessage()), data);
	}

	public static <T> ResponseResult<T> buildSuccess(int code, String message) {
		return buildSuccess(code, message, null);
	}

	public static <T> ResponseResult<T> buildSuccess(int code, String message, T data) {
		return new ResponseResult<>(true, code, message, data);
	}

	public static <T> ResponseResult<T> buildFail() {
		return buildFail(ResultCode.FAIL);
	}

	public static <T> ResponseResult<T> buildFail(String message) {
		return buildFail(ResultCode.FAIL, message);
	}

	public static <T> ResponseResult<T> buildFail(ResultCode resultCode) {
		return buildFail(resultCode, null);
	}

	public static <T> ResponseResult<T> buildFail(T data) {
		return buildFail(null, data);
	}

	public static <T> ResponseResult<T> buildFail(ResultCode resultCode, T data) {
		return buildFail(resultCode.getCode(), resultCode.getMessage(), data);
	}

	public static <T> ResponseResult<T> buildFail(ResultCode resultCode, String message, T data) {
		return buildFail(resultCode.getCode(), Optional.ofNullable(message).orElse(resultCode.getMessage()), data);
	}

	public static <T> ResponseResult<T> buildFail(ResultCode resultCode, String message) {
		return buildFail(resultCode.getCode(), Optional.ofNullable(message).orElse(resultCode.getMessage()), null);
	}

	public static <T> ResponseResult<T> buildFail(int code, String message) {
		return new ResponseResult<>(false, code, message, null);
	}

	public static <T> ResponseResult<T> buildFail(int code, String message, T data) {
		return new ResponseResult<>(false, code, message, data);
	}

	public Boolean getSuccess() {
		return success;
	}

	public void setSuccess(Boolean success) {
		this.success = success;
	}

	public Integer getCode() {
		return code;
	}

	public void setCode(Integer code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public T getData() {
		return data;
	}

	public void setData(T data) {
		this.data = data;
	}
}
