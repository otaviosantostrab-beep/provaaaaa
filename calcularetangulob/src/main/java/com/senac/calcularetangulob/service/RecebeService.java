package com.senac.calcularetangulob.service;


import com.senac.calcularetangulob.dto.RetanguloDTO;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecebeService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @RabbitListener(queues = "provaOtavio")
    private void receberMenssagem(RetanguloDTO retanguloDTO){
        System.out.println(retanguloDTO.getAltura() + " " + retanguloDTO.getBase());
    }
}
