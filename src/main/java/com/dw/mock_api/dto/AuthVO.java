package com.dw.mock_api.dto;

/**
 * 与 pm_engine {@code AuthVO} 一致：登录后返回 userId、userName、Basic 形式 userToken。
 *
 * @author huangdawei
 */
public class AuthVO {

	private Integer userId;

	private String userName;

	private String userToken;

	public AuthVO() {
	}

	public AuthVO(Integer userId, String userName, String userToken) {
		this.userId = userId;
		this.userName = userName;
		this.userToken = userToken;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getUserToken() {
		return userToken;
	}

	public void setUserToken(String userToken) {
		this.userToken = userToken;
	}
}
