public interface MusicPlayer {
    //modificador private , protetct não são permitidos , o public é aceito se ele ter vinculo com uma variavel para inicializar
    //  String muic ="Parabéns para você";
    //interfaces trabalha com propriedades final então é redundante vc declarar uma como final já que ela por padrão já é
    //Todas as propriedades que declararmos em nossas propriedades da interface obrigatoriamente são : public , final e static.
  // interfaces não aceitam construtores ( isso aqui : public MusicPlayer(){}) ela só aceita a implentação de metódos , pois ela não é uma classe só aceitará a implementação de algumas regras .

    void playerMusic();


    void pauseMusic();



    void stopMusic();






}
//uma inteface trabalha apenas com metódos abastratos
