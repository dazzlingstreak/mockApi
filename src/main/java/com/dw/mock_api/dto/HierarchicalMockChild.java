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

	private String price;

	private String unit;

	private List<HierarchicalMockChildDetail> details;

	public HierarchicalMockChild() {
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity) {
		this(id, name, sku, quantity, null, null, null);
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity, String price) {
		this(id, name, sku, quantity, price, null, null);
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity, String price, List<HierarchicalMockChildDetail> details) {
		this(id, name, sku, quantity, price, null, details);
	}

	public HierarchicalMockChild(Long id, String name, String sku, Integer quantity, String price, String unit, List<HierarchicalMockChildDetail> details) {
		this.id = id;
		this.name = name;
		this.sku = sku;
		this.quantity = quantity;
		this.price = price;
		this.unit = unit;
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

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}

	public String getUnit() {
		return unit;
	}

	public void setUnit(String unit) {
		this.unit = unit;
	}

	public List<HierarchicalMockChildDetail> getDetails() {
		return details;
	}

	public void setDetails(List<HierarchicalMockChildDetail> details) {
		this.details = details;
	}
}
