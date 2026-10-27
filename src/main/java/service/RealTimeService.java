package service;

import java.time.LocalDateTime;

public class RealTimeService implements TimeService
{
  public  LocalDateTime now()
    {
        return LocalDateTime.now();
    }

}
