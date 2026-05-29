package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PrototypeTest {

    @Test
    public void testClonagemDeContrato() {
        Contrato contratoTemplate = new Contrato("Regras padrão de prestação de serviços.");

        Contrato contratoJoao = contratoTemplate.clone();
        contratoJoao.setNomeCliente("João");

        Contrato contratoMaria = contratoTemplate.clone();
        contratoMaria.setNomeCliente("Maria");

        assertNotSame(contratoTemplate, contratoJoao);
        assertEquals("Regras padrão de prestação de serviços. Assinado por: João", contratoJoao.getResumo());
        assertEquals("Regras padrão de prestação de serviços. Assinado por: Maria", contratoMaria.getResumo());
    }
}