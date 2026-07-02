package com.example.lab2.proxies;
import org.springframework.stereotype.Component;
import com.example.lab2.model.Comment;
@Component
public class EmailNotificationProxy implements CommentNotificationProxy {
    @Override
    public void sendNotification(Comment comment) {
        System.out.println("  [Email] Notification: " + comment);
    }
}
