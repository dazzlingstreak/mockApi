package com.dw.mock_api.dto;

/**
 * 子节点下的扩展明细（对象数组元素）。
 *
 * @author huangdawei
 */
public class HierarchicalMockChildDetail {

	private Long id;

	private String label;

	private String value;

	/** 明细行单价（与 {@link HierarchicalMockChild#getPrice()} 同为格式化后的金额字符串）。 */
	private String price;

	public HierarchicalMockChildDetail() {
	}

	public HierarchicalMockChildDetail(Long id, String label, String value) {
		this(id, label, value, null);
	}

	public HierarchicalMockChildDetail(Long id, String label, String value, String price) {
		this.id = id;
		this.label = label;
		this.value = value;
		this.price = price;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLabel() {
		return label;
	}

	public void setLabel(String label) {
		this.label = label;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getPrice() {
		return price;
	}

	public void setPrice(String price) {
		this.price = price;
	}
}
