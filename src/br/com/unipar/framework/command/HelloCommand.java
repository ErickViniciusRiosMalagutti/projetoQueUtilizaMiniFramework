package br.com.unipar.framework.command;

import br.unipar.framework.miniframework.ComandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class HelloCommand implements ComandHandler {
    @Override
    public Response handler(Request request){
        String nome = request.getArgs().isEmpty() ?
                "Hello World!" : request.getArgs().toString();
        return Response.ok("hello " + nome);
    }

}
