package manosunidasuy.proyectoasurs3.utils;
import org.hibernate.annotations.Cache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EnviarCorreo {
    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreo(String receptor, String subject, String text){
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(receptor);
        message.setSubject(subject);
        message.setText(text);
        mailSender.send(message);
    }
}

