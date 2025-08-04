public class Mp3 implements MusicPlayer {


    @Override
    public  void playMusic() {
        System.out.println(" Reproduzindo Música ... ");
    }

    @Override
    public void stopMusic() {
        System.out.println(" Parando a música .... ");
    }

    @Override
    public void selectMusic() {
        System.out.println(" Selecionando a música ....");
    }
}
