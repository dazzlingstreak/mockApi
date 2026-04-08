package com.dw.mock_api.dto;

import java.time.Instant;
import java.util.List;
import java.util.Objects;

/**
 * 模拟顶层聚合对象，子节点通过 {@link #children} 体现层级。
 *
 * @author huangdawei
 */
public class HierarchicalMockItem {

    private Long id;

    private String name;

    private String code;

    private String ownerEmail;

    private Instant createdAt;

    private List<HierarchicalMockChild> children;

    public HierarchicalMockItem() {
    }

    public HierarchicalMockItem(
            Long id,
            String name,
            String code,
            String ownerEmail,
            Instant createdAt,
            List<HierarchicalMockChild> children) {
        this.id = id;
        this.name = name;
        this.code = code;
        this.ownerEmail = ownerEmail;
        this.createdAt = createdAt;
        this.children = children;

        //植入异常
//        if (Objects.equals(id, 10012L) || Objects.equals(id, 10013L)) {
//            this.code = "商品" + this.code;
//        }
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

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getOwnerEmail() {
        return ownerEmail;
    }

    public void setOwnerEmail(String ownerEmail) {
        this.ownerEmail = ownerEmail;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public List<HierarchicalMockChild> getChildren() {
        return children;
    }

    public void setChildren(List<HierarchicalMockChild> children) {
        this.children = children;
    }
}
