package com.arquiteturasoftware.sistema_os.exceptions;

public class EntidadeNaoEncontradaException extends RegraNegocioException {
    public EntidadeNaoEncontradaException(String mensagem) {
        super(mensagem);
    }
}