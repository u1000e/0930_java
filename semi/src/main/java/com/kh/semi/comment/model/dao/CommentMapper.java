package com.kh.semi.comment.model.dao;

import java.util.List;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.semi.comment.model.vo.Comment;

@Mapper
public interface CommentMapper {

	@Insert("INSERT INTO SEMI_COMMENT VALUES(SEQ_SCN.NEXTVAL, #{commentWriter}, #{commentContent}, DEFAULT, DEFAULT, #{refBoardNo})")
	void save(Comment comment);

	
	@Select("""
				SELECT
				       COMMENT_NO
				     , COMMENT_WRITER
				     , COMMENT_CONTENT
				     , CREATE_DATE
				     , STATUS
				     , REF_BOARD_NO
				  FROM
				       SEMI_COMMENT
				 WHERE
				       STATUS = 'N'
				   AND
				       REF_BOARD_NO = #{boardNo}
				 ORDER
				    BY
				       CREATE_DATE DESC
			""")
	List<Comment> findByBoardNo(Long boardNo);

}
