public non-sealed   class USAClock extends Clock {

   private  String  periodIndicator;

    public String getPeriodIndicator() {
        return periodIndicator;
    }

  public void setAfterMidDay(){
        this.periodIndicator = "PM";

  }

    public void setBeforeMidDay(){
        this.periodIndicator = "AM";

    }

    public void setHour(int hour) {
        setAfterMidDay();
        if ((hour >= 12) && (hour <=23)){
            setBeforeMidDay();
            this.hour = hour -12;
        }else if (hour >=24){
            this.hour = 0;
        }else {
            this.hour= hour;
        }
    }


    @Override
   public  Clock convert(Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();
        switch (clock) {
            case USAClock usaClock -> {
                this.hour = usaClock.getHour();
               this.periodIndicator = usaClock.getPeriodIndicator();


            }


            case BrazilianClock brazilianClock -> this.setHour(brazilianClock.getHour());
        }

        return this;
    }

    @Override
    public String getTime() {
        return super.getTime() + " "  +this.periodIndicator;
    }
}
