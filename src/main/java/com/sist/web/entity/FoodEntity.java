package com.sist.web.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
/*
 *   NO                                        NOT NULL NUMBER
	 NAME                                               VARCHAR2(100)
	 TYPE                                               VARCHAR2(100)
	 PHONE                                              VARCHAR2(30)
	 ADDRESS                                            VARCHAR2(260)
	 SCORE                                              NUMBER(2,1)
	 PARKING                                            VARCHAR2(200)
	 POSTER                                             VARCHAR2(260)
	 TIME                                               VARCHAR2(50)
	 CONTENT                                            CLOB
	 THEME                                              VARCHAR2(4000)
	 PRICE                                              VARCHAR2(100)
	 LIKECOUNT                                          NUMBER
	 JJIMCOUNT                                          NUMBER
	 HIT                                                NUMBER
	 REPLYCOUNT                                         NUMBER
	 
	 1. 메소드 규칙
	 2. JOIN 처리
	 3. SQL 작성  @Query
	 -------------------
	 4. JPQL => 객체 단위 처리 
 */
@Entity
@Table(name = "food")
@Data
public class FoodEntity {
	@Id
	private int no;
	
	private int likecount, jjimcount, hit, replycount;
	
	private String name, type, phone, address, parking, poster, time, theme, price, content;
	
	private double score;
}
