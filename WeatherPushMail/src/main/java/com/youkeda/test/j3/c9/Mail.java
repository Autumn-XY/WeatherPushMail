package com.youkeda.test.j3.c9;

import javax.mail.*;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import java.util.Properties;

/**
 * 邮件操作
 */
public class Mail {
    public static void main(String[] args) {
        try {
            final String SSL_FACTORY = "javax.net.ssl.SSLSocketFactory";

            //配置邮箱信息
            Properties props = System.getProperties();
            //邮件服务器
            props.setProperty("mail.smtp.host", "smtp.qq.com");
            props.setProperty("mail.smtp.socketFactory.class", SSL_FACTORY);
            props.setProperty("mail.smtp.socketFactory.fallback", "false");
            //邮件服务器端口
            props.setProperty("mail.smtp.port", "465");
            props.setProperty("mail.smtp.socketFactory.port", "465");
            //鉴权信息
            props.setProperty("mail.smtp.auth", "true");
            //建立邮件会话
            Session session = Session.getDefaultInstance(props, new Authenticator() {
                //身份认证
                protected PasswordAuthentication getPasswordAuthentication() {
                    //账户授权码
                    return new PasswordAuthentication("2371566410@qq.com", "pevepwritbobdibb");
                }
            });
            //建立邮件对象
            MimeMessage message = new MimeMessage(session);
            //设置邮件的发件人
            message.setFrom(new InternetAddress("2371566410@qq.com"));
            //设置邮件的收件人
            message.setRecipients(Message.RecipientType.TO, "2371566410@qq.com");
            //设置邮件的主题
            message.setSubject("");
            //文本部分
            String content = WeatherNotice.main();
            message.setContent(content, "text/html;charset=UTF-8");
            message.saveChanges();
            //发送邮件
            Transport.send(message);
            System.out.println("Send complete");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
