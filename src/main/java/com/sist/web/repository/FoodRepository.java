package com.sist.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sist.web.entity.*;
import com.sist.web.vo.*;

import java.util.*;
@Repository
public interface FoodRepository extends JpaRepository<FoodEntity, Integer>{
	// 검색 SELECT * FROM food WHERE address LIKE '%마포%'
	public List<FoodEntity> findByAddressContains(String address);
	// 상세보기
	// SELECT * FROM food WHERE no=?
	public FoodEntity findByNo(int no);
	
	@Query(value="SELECT no, name, poster, address "
			+"FROM food "
			+"ORDER BY no ASC "
			+"OFFSET :start ROWS FETCH NEXT 12 ROWS ONLY",
			nativeQuery = true)
	public List<FoodVO> foodListData(@Param("start")int start);
}
