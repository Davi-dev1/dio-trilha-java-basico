//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.io.PrintStream;
import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
import model.MenuOption;
import model.UserModel;

public class Main {
    private static final UserDao dao = new UserDao();
    private static final Scanner scanner;

    public static void main(String[] args) {
        while(true) {
            System.out.println("Bem vindo ao cadastro de usuarios selecione a operação desejada : ");
            System.out.println("1 - Cadastrar   ");
            System.out.println("2 - Atualizar ");
            System.out.println("3 - Excluir ");
            System.out.println("4 - Buscar por identificador ");
            System.out.println("5 - Listar    ");
            System.out.println("6 - Sair");
            int userInput = scanner.nextInt();
            MenuOption selectedOPtion = MenuOption.values()[userInput - 1];
            switch (selectedOPtion) {
                case SAVE:
                    UserModel user = dao.save(requestTosave());
                    System.out.printf("Usuário cadastrado com sucesso %s", user);
                    break;
                case UPDATE:
                    UserModel userUpdated = dao.update(requestToUpdate());
                    System.out.printf("Informações do Usuário atualizadas com sucesso %s", userUpdated);
                    break;
                case DELETE:
                    dao.delete(requestId());
                    System.out.println("Usuário excluido com sucesso");
                    break;
                case FIND_BY_ID:
                    long id = requestId();
                    UserModel userFind = dao.findById(id);
                    System.out.printf("Usuário encontrado com sucesso %s", userFind);
                    System.out.printf("Usuario com id %s", id);
                    break;
                case FIND_ALL:
                    List<UserModel> users = dao.findAll();
                    System.out.println("Usuários cadastrados ");
                    System.out.println("======================");
                    PrintStream var10001 = System.out;
                    Objects.requireNonNull(var10001);
                    users.forEach(var10001::println);
                    System.out.println("======================");
                    break;
                case EXIT:
                    System.exit(0);
            }
        }
    }

    private static long requestId() {
        System.out.println("Informe o identificador do usuário");
        return scanner.nextLong();
    }

    private static UserModel requestTosave() {
        System.out.println("Informe o nome do usuário");
        String name = scanner.next();
        System.out.println("Informe o email do usuário");
        String email = scanner.next();
        System.out.println("Informe a data de nascimento  do usuário (dd//MM/yyyy)");
        String BirthdayString = scanner.next();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM//yyyy");
        OffsetDateTime Birthday = OffsetDateTime.parse(BirthdayString, formatter);
        return new UserModel(0L, name, email, Birthday);
    }

    private static UserModel requestToUpdate() {
        System.out.println("Informe o identificador do usuário");
        long id = scanner.nextLong();
        System.out.println("Informe o nome do usuário");
        String name = scanner.next();
        System.out.println("Informe o email do usuário");
        String email = scanner.next();
        System.out.println("Informe a data de nascimento  do usuário (dd//MM/yyyy)");
        String BirthdayString = scanner.next();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM//yyyy");
        OffsetDateTime Birthday = OffsetDateTime.parse(BirthdayString, formatter);
        return new UserModel(id, name, email, Birthday);
    }

    static {
        scanner = new Scanner(System.in);
    }
}
