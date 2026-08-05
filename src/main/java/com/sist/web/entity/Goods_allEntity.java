package com.sist.web.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
/*
 *   NO                                        NOT NULL NUMBER
	 GOODS_NAME                                NOT NULL VARCHAR2(1000)
	 GOODS_SUB                                          VARCHAR2(1000)
	 GOODS_PRICE                               NOT NULL VARCHAR2(50)
	 GOODS_DISCOUNT                                     NUMBER
	 GOODS_FIRST_PRICE                                  VARCHAR2(20)
	 GOODS_DELIVERY                            NOT NULL VARCHAR2(20)
	 GOODS_POSTER                                       VARCHAR2(260)
	 HIT                                                NUMBER
	 REPLYCOUNT                                         NUMBER
	 JJIMCOUNT                                          NUMBER
	 LIKECOUNT                                          NUMBER
	 STOCK                                              NUMBER
 */
@Entity
@Table(name="goods_all")
@Data
public class Goods_allEntity {
	@Id
	private int no;
	
	private int goods_discount, hit, replycount, jjimcount, likecount, stock;
	
	private String  goods_sub, goods_price, goods_first_price, goods_delivery, goods_poster;
	
	@Column(name = "goods_name") 
	private String name;
}
