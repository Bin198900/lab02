package com.example.lab2.repositories;
import org.springframework.stereotype.Repository;
import com.example.lab2.model.Comment;
@Repository public class FileCommentRepository implements CommentRepository {
    @Override
    public void storeComment(Comment comment) {
        System.out.println("  [File] Storing: " + comment);
    }
}
