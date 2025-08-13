package com.example.mvp_cine.infrastructure.mailing;

import com.example.mvp_cine.application.dtos.responses.ConfirmacionResDTO;
import com.example.mvp_cine.domain.ports.EmailSender;
import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmailService implements EmailSender {
    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    @Override
    public void enviarConfirmacionCompra(ConfirmacionResDTO confirmacionResDTO) throws Exception {
        Context context = new Context();
        context.setVariable("nombre", confirmacionResDTO.getUsuario().getNombre());
        context.setVariable("apellido", confirmacionResDTO.getUsuario().getApellido());
        context.setVariable("email", confirmacionResDTO.getUsuario().getEmail());
        context.setVariable("totalCompra", confirmacionResDTO.getTotal());
        context.setVariable("entradas", confirmacionResDTO.getEntradas());
        context.setVariable("imagenUrl", confirmacionResDTO.getImagenUrl());

        String html = templateEngine.process("compra", context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
        helper.setFrom("helenbonillag@gmail.com");
        helper.setTo("upegui0@gmail.com");
        helper.setSubject("Confirmación de compra");
        helper.setText(html, true);

        mailSender.send(message);
    }
}
