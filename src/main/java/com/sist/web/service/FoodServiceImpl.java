package com.sist.web.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.sist.web.entity.*;
import com.sist.web.vo.*;

import lombok.RequiredArgsConstructor;

import com.sist.web.repository.*;

@Service
@RequiredArgsConstructor
// 권장 => @Autowired (X) => 생성자에 처리
public class FoodServiceImpl implements FoodService{
	private final FoodRepository foodRepo;

	@Override
	public List<FoodEntity> foodFindData(String address) {
		// TODO Auto-generated method stub
		return foodRepo.findByAddressContains(address);
	}

	@Override
	public FoodEntity foodDetailData(int no) {
		// TODO Auto-generated method stub
		return foodRepo.findByNo(no);
	}

	@Override
	public List<FoodVO> foodListData(int page) {
		// TODO Auto-generated method stub
		int ROWSIZE=12;
		int start=(page*ROWSIZE)-ROWSIZE;
		List<FoodVO> list=foodRepo.foodListData(start);
		return list;
	}

	@Override
	public int[] getPageData(int page) {
		// TODO Auto-generated method stub
		
		int count=(int)foodRepo.count();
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
