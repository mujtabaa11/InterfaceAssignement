package com.revature.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.revature.demo.client.MessageSender;

public class MainApp {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        MessageSender sender = context.getBean("messageSender", MessageSender.class);
        sender.processMessage();

        ((ClassPathXmlApplicationContext) context).close();
    }
}
