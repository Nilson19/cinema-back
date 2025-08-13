package com.example.mvp_cine.domain.ports;

import com.example.mvp_cine.application.dtos.responses.ConfirmacionResDTO;

public interface EmailSender {
    void enviarConfirmacionCompra(ConfirmacionResDTO confirmacionResDTO) throws Exception;
}
