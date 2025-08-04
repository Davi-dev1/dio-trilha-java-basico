public class Phone implements PhonePlayer{
    @Override
    public void callPhone() {
        System.out.println(" Realizando Ligação .... ");
    }

    @Override
    public void toMeet() {
        System.out.println(" Atendendo o Telefone .... ");
    }

    @Override
    public void voiceMail() {
        System.out.println(" Iniciando coreio de voz .... ");
    }
}
