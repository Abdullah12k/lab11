package com.example.lab11.Repository;

import com.example.lab11.Model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PostRepository  extends JpaRepository<Post, Integer>{
    Post findPostById(Integer id);
    // 1
    @Query("select p from Post p where p.categoryId = ?1")
    List<Post> findPostByCategoryId(Integer categoryId);

    // 2
    @Query("select p from Post p where p.userId = ?1")
    List<Post> findPostByUserId(Integer userId);

    // 3
    @Query("select p from Post p where lower( p.title) = lower( ?1) ")
    List<Post> findPostByTitle(String title);

    // 4
    @Query("select p from Post p where p.publishDate = ?1 ")
    List<Post> findPostByPublishDate(LocalDateTime date);

    // 5
    @Query("select p from Post p where p.publishDate between ?1 and ?2")
    List<Post> findPostByPublishDateBetween(LocalDateTime date1, LocalDateTime date2);

    // 6
    @Query("select p from Post p where lower(p.content) like lower( concat('%', :content, '%'))")
    List<Post> findPostByContentContainingIgnoreCase(String content);

    // 7
    @Query("select p from Post p where p.title like concat('%', ?1, '%')")
    List<Post> findPostByTitleContaining(String content);

    // 8
    @Query("select p from Post p where p.id in (select c.postId from Comment c where c.userId = ?1)")
    List<Post> findPostsCommentedByUser(Integer userId);
}
