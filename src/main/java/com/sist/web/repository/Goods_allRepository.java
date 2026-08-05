package com.sist.web.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.sist.web.entity.Goods_allEntity;
import com.sist.web.vo.Goods_allVO;

@Repository
public interface Goods_allRepository extends JpaRepository<Goods_allEntity, Integer>{
	public List<Goods_allEntity> findByNameContains(String goods_name);
	
	public Goods_allEntity findByNo(int no);
	
	@Query(value="SELECT no, goods_name, goods_poster, goods_price "
			+"FROM goods_all "
			+"ORDER BY no ASC "
			+"OFFSET :start ROWS FETCH NEXT 12 ROWS ONLY",
			nativeQuery = true)
	public List<Goods_allVO> goodsListData(@Param("start")int start);
	
	
}
