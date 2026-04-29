package com.dw.mock_api.dto;

/**
 * 与 pm_engine {@code ProductController#login} 入参一致：用户名、密码。
 *
 * @author huangdawei
 */
public class UserRO {

	private String userName;

	private String password;

	public UserRO() {
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
