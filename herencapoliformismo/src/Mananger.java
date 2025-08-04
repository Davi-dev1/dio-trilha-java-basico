public non-sealed class Mananger extends Employee {
    private String login;

    private String password;

    private double comission;

    @Override
    public String getCode(){
        return "MN " +this.code;
    }
    // quem for mananger no seu code vai receber tipo um id identificando ele como mananger, o mesmo se aplica ao salesman

    public Mananger(String code, String name, String adress, int age, double salary,String login,String password,double comission) {
        super(code, name, adress, age, salary);
      this.login =login    ;
      this.password = password ;
      this.comission  = comission;

    }

    public Mananger() {
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public double getComission() {
        return comission;
    }

    public void setComission(double comission) {
        this.comission = comission;
    }

    @Override
    public double getFullSalary() {
        return this.salary + this.comission;
    }

    public double getFullSalary(double extra){
        return this.getFullSalary() + extra;
    }//sobrecarga de metódo gera dois metódos diferentes porém com assinaturas diferentes (parametros diferentes)



}
