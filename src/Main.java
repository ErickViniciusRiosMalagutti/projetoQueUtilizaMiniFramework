import br.com.unipar.framework.command.HelloCommand;
import br.com.unipar.framework.command.EmailCommand;
import br.com.unipar.framework.command.SomaCommand;
import br.unipar.framework.miniframework.Dispacher;
import br.unipar.framework.miniframework.Request;
import br.unipar.framework.miniframework.Response;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Dispacher dispacher = new Dispacher();

        dispacher.registerComand("hello", new HelloCommand());
        dispacher.registerComand("soma", new SomaCommand());
        dispacher.registerComand("email" , new EmailCommand());

        Scanner sc = new Scanner(System.in);

        System.out.println("Bem vindo. Digite um comando " + "ou(ex: 'hello alice') 'sair' para sair");

        while (true) {
            System.out.println(">");
            String input = sc.nextLine();

            if (input.equals("sair")) {
                System.out.println("Bye!");
                break;
            }
            Request request = Request.fromInput(input);
            Response response = dispacher.dispatch(request);

            System.out.println(response);
        }
    }
}