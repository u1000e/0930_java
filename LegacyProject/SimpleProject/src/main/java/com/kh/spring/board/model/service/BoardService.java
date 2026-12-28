package com.kh.spring.board.model.service;

import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

import org.apache.ibatis.session.RowBounds;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.spring.board.model.dao.BoardMapper;
import com.kh.spring.board.model.dto.BoardDto;
import com.kh.spring.member.model.dto.MemberDto;
import com.kh.spring.util.PageInfo;
import com.kh.spring.util.Pagination;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {
	private final BoardMapper boardMapper;
	private final Pagination pagination;
	
	private void validatedContent(BoardDto board) {
		if(board.getBoardTitle().trim().isEmpty() ||
		   board.getBoardContent().trim().isEmpty()) {
			throw new InvalidParameterException("유효하지 않은 요청입니다.");
		}
		
		String boardTitle = board.getBoardTitle();
		String boardContent = board.getBoardContent();
		
		if(board.getBoardTitle().contains("이승철바보")) {
			boardTitle = board.getBoardTitle().replaceAll("이승철바보", "나는바보");
		}
		boardTitle = boardTitle.replaceAll("<", "&lt;");
		boardContent = boardContent.replaceAll("<", "&lt;");
		
		board.setBoardTitle(boardTitle);
		board.setBoardContent(boardContent);
	}

	public void save(BoardDto board, MultipartFile file, HttpSession session) {
		
		validatedContent(board);
		board.setBoardWriter(((MemberDto)session.getAttribute("loginMember")).getMemberId());
		
		if(!file.getOriginalFilename().isEmpty()) {
			
			StringBuilder sb = new StringBuilder();
			sb.append("KH_");
			sb.append(new SimpleDateFormat("yyyyMMddHHmmss").format(new Date()));
			sb.append("_");
			sb.append((int)(Math.random() * 900) + 100);
			sb.append(file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf(".")));
			
			ServletContext application = session.getServletContext();
			String savePath = application.getRealPath("/resources/files/");
			
			try {
				file.transferTo(new File(savePath + sb.toString()));
			} catch (IllegalStateException | IOException e) {
				e.printStackTrace();
			}
			board.setOriginName(file.getOriginalFilename());
			board.setChangeName("/spring/resources/files/" + sb.toString());
		}
		log.info("파일첨부 체크");
		if(boardMapper.save(board) < 1) {
			throw new RuntimeException("게시글 작성에 실패했습니다. 관리자에게 문의하세요.");
		}
		
	}

	public Map<String, Object> findAll(Long page) {
		
		if(page < 1) {
			throw new InvalidParameterException("잘못된 접근입니다.");
		}
		int count = boardMapper.selectTotalCount();
		
		PageInfo pi = pagination.getPageInfo(count, page.intValue(), 5, 3);
		
		RowBounds rb = new RowBounds((page.intValue() - 1) * 5, 5);
		List<BoardDto> boards = boardMapper.findAll(rb); 
		// RowBounds객체는 전체 데이터를 조회한 후 필요한 만큼 자르기 때문에 데이터가 많으면 많을수록 성능이 떨어짐
		// 일반서비스 페이징, 대용량 처리 => offset문법을 사용하는것을 권장
		// log.info("{}", boards);
		
		Map<String, Object> result = Map.of("boards", boards,
											"pi", pi); 
		return result;
	}

	public BoardDto findByBoardNo(Long boardNo) {
		
		if(boardNo < 1) {
			throw new InvalidParameterException("유효하지 않은 요청입니다.");
		}
		
		int result = boardMapper.increaseCount(boardNo);
		
		if(result != 1) {
			throw new RuntimeException("잠시 후 다시 시도해주세요.");
		}
		
		BoardDto board = boardMapper.findByBoardNo(boardNo);
		
		if(board == null) {
			throw new RuntimeException("삭제된 게시글입니다.");
		}
		
		return board;
	}
	
	
	
	
	
	
	
	
	

}
