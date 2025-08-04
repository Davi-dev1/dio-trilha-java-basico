public non-sealed class BrazilianClock extends Clock {


    @Override
   public  Clock convert(final Clock clock) {
        this.second = clock.getSecond();
        this.minute = clock.getMinute();

        switch (clock) {
            case USAClock usaClock ->
                    this.hour = (usaClock.getPeriodIndicator().equals("PM")) ? usaClock.getHour() + 12 : usaClock.getHour();

            case BrazilianClock brazilianClock -> this.hour = brazilianClock.getHour();
        }

                return this;
            }
        }