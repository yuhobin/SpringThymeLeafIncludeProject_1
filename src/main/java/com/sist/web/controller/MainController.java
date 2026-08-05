package com.sist.web.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.*;
import com.sist.web.service.*;
import com.sist.web.entity.*;
import com.sist.web.vo.*;

import lombok.RequiredArgsConstructor;

/*
 * 	@Controller : Router (화면 변경 + 데이터 전송)
 * 	@RestController : 데이터 전송 (JSON, 일반 문자열)
 * 				=> JavaScript 연동
 *  @Aspect : 공통 모듈 => AOP => CallBack
 *  @Autowired : 자동 주입 => 스프링에서 자체 객체 주소 값 주입 
 *  @RequiredArgsConstructor => 생성자에서 autowired
 *  @RequestParam => 단일 요청값 받는 경우
 *  @ModelAttribute => VO 단위로 데이터 받는 경우
 *  @RequestBody => JSON을 객체로 변환
 *  @ResponseBody => @Controller에서 자바스크립트로 데이터 전송
 *  			  => @RestController로 변경
 *  @Repository => 저장소 => DB와 연동
 *  @Component	=> 일반 객체 메모리 할당
 *  			=> Security / WebSocket /AOP
 *  @Service => 기능 처리 (DAO 여러개를 묶어서 처리)
 *  @ControllerAdvice => 공통 예외 처리
 *  
 *  SpringFrameWork : XML + Annotation
 *  SpringBoot : XML(X) Annotation
 */
@Controller // Spring자체 처리 => 화면 변경 / 데이터 전송
/*
 * 	@RequestParam() => 단일 요청값을 받는 경우
 * 	@ModelAttribute() => 커맨드 객체를 받는 경우
 * 		@ModelAttribute("vo") MemberVO vo
 * 	@RequestBody BoardVO vo
 * 	===========-
 * 	| JSON => VO로 변환 => @RestController
 * 	@CrossOrigin => PORT를 허용
 * 		서버 : SpringBoot / NodeJS
 * 				| ==> port 허용
 * 		클라이언트 : Vue / React / Next
 */
@RequiredArgsConstructor
public class MainController {
	private final FoodService fService;
	@GetMapping("/")
	public String main_page(@RequestParam(value = "page", required = false) String page, Model model) {
							// null값 허용 => page / 검색
		if(page==null)
			page="1";
		List<FoodVO> list=fService.foodListData(Integer.parseInt(page));
		int[] pages=fService.getPageData(Integer.parseInt(page));
		
		model.addAttribute("list", list);
		model.addAttribute("curpage", pages[0]);
		model.addAttribute("totalpage", pages[1]);
		model.addAttribute("startPage", pages[2]);
		model.addAttribute("endPage", pages[3]);
		
		model.addAttribute("main_html", "main/home");
		return "main/main";
	}
}
