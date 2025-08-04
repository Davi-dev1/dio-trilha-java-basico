public class Navegador implements InternetPlayer {


    @Override
    public void showPage() {
        System.out.println(" Mostrando Página... ");
    }

    @Override
    public void addNewPage() {
        System.out.println(" Adicionando nova  Página ");
    }

    @Override
    public void refreshPage() {
        System.out.println(" Atualizando Página ");
    }
}
