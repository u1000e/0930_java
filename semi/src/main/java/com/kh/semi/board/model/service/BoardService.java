package com.kh.semi.board.model.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.semi.auth.model.vo.CustomUserDetails;
import com.kh.semi.board.model.dao.BoardMapper;
import com.kh.semi.board.model.dto.BoardRequestDto;
import com.kh.semi.board.model.dto.BoardResponseDto;
import com.kh.semi.board.model.vo.Board;
import com.kh.semi.board.model.vo.BoardSummary;
import com.kh.semi.exception.CustomAuthenticationException;
import com.kh.semi.file.FileService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardMapper boardMapper;
	private final FileService fileService;

	public void save(BoardRequestDto brd, MultipartFile file, CustomUserDetails user) {
		// log.info("{}", fileService.getClass());
		// 작업 프로세스
		// String filePath = fileService.store(file);
		// DB에 갈 모양을 만들기
		/*
		Board board = Board.builder()
						   .boardTitle(brd.getBoardTitle())
						   .boardContent(brd.getBoardContent())
						   .boardWriter(user.getUsername())
						   .fileUrl(filePath)
						   .build();
		
		List a = List.of("1", "2", "3");
		Map m = Map.of("d", "f");
		*/
		//String filePath = fileService.store(file);
		//Board board = Board.of(brd, user.getUsername(), storeIfPresent(file));
		boardMapper.save(Board.of(brd, user.getUsername(), storeIfPresent(file)));
		// 서비스에서 조립코드를 뺴버렸기 때문에 무엇을 하는지만 보임
		// 제목 앞뒤 공백을 제거한 것 처럼 글 만들때 규칙을 한곳에 모을 수 있음
	}
	
	private String storeIfPresent(MultipartFile file) {
		return file != null ? fileService.store(file) : null;
	}

	public List<BoardSummary> findAll(int page) {
		//List<BoardSummary> boards = boardMapper.findAll(page * 5, 5);
		//log.info("{}", boards);
		/*
		 * 따로 만들어야 하는 때 : 조회한 값과 내보낼 값이 다를 때
		 * => 규칙이라서 DTO를 만드는게 아님 => 모양이 다르니까 만드는 것
		 * --------------------------------------------------------------
		 * 
		 * 나가면 안 되는 값이 있음  => CustomUserDetails => 비밀번호, Stutus => 응답용 Response
		 * 
		 * 테이블을 그대로 스캔      => Board를 바로내보냄   => status같은 내부값이 나감
		 * 
		 * 여러 조회 결과를 합침     => 게시글 + 파일 / 게시글 + 댓글
		 * 
		 * 값을 더하거나 바꾸어야함   => "하루 전", "한 시간 전", "내 게시글" => 요런 작업은 앞단에서 해결
		 * 
		 * ---------------------------------------------------------------
		 * 
		 * 이 클래스의 모든 필드를 사용자가 봐도 괜찮은가? => OK => 그대로 응답
		 */
		return boardMapper.findAll(page * 5, 5);
	}

	public BoardResponseDto findByBoardNo(Long boardNo) {
		/*
		Board board = boardMapper.findByBoardNo(boardNo)
								 .orElseThrow(() -> new RuntimeException("잘못된 요청입니다."));
	    */
		return BoardResponseDto.from(boardMapper.findByBoardNo(boardNo)
				 			   .orElseThrow(() -> new RuntimeException("잘못된 요청입니다.")));
	}

	public void updateBoard(BoardRequestDto brd, Long boardNo, MultipartFile file, CustomUserDetails user) {
		/*
		// 게시글이 존재하는 게시글인지 확인
		BoardResponseDto board = findByBoardNo(boardNo);
		// 게시글 작성자 검증
		if(!board.getBoardWriter().equals(user.getUsername())) {
			throw new CustomAuthenticationException("잘못된 요청입니다.");
		}
		*/
		validateUser(boardNo, user.getUsername());
		// 파일을 업로드
		String filePath = null;
		if(file != null) {
			filePath = fileService.store(file);
		}
		
		Board updateBoard = Board.of(brd, user.getUsername(), filePath);
		// UPDATE문을 수행
		boardMapper.updateBoard(updateBoard, boardNo);
	}

	public void deleteByBoardNo(Long boardNo, CustomUserDetails user) {
		validateUser(boardNo, user.getUsername());
		boardMapper.deleteByBoardNo(boardNo);
	}
	
	private void validateUser(Long boardNo, String username) {
		// 게시글이 존재하는 게시글인지 확인
		BoardResponseDto board = findByBoardNo(boardNo);
		// 게시글 작성자 검증
		if(!board.getBoardWriter().equals(username)) {
			throw new CustomAuthenticationException("잘못된 요청입니다.");
		}
	}
	/*
	 * BOARD CRUD 끝!
	 * 
	 * 출발선! => 돌아가는 코드를 AI가 작성해줬을 때 이것을 알아보기 위함
	 *       => 이상한 요청이 와도 버틸 수 있는지, 왜 이렇게 짯는지
	 * 
	 * 남의 글을 수정/삭제하면 거절된다.
	 * 없는 글, 이미 삭제된 글을 수정/삭제하면 거절된다.
	 * 제목을 비우거나 공백만 보내면 400을 응답한다.
	 * 파일 없이 수정요청을 보내도 기존 첨부파일이 존재한다.
	 * 에러가 발생해도 500페이지가 아니라 이유가 담긴 메시지를 응답한다.
	 * 삭제 요청이 DB까지 가는 흐름을 코드 없이 설명할 수 있다.
	 * 작성자 확인을 왜 화면단이 아니라 서버에서 하는지에 대해 설명할 수 있다.
	 */
	
	
	
	
	

	
	
}
