public  class Smartphone implements videoPlayer,MusicPlayer{

    @Override
    public void playerMusic() {
        System.out.println("O smartphone está tocando a  música");
    }

    @Override
    public void pauseMusic() {
        System.out.println("O smartphone está pausando a  música");
    }

    @Override
    public void stopMusic() {
        System.out.println("O smartphone está parando a  música");
    }


    @Override
    public void playerVideo() {
        System.out.println("O smartphone está reproduzindo o vídeo");
    }

    @Override
    public void pauseVideo() {
        System.out.println("O smartphone está pausando o vídeo");
    }

    @Override
    public void stopVideo() {
        System.out.println("O smartphone está parando o vídeo");
    }
}
//Numa interface vc tem liberdade para herdar propriedades que voce quiser
