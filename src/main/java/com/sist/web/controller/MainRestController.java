package com.sist.web.controller;
import java.util.*;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sist.web.entity.*;
import com.sist.web.service.*;
import com.sist.web.vo.*;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class MainRestController {
	private final FoodService fService;
	
	@GetMapping("/food/list_vue")
	public ResponseEntity<Map> food_list_vue(@RequestParam("page") int page) {
		Map map=new HashMap();
		try {
			List<FoodVO> list=fService.foodListData(page);
			int[] pages=fService.getPageData(page);
			
			map.put("list", list);
			map.put("pages", pages);
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		return ResponseEntity.ok(map); // 정상 수행
	}
}
