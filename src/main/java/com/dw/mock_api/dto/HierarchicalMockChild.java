package com.dw.mock_api.dto;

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

	public HierarchicalMockChild() {
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity) {
		this.id = id;
		this.name = name;
		this.sku = sku;
		this.quantity = quantity;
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
}
