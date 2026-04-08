package com.dw.mock_api.dto;

import java.util.List;

/**
 * 模拟子节点（嵌套在顶层记录之下）。
 *
 * @author huangdawei
 */
public class HierarchicalMockChild {

	private Long id;

	private String name;

	private String sku;

	private Integer quantity;

	private List<HierarchicalMockChildDetail> details;

	public HierarchicalMockChild() {
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity) {
		this(id, name, sku, quantity, null);
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity, List<HierarchicalMockChildDetail> details) {
		this.id = id;
		this.name = name;
		this.sku = sku;
		this.quantity = quantity;
		this.details = details;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSku() {
		return sku;
	}

	public void setSku(String sku) {
		this.sku = sku;
	}

	public Integer getQuantity() {
		return quantity;
	}

	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	public List<HierarchicalMockChildDetail> getDetails() {
		return details;
	}

	public void setDetails(List<HierarchicalMockChildDetail> details) {
		this.details = details;
	}
}
