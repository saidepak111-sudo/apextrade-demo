package com.deepak.mail.Service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.deepak.mail.dto.Maildto;

import lombok.RequiredArgsConstructor;
@RequiredArgsConstructor
@Service
public class MailServiceImpl implements MailService {

    private final JavaMailSender mailSender;
    @Value("${app.mail.mailOwner}")
    private String mailOwner;
    @Value("${app.mail.subject}")
    private String subject;
    @KafkaListener(topics = "${app.kafka.topic.mail-events}", groupId = "${spring.kafka.consumer.group-id}")
    @Override
    public void  sendMail(Maildto maildto) {
        try {
            SimpleMailMessage  mailMessage=new SimpleMailMessage();
            mailMessage.setFrom(mailOwner);
            mailMessage.setTo(maildto.email());
            mailMessage.setSubject(subject);
            
            mailMessage.setText(createMail(maildto.userId(),maildto.stockSymbol(),maildto.stockType(),maildto.quantity(),maildto.targetValue()));
            mailSender.send(mailMessage);
            
        } catch (MailException e) {
             e.getStackTrace();
            return "Error while sending mail!!!";
        }
    }

    private String createMail(String userId,String stockSymbol, String stockType,int quantity,double targetValue) {
      return  """
               Hello ,
               User %s ,
               YOUR STOCK   : %s 
               TYPE         : %s
               QUANTITY     : %s
               TargetVALUE  : %s
              """.formatted(userId,stockSymbol,stockType,quantity,targetValue);
      
        
    }

}
