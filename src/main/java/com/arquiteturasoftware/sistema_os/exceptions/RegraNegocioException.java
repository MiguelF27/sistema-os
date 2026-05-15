package com.arquiteturasoftware.sistema_os.exceptions;

// Usamos RuntimeException para criar exceções "Unchecked"
public class RegraNegocioException extends RuntimeException {
    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}