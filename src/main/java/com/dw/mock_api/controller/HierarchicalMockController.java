package com.dw.mock_api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dw.mock_api.dto.AuthVO;
import com.dw.mock_api.dto.HierarchicalMockItem;
import com.dw.mock_api.dto.PageResult;
import com.dw.mock_api.dto.ResponseResult;
import com.dw.mock_api.dto.UserRO;
import com.dw.mock_api.service.HierarchicalMockDataService;

import java.util.Base64;
import java.util.Map;
import java.util.Objects;

/**
 * 分层（主记录 + 嵌套子列表）模拟数据接口。
 *
 * @author huangdawei
 */
@RestController
@RequestMapping("/api/mock")
public class HierarchicalMockController {

	private static final Logger log = LoggerFactory.getLogger(HierarchicalMockController.class);

	private final HierarchicalMockDataService hierarchicalMockDataService;

	/**
	 * @author huangdawei
	 */
	public HierarchicalMockController(HierarchicalMockDataService hierarchicalMockDataService) {
		this.hierarchicalMockDataService = hierarchicalMockDataService;
	}

	/**
	 * 与 pm_engine {@code POST /product/login} 行为一致：根据用户名密码生成 {@code Basic} 形式 {@link AuthVO#getUserToken()}；
	 * 若存在 header {@code token} 则仅打日志，不参与鉴权。
	 */
	@PostMapping("/login")
	public ResponseResult<AuthVO> login(@RequestBody UserRO userRO, @RequestHeader Map<String, String> headers) {
		String userName = userRO.getUserName();
		String password = userRO.getPassword();
		String token = headers.get("token");
		log.info("method: login, header token: {}", token);
		String auth = userName + ":" + password;
		String userToken = "Basic " + Base64.getEncoder().encodeToString(auth.getBytes());
		return ResponseResult.buildSuccess(new AuthVO(1, userName, userToken));
	}

	/**
	 * 分页返回顶层 {@link HierarchicalMockItem}，每条内含 {@code children}；{@code total} 仅统计顶层条数。
	 * <ul>
	 * <li>{@code seed}：可选，固定后同一参数下数据可复现</li>
	 * <li>{@code minChildren}/{@code maxChildren}：每条主记录下子节点数量区间</li>
	 * <li>{@code total}：虚拟总条数（顶层），用于计算总页数</li>
	 * <li>{@code page} 为 2 或 4 时：返回失败，{@code code=10010}，{@code message=模拟异常返回}</li>
	 * </ul>
	 *
	 * @author huangdawei
	 */
	@GetMapping("/hierarchical-items")
	public ResponseResult<PageResult<HierarchicalMockItem>> hierarchicalItems(
			@RequestParam(defaultValue = "1") int page,
			@RequestParam(defaultValue = "10") int size,
			@RequestParam(required = false) Long seed,
			@RequestParam(defaultValue = "1") int minChildren,
			@RequestParam(defaultValue = "5") int maxChildren,
			@RequestParam(defaultValue = "100") long total,
			@RequestHeader Map<String, String> headers) throws InterruptedException {

		String token = headers.get("token");
		//Basic dGVzdDoxMjM0NTY=
		//{"userName":"test","password":"123456"}
		if (!Objects.equals("Basic dGVzdDoxMjM0NTY=", token)) {
			return ResponseResult.buildFail(10008, "token invalid", null);
		}
		if (size > 200) {
			size = 200;
		}
//		if (page == 4) {
//			TimeUnit.SECONDS.sleep(60);
//			return ResponseResult.buildFail(ResultCode.MOCK_SIMULATED_ERROR);
//		}
		PageResult<HierarchicalMockItem> pageResult =
				hierarchicalMockDataService.page(page, size, seed, minChildren, maxChildren, total);
		return ResponseResult.buildSuccess(pageResult);
	}
}
