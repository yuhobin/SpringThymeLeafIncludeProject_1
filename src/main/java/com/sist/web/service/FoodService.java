package com.sist.web.service;
import java.util.*;
import com.sist.web.entity.*;
import com.sist.web.vo.*;

public interface FoodService {
	public List<FoodEntity> foodFindData(String address);
	
	public FoodEntity foodDetailData(int no);
	
	public List<FoodVO> foodListData(int page);
	
	public int[] getPageData(int page);
}
