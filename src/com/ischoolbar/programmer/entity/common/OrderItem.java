package com.ischoolbar.programmer.entity.common;

import org.springframework.stereotype.Component;

/**
 * 订单子项实体
 * @author Administrator
 *
 */
@Component
public class OrderItem {
	
	private Long id;//药品分类id
	
	private Long orderId;//所属订单id
	
	private Long productId;//所属药品id
	
	private String name;//药品名称
	
	private String imageUrl;//药品主图
	
	private Double price;//药品价格
	
	private int num;//药品数量
	
	private Double money;//药品金额
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public Double getPrice() {
		return price;
	}

	public void setPrice(Double price) {
		this.price = price;
	}

	public Long getOrderId() {
		return orderId;
	}

	public void setOrderId(Long orderId) {
		this.orderId = orderId;
	}

	public Long getProductId() {
		return productId;
	}

	public void setProductId(Long productId) {
		this.productId = productId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public Double getMoney() {
		return money;
	}

	public void setMoney(Double money) {
		this.money = money;
	}

	

	
	
	
	
}
