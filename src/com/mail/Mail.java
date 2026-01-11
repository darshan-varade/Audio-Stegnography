/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mail;

import java.util.ArrayList;
import java.util.Properties;
import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.activation.FileDataSource;
import javax.mail.BodyPart;
import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;
import javax.swing.JOptionPane;

public class Mail {
    //Email Account Details****************************

    static String SMTP_HOST_NAME = "smtp.gmail.com";
    static int SMTP_HOST_PORT = 465;
    static String SMTP_AUTH_USER = "k.chinmayee8@gmail.com"; //email id of sender
    static String SMTP_AUTH_PWD = "chinu2000";//password of sender
    //************************************************

    public void sendAttachedEmail(String subj, ArrayList<String> attachFile, String mssg, String emailid) {

        try {
            Properties props = new Properties();

            props.put("mail.transport.protocol", "smtps");
            props.put("mail.smtps.host", SMTP_HOST_NAME);
            props.put("mail.smtps.auth", "true");
            props.put("mail.smtps.quitwait", "false");

            Session mailSession = Session.getDefaultInstance(props);
            mailSession.setDebug(true);
            Transport transport = mailSession.getTransport();

            MimeMessage message = new MimeMessage(mailSession);
            message.setSubject(subj);
            //3) create MimeBodyPart object and set your message text        
            BodyPart messageBodyPart1 = new MimeBodyPart();
            messageBodyPart1.setText(mssg);

            //4) create new MimeBodyPart object and set DataHandler object to this object   
            MimeBodyPart[] messageBodyPart = new MimeBodyPart[attachFile.size()];
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart1);
            DataSource source[] = new DataSource[attachFile.size()];
            System.out.println("Size" + attachFile.size() + " " + emailid);

            for (int i = 0; i < attachFile.size(); i++) {
                System.out.println("Ok");
                source[i] = new FileDataSource(attachFile.get(i));
                System.out.println("Ok1");
                messageBodyPart[i] = new MimeBodyPart();
                messageBodyPart[i].setDataHandler(new DataHandler(source[i]));
                System.out.println("Ok2");
                messageBodyPart[i].setFileName(attachFile.get(i));
                System.out.println("Ok3");
                multipart.addBodyPart(messageBodyPart[i]);
                System.out.println("Ok4");
            }
            System.out.println("After Add Part");

            //6) set the multiplart object to the message object    
            message.setContent(multipart);
            // message.setContent(mssg, "text/plain");

            message.addRecipient(Message.RecipientType.TO, new InternetAddress(emailid));

            transport.connect(SMTP_HOST_NAME, SMTP_HOST_PORT, SMTP_AUTH_USER, SMTP_AUTH_PWD);

            transport.sendMessage(message, message.getRecipients(Message.RecipientType.TO));
            transport.close();

        } catch (MessagingException ert) {
            JOptionPane.showMessageDialog(null,"Please check Internet Connection","Error",JOptionPane.INFORMATION_MESSAGE);
            System.out.println("\n Email Sending Error\n ");
            ert.printStackTrace(System.err);
        }
    }
    
    
    public void sendAttachedEmail1(String subj,String mssg, String emailid) {

        try {
            Properties props = new Properties();

            props.put("mail.transport.protocol", "smtps");
            props.put("mail.smtps.host", SMTP_HOST_NAME);
            props.put("mail.smtps.auth", "true");
            props.put("mail.smtps.quitwait", "false");

            Session mailSession = Session.getDefaultInstance(props);
            mailSession.setDebug(true);
            Transport transport = mailSession.getTransport();

            MimeMessage message = new MimeMessage(mailSession);
            message.setSubject(subj);
            //3) create MimeBodyPart object and set your message text        
            BodyPart messageBodyPart1 = new MimeBodyPart();
            messageBodyPart1.setText(mssg);

            //4) create new MimeBodyPart object and set DataHandler object to this object   
           // MimeBodyPart[] messageBodyPart = new MimeBodyPart[attachFile.size()];
            Multipart multipart = new MimeMultipart();
            multipart.addBodyPart(messageBodyPart1);
            //6) set the multiplart object to the message object    
            message.setContent(multipart);
            // message.setContent(mssg, "text/plain");

            message.addRecipient(Message.RecipientType.TO, new InternetAddress(emailid));

            transport.connect(SMTP_HOST_NAME, SMTP_HOST_PORT, SMTP_AUTH_USER, SMTP_AUTH_PWD);

            transport.sendMessage(message, message.getRecipients(Message.RecipientType.TO));
            transport.close();

        } catch (MessagingException ert) {
            JOptionPane.showMessageDialog(null,"Please check Internet Connection","Error",JOptionPane.INFORMATION_MESSAGE);
            System.out.println("\n Email Sending Error\n ");
            ert.printStackTrace(System.err);
        }
    }
}
