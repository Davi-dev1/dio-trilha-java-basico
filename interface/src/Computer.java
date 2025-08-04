public class Computer implements videoPlayer,MusicPlayer {
    @Override
    public void playerMusic() {
        System.out.println("O computador está tocando a  música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("O computador está pausando a  música");
    }

    @Override
    public void stopMusic() {
        System.out.println("O computador está parando a  música");
    }


    @Override
    public void playerVideo() {
        System.out.println("O computador está reproduzindo o vídeo");
    }

    @Override
    public void pauseVideo() {
        System.out.println("O computador está pausando o vídeo");
    }

    @Override
    public void stopVideo() {
        System.out.println("O computador está parando o vídeo");
    }


}
