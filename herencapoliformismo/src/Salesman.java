public final class Salesman extends Employee {// quando voce define uma classe como final, ninguém pode extender sua classe
    // o extends funciona para extender alguma outra classe que precisa receber os mesmos atributos da classe presente

    private double percentPerSold;


    private double soldAmount;

    public Salesman(String code, String name, String adress, int age, double salary, double percentPerSold,double soldAmount) {
        super(code, name, adress, age, salary); //o super aciona algum comportamento da classe pai que esta sendo instanciada

    }
    @Override
    public String getCode(){
        return "SL " +super.getCode();
    }

    @Override
    public double getFullSalary() {
        return this.salary + (soldAmount * percentPerSold /100);
    }  // a sobrescrita sobrescreve um comportamento


    public Salesman() {
        this.percentPerSold = percentPerSold;
        this.soldAmount = soldAmount;
    }

    public double getPercentPerSold() {
        return percentPerSold;
    }

    public void setPercentPerSold(double percentPerSold) {
        this.percentPerSold = percentPerSold;
    }

    public double getSoldAmount() {
        return soldAmount;
    }

    public void setSoldAmount(double soldAmount) {
        this.soldAmount = soldAmount;
    }
}
