package com.arquiteturasoftware.sistema_os.exceptions;

public class AcessoNegadoException extends RegraNegocioException {
    public AcessoNegadoException(String mensagem) {
        super(mensagem);
    }
}