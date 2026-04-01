package br.com.unipar.framework.command;

import br.unipar.framework.miniframework.ComandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class EmailCommand implements ComandHandler {
    @Override
    public Response handler(Request request) {
        if (request.getArgs() == null || request.getArgs().isEmpty()){
            return Response.badRequest("Erro, vc precisa digitar um nome apos a opção email");
        }

        String NomeUsuario = request.getArgs().get(0);
        String Email = NomeUsuario.trim() + "@Gmail.com";

        return Response.ok("email gerado = " + Email);
    }
}
