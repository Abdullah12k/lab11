package com.example.lab11.Repository;

import com.example.lab11.Model.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Integer> {

    Comment findCommentById(Integer id);
    // 9
    @Query("select c from Comment c where c.commentDate = ?1")
    List<Comment> findCommentByCommentDate(LocalDateTime commentDate);

    // 10
    @Query("select c from Comment c where c.userId = ?1")
    List<Comment> findCommentByUserId(Integer userId);

    // 11
    @Query("select c from Comment c where c.postId = ?1")
    List<Comment> findCommentByPostId(Integer postId);

    // 12
    // lower means the content in the database and in path variable will be lowercase
    // so every content would be included
    @Query("select c from Comment c where lower(c.content) like lower(concat('%', ?1, '%'))")
    List<Comment> findCommentByContentContainingIgnoreCase(String content);

    // 13
    @Query("select c from Comment c order by c.commentDate desc")
    List<Comment> findAllCommentsOrderedByDate();
}
