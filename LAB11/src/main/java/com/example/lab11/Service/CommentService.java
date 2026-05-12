package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Comment;
import com.example.lab11.Repository.CommentRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final UserRepository userRepository;
    private final PostRepository postRepository;

    public List<Comment> getComments() {
        return commentRepository.findAll();
    }

    public void addComment(Comment comment) {
        if (userRepository.findUserById(comment.getUserId()) == null){
            throw new ApiException("no user found");
        }
        if (postRepository.findPostById(comment.getPostId()) == null){
            throw new ApiException("no post found with this id");
        }
        commentRepository.save(comment);
    }

    public void updateComment(Integer id, Comment comment){
        Comment oldComment = commentRepository.findCommentById(id);
        if (oldComment == null){
            throw new ApiException("comment not found");
        }
        oldComment.setContent(comment.getContent());
        oldComment.setCommentDate(comment.getCommentDate());
        commentRepository.save(oldComment);
    }

    public void deleteComment(Integer id){
        Comment delete = commentRepository.findCommentById(id);
        if (delete == null){
            throw new ApiException("comment not found");
        }
        commentRepository.delete(delete);
    }
    public List<Comment> getCommentsByDate(LocalDateTime date){
        return commentRepository.findCommentByCommentDate(date);
    }
    public List<Comment> getCommentsByUser(Integer userId){
        List<Comment> commentsByUser = commentRepository.findCommentByUserId(userId);
        if (commentsByUser.isEmpty()){
            throw new ApiException("no comments found for this user");

        }
        return commentsByUser;
    }
    public List<Comment> getCommentsByPostId(Integer postId){
        List<Comment> commentsByPost = commentRepository.findCommentByPostId(postId);
        if (commentsByPost.isEmpty()){
            throw new ApiException("no comments found for this post");
        }
        return commentsByPost;
    }
    public List<Comment> getCommentsByContent(String content){
        return commentRepository.findCommentByContentContainingIgnoreCase(content);
    }
    public List<Comment> getCommentsOrderedByDate() {
        List<Comment> comments = commentRepository.findAllCommentsOrderedByDate();
        if (comments.isEmpty()) throw new ApiException("no comments found");
        return comments;
    }
}
