package com.sist.web.service;

import org.springframework.stereotype.Service;

import com.sist.web.repository.Goods_allRepository;

import lombok.RequiredArgsConstructor;

import com.sist.web.entity.*;

import com.sist.web.vo.*;

import com.sist.web.repository.*;

import java.util.*;

@Service
@RequiredArgsConstructor
public class Goods_allServiceImpl implements Goods_allService{
	private final Goods_allRepository goodsRepo;

	@Override
	public List<Goods_allEntity> goodsFindData(String goods_name) {
		// TODO Auto-generated method stub
		return goodsRepo.findByNameContains(goods_name);
	}

	@Override
	public Goods_allEntity goodsDetailData(int no) {
		// TODO Auto-generated method stub
		return goodsRepo.findByNo(no);
	}

	@Override
	public List<Goods_allVO> goodsListData(int page) {
		// TODO Auto-generated method stub
		int ROWSIZE=12;
		int start=(page*ROWSIZE)-ROWSIZE;
		List<Goods_allVO> list=goodsRepo.goodsListData(start);
		return list;
	}

	@Override
	public int[] getPageData(int page) {
		// TODO Auto-generated method stub
		int count=(int)goodsRepo.count();
		int totalpage=(int)(Math.ceil(count/12.0));
		final int BLOCK=10;
		int startPage=((page-1)/BLOCK*BLOCK)+1;
		int endPage=((page-1)/BLOCK*BLOCK)+BLOCK;
		if(endPage>totalpage)
			endPage=totalpage;
		int[] pages = {page, totalpage, startPage, endPage};
		
		return pages;
	}
}
