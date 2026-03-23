package com.dw.mock_api.dto;

/**
 * 与 zk-middleware 模块中 ResultCode 的通用成功/失败码（10000 / 10509）及文案保持一致，便于 Mock 与正式接口联调。
 *
 * @author huangdawei
 */
public class ResultCode {

	/** 成功：code=10000，message=success */
	public static final ResultCode SUCCESS = new ResultCode(true, 10000, "success");

	/** 失败：code=10509，message=failure */
	public static final ResultCode FAIL = new ResultCode(false, 10509, "failure");

	/** Mock：指定分页（如第 2、4 页）时模拟业务失败返回 */
	public static final ResultCode MOCK_SIMULATED_ERROR = new ResultCode(false, 10010, "模拟异常返回");

	private final boolean success;

	private final int code;

	private final String message;

	public ResultCode(boolean success, int code, String message) {
		this.success = success;
		this.code = code;
		this.message = message;
	}

	public boolean isSuccess() {
		return success;
	}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}
