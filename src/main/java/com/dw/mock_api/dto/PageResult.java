package com.dw.mock_api.dto;

import java.util.Collections;
import java.util.List;

/**
 * 通用分页结果；{@link #total} 与 {@link #records} 仅针对顶层列表。
 *
 * @author huangdawei
 */
public class PageResult<T> {

	private long total;

	private int page;

	private int size;

	private long totalPages;

	private List<T> records;

	public PageResult() {
	}

	public PageResult(long total, int page, int size, long totalPages, List<T> records) {
		this.total = total;
		this.page = page;
		this.size = size;
		this.totalPages = totalPages;
		this.records = records;
	}

	public long getTotal() {
		return total;
	}

	public void setTotal(long total) {
		this.total = total;
	}

	public int getPage() {
		return page;
	}

	public void setPage(int page) {
		this.page = page;
	}

	public int getSize() {
		return size;
	}

	public void setSize(int size) {
		this.size = size;
	}

	public long getTotalPages() {
		return totalPages;
	}

	public void setTotalPages(long totalPages) {
		this.totalPages = totalPages;
	}

	public List<T> getRecords() {
		return records;
	}

	public void setRecords(List<T> records) {
		this.records = records;
	}

	/**
	 * 构造分页结果并计算总页数。
	 *
	 * @author huangdawei
	 */
	public static <T> PageResult<T> of(long total, int page, int size, List<T> records) {
		long pages = total <= 0 ? 0 : (total + size - 1) / size;
		return new PageResult<>(total, page, size, pages, records);
	}

	/**
	 * 空页结果（页码越界等场景）。
	 *
	 * @author huangdawei
	 */
	public static <T> PageResult<T> empty(long total, int page, int size) {
		return of(total, page, size, Collections.emptyList());
	}
}
