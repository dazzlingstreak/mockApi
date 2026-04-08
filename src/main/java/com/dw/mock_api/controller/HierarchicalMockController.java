package com.dw.mock_api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.dw.mock_api.dto.HierarchicalMockItem;
import com.dw.mock_api.dto.PageResult;
import com.dw.mock_api.dto.ResponseResult;
import com.dw.mock_api.dto.ResultCode;
import com.dw.mock_api.service.HierarchicalMockDataService;

import java.util.concurrent.TimeUnit;

/**
 * 分层（主记录 + 嵌套子列表）模拟数据接口。
 *
 * @author huangdawei
 */
@RestController
@RequestMapping("/api/mock")
public class HierarchicalMockController {

	private final HierarchicalMockDataService hierarchicalMockDataService;

	/**
	 * @author huangdawei
	 */
	public HierarchicalMockController(HierarchicalMockDataService hierarchicalMockDataService) {
		this.hierarchicalMockDataService = hierarchicalMockDataService;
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
			@RequestParam(defaultValue = "100") long total) throws InterruptedException {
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
