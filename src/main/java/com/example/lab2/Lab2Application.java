package com.example.lab2;

import com.example.lab2.lifecycle.managed.ManagedBean;
import com.example.lab2.lifecycle.prototype.RequestProcessor;
import com.example.lab2.lifecycle.singleton.ServiceA;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.example.lab2.Config.AppConfig;
import com.example.lab2.model.Comment;
import com.example.lab2.services.CommentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import com.example.lab2.lifecycle.prototype.*;

@SpringBootApplication
public class Lab2Application {

    public static void main(String[] args) {
        System.out.println("\n=== Vong doi Bean ===");
        var ctx = new AnnotationConfigApplicationContext(AppConfig.class);
        var bean = ctx.getBean(ManagedBean.class);
        bean.doWork();
        System.out.println("\n=== Singleton ===");
        var a1 = ctx.getBean(ServiceA.class);
        var a2 = ctx.getBean(ServiceA.class);
        System.out.println("a1 == a2 ? " + (a1 == a2));        // -> true
        System.out.println("\n=== Prototype ===");
        var p1 = ctx.getBean(RequestProcessor.class);
        var p2 = ctx.getBean(RequestProcessor.class);
        var p3 = ctx.getBean(RequestProcessor.class);
        p1.process("Request A");
        p2.process("Request B");
        p3.process("Request C");
        System.out.println("p1 == p2 ? " + (p1 == p2));        // -> false
        System.out.println("p1 == p3 ? " + (p1 == p3));        // -> false
        ctx.close();


    }
}
