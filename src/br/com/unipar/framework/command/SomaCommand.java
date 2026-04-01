package br.com.unipar.framework.command;

import br.unipar.framework.miniframework.ComandHandler;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

public class SomaCommand implements ComandHandler {

    public Response handler(Request request) {
        if(request.getArgs().size() < 2){
            return Response.badRequest("uso deve ser: soma <num1> <num2>");
        }
        try {
            double num1 = Double.parseDouble(request.getArgs().get(0));
            double num2 = Double.parseDouble(request.getArgs().get(1));

            return Response.ok("RESULTADO= " + (num1 + num2));
        }catch (NumberFormatException e){
            return Response.badRequest("devem ser numeros validos");
        }


    }


    }
