package com.example.timeConverter.Controller;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:8081")

public class TimeController {

  @GetMapping("/convert-time")
  public String convertTime(@RequestParam String time24) {

    try {
        
      DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("HH:mm");
      DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("h:mm a", Locale.ENGLISH);

      LocalTime time = LocalTime.parse(time24, inputFormatter);
      return outputFormatter.format(time);
    }
    catch (Exception e) {
      return "Fel: Använd formatet HH:mm, t.ex. 13:00";
    }
  }
  
}
