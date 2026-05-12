package com.example.lab11.Service;

import com.example.lab11.Api.ApiException;
import com.example.lab11.Model.Post;
import com.example.lab11.Repository.CategoryRepository;
import com.example.lab11.Repository.PostRepository;
import com.example.lab11.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;

    public List<Post> getPosts() {
        return postRepository.findAll();
    }

    public void addPost(Post post){
        if (userRepository.findUserById(post.getUserId()) == null){
            throw new ApiException("you need to register to post");
        }
        if (categoryRepository.findCategoryById(post.getCategoryId()) == null){
            throw new ApiException("no category found with this category id");
        }
        postRepository.save(post);
    }

    public void updatePost(Integer id, Post post){
        Post oldPost = postRepository.findPostById(id);
        if (oldPost == null){
            throw new ApiException("post not found");
        }
        oldPost.setUserId(post.getUserId());
        oldPost.setCategoryId(post.getCategoryId());
        oldPost.setTitle(post.getTitle());
        oldPost.setContent(post.getContent());
        postRepository.save(oldPost);
    }

    public void deletePost(Integer id){
        Post delete = postRepository.findPostById(id);
        if (delete == null){
            throw new ApiException("post not found");
        }
        postRepository.delete(delete);
    }

    public List<Post> getPostsByUser(Integer userId){
        List<Post> postsByUser = postRepository.findPostByUserId(userId);
        if (postsByUser.isEmpty()){
            throw new ApiException("no posts found for this user");
        }
        return postsByUser;
    }
    public List<Post> getPostsByCategory(Integer categoryId){
        List<Post> postsByCategory = postRepository.findPostByCategoryId(categoryId);
        if (postsByCategory.isEmpty()){
            throw new ApiException("no posts found in this category");
        }
        return postsByCategory;
    }
    public List<Post> getPostsByTitle(String title){
        List<Post> postByTitle = postRepository.findPostByTitle(title);
        if (postByTitle.isEmpty()){
            throw new ApiException("no post found with this title");
        }
        return postByTitle;
    }
    public List<Post> getPostsByPublishDate(LocalDateTime date){
        List<Post> postByPublishDate = postRepository.findPostByPublishDate(date);
        if (postByPublishDate.isEmpty()){
            throw new ApiException("no posts found in this date");
        }
        return postByPublishDate;
    }
    public List<Post> getPostsBetweenPublishDate(LocalDateTime date1, LocalDateTime date2){
        List<Post> postByPublishDateBetween = postRepository.findPostByPublishDateBetween(date1, date2);
        if (postByPublishDateBetween.isEmpty()){
            throw new ApiException("no posts found in this date range");
        }
        return postByPublishDateBetween;
    }

    public List<Post> getPostsContain(String content) {
        List<Post> haveContent = postRepository.findPostByContentContainingIgnoreCase(content);
        if (haveContent.isEmpty()){
            throw new ApiException("no content contain what you searched");
        }
        return haveContent;
    }
    public List<Post> getPostsByTitleContaining(String title) {
        List<Post> posts = postRepository.findPostByTitleContaining(title);
        if (posts.isEmpty()){
            throw new ApiException("no posts found with this title");
        }
        return posts;
    }

    public List<Post> getPostsCommentedByUser(Integer userId) {
        List<Post> posts = postRepository.findPostsCommentedByUser(userId);
        if (posts.isEmpty()){
            throw new ApiException("no posts found commented by this user");
        }
        return posts;
    }
}
