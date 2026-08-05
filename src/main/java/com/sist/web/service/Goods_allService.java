package com.sist.web.service;

import java.util.*;

import org.springframework.data.repository.query.Param;

import com.sist.web.entity.*;
import com.sist.web.vo.*;

import com.sist.web.entity.Goods_allEntity;

public interface Goods_allService {
	public List<Goods_allEntity> goodsFindData(String goods_name);
	
	public Goods_allEntity goodsDetailData(int no);
	
	public List<Goods_allVO> goodsListData(int start);
	
	public int[] getPageData(int page);
}
