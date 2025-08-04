//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
      Clock brlclock = new BrazilianClock();
    brlclock.setSecond(0);
    brlclock.setMinute(0);
    brlclock.setHour(25);
        System.out.println(brlclock.getTime());

        System.out.println(new USAClock().convert(brlclock).getTime());

    }
}