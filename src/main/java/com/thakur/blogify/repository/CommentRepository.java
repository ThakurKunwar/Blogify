package com.thakur.blogify.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.thakur.blogify.model.Comment;
import com.thakur.blogify.model.Post;

public interface CommentRepository extends JpaRepository<Comment,Long> {

	List<Comment> findByPostOrderByCreatedAtDesc(Post post);
}
