//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // variaveis estáticas são aquelas que temos acesso em nossa classe, ou seja ela não pertence a uma instancia e sim a nossa classe ou interface

        /*   var musicPlayer = new MusicPlayer() {
            @Override
            public void playerMusic() {
                System.out.println("Tocando a música");

            }

            @Override
            public void pauseMusic() {

            }

            @Override
            public void stopMusic() {

            }
        };
           musicPlayer.playerMusic();
        //acima é uma classe anonima que é criada a partir de uma instancia

        var musicPlayer2 = new MusicPlayer() {
            @Override
            public void playerMusic() {
                System.out.println("Tocando a música");

            }

            @Override
            public void pauseMusic() {

            }

            @Override
            public void stopMusic() {

            }
        };
        musicPlayer.playerMusic();
        System.out.println("1 ".getClass());
        System.out.println(musicPlayer.getClass());
        System.out.println(musicPlayer2.getClass());
    }
    //As classes anonimas geram nomes bem estranhos : class Main$1 justamnete por não existir um diretório onde elas podem existir.
*/
        Computer musicPlayer = new Computer();
        runMusic(musicPlayer);
        runVideo(musicPlayer);

    }

    public static void runVideo(videoPlayer videoPlayer){
        videoPlayer.playerVideo();

    }
    public static  void runMusic(MusicPlayer musicPlayer){
        musicPlayer.playerMusic();

    }

}
