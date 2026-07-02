package com.example.lab2.services;
import org.springframework.stereotype.Service;
import com.example.lab2.model.Comment;
import com.example.lab2.proxies.CommentNotificationProxy;
import com.example.lab2.repositories.CommentRepository;

@Service
public class CommentService {
    private final CommentRepository commentRepository;
    private final CommentNotificationProxy notificationProxy;
    public CommentService(CommentRepository commentRepository,
                          CommentNotificationProxy notificationProxy) {
        this.commentRepository = commentRepository;
        this.notificationProxy = notificationProxy;
        System.out.println("[INIT] CommentService created!");
    }

    public void publishComment(Comment comment) {
        System.out.println("\n>> Publishing: " + comment);
        commentRepository.storeComment(comment);
        notificationProxy.sendNotification(comment);
        System.out.println(">> Done!\n");
    }
}
