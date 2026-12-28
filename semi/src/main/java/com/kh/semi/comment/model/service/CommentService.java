package com.kh.semi.comment.model.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.service.BoardService;
import com.kh.semi.comment.model.dao.CommentMapper;
import com.kh.semi.comment.model.dto.CommentRequestDto;
import com.kh.semi.comment.model.dto.CommentResponseDto;
import com.kh.semi.comment.model.vo.Comment;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class CommentService {
	
	private final CommentMapper commentMapper;
	private final BoardService boardService;

	public void save(CommentRequestDto crd, CustomUserDetails user) {
		// 현재시점 2026. 12. 28 => 기본기는 AI 없이, 그 다음은 AI를 활용해서
		//					   => 읽고, 고치고, 설명하는 능력
		// 처음 배우는 내용		   => AI를 사용하지 않음    =>    막혀봐야 기억에 남음
		// 에러가 났을 때		   => 고생을 좀 하다가		=>		AI 활용
		// 두 번째 & 프로젝트	   => AI활용 자유			=>	  설명은 스스로 직접
		
		// INSERT
		// 무슨 값이 필요하지? => 작성자, 내용, 게시글 번호
		// 유효한 값인가?     => 작성자, 내용, 게시글 번호 => DB에가서 존재하는 게시글인가
		//										   => BoardMapper
		//String commentWriter = user.getUsername();
		
		Long boardNo = crd.getRefBoardNo();
		boardService.findByBoardNo(boardNo);
		Comment comment = Comment.of(user.getUsername(), crd.getCommentContent(), boardNo);

		commentMapper.save(comment);
	}

	public List<CommentResponseDto> findByRefBoardNo(Long boardNo) {
		boardService.findByBoardNo(boardNo);
		/*
		List<Comment> c = commentMapper.findByBoardNo(boardNo);
		List<CommentResponseDto> comments = new ArrayList();
		for(int i = 0; i < c.size(); i++) {
			CommentResponseDto crd = CommentResponseDto.from(c.get(i));
			comments.add(crd);
		}
		*/
		return commentMapper.findByBoardNo(boardNo)
							.stream()
							.map(CommentResponseDto::from)
							.toList();
	}
	
	/*
	 * 앞에 나와서 발표 -> 저랑 1:1대화 
	 * 
	 * 오늘 제출 : 기획 문서(수업 끝나기 전까지)
	 * 
	 * 1. 프로젝트 명 : 멋찐쁘로젝뜨
	 * 2. 한 줄 소개 : "누구"의 어떤 "불편함"을 "어떻게" 해결하는 서비스 
	 * 3. 핵심 기능 한 개 : 진짜로 프로젝트에서 제일 중요한 핵심기능 딱 한개만
	 * 4. 나머지 기능 목록 : 꼭 만들고 싶은것 / 시간 남으면 만들 것
	 * 5. 테이블 설계 목록 : 테이블명, 주요컬럼, 연결관계
	 * 6. API 목록 : URL(/api/tables), 메소드, 로그인 필요여부
	 * 7. 날짜별 계획 : 12/28 ~ 1/4(아주 구체적이고 지킬 수 있는 상세한 계획)
	 * 8. 이승철에게 도움을 받아야하는 부분 : ???
	 * 
	 * 성의있게 작성하기(이쁘게 안꾸며도됨 텍스트만 있어도됨) + AI 사용해도됨 => 내용에 대해서 질문할거임
	 */
	
	
	
	
	
	
	

}
