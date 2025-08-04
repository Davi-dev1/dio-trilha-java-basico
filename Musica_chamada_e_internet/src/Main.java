import java.util.Scanner;


public class Main {
    private final static Scanner scanner = new Scanner(System.in);


    public static void main(String[] args) {

        int option;
   MusicPlayer musicPlayer = null;
   PhonePlayer phonePlayer = null;
   InternetPlayer internetPlayer = null;
   while(true){
       System.out.println("Escolha sua opção :");
       System.out.println("1 - Usar o Telefone ");
       System.out.println("2 - Usar o tocador de música");
       System.out.println("3 - Usar o Navegador de internet   ");
       System.out.println("4 - Sair do programa");
       option = scanner.nextInt();
       if (option == 1 ){
         phonePlayer = createPhone();
       }else if(option == 2){
           musicPlayer = createMusic();
       }if (option == 3){
             internetPlayer = createInternet();
       }else if(option == 4){
           break;
       }else {
           System.out.println("Opção Inválida");
       }


   }

    }

    private static InternetPlayer createInternet() {
        Navegador internet = new Navegador();
        int choose;
        while(true){

            System.out.println("Escolha o que você quer fazer : ");
            System.out.println("1 - Exibir a Página");
            System.out.println("2 - Adicionar Nova Aba");
            System.out.println("3 - Atualizar Página");
            choose = scanner.nextInt();
            if (choose == 1 ) {
                internet.showPage();
            }else if (choose == 2){
                internet.addNewPage();
            }else if(choose == 3){
                internet.refreshPage();
            }


        }
    }

    private static PhonePlayer createPhone() {
        Phone init = new Phone();
        int choice;
        while(true){

            System.out.println("Escolha o que você quer fazer : ");
            System.out.println("1 - Ligar ");
            System.out.println("2 - Atender");
            System.out.println("3 - Inicar o correio de voz ");
            choice = scanner.nextInt();
            if (choice == 1 ) {
                init.callPhone();
            }else if (choice == 2){
                init.toMeet();
            }else if(choice == 3){
                init.voiceMail();
            }


        }
    }

    private static MusicPlayer createMusic() {
        Mp3 player = new  Mp3();
        int escolha;
        while(true){

            System.out.println("Escolha o que você quer fazer : ");
            System.out.println("1 - Ouvir musica");
            System.out.println("2 - Pausar Música");
            System.out.println("3 - Selecionar outra música");
            escolha = scanner.nextInt();
             if (escolha == 1 ) {
             player.playMusic();
             }else if (escolha == 2){
                 player.stopMusic();
            }else if(escolha == 3){
                 player.selectMusic();
             }


        }
    }
}