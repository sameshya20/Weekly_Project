package com.nutritrack.service;
import com.nutritrack.entity.AppUser; import org.springframework.stereotype.Service;
@Service public class HealthCalculator {
 public double bmi(AppUser u){return u.getHeightCm()==null||u.getCurrentWeight()==null?0:u.getCurrentWeight()/Math.pow(u.getHeightCm()/100,2);}
 public String category(double bmi){if(bmi==0)return "Add your profile details";if(bmi<18.5)return "Underweight";if(bmi<25)return "Healthy range";if(bmi<30)return "Overweight";return "Obesity range";}
 public int maintenance(AppUser u){if(u.getAge()==null||u.getHeightCm()==null||u.getCurrentWeight()==null)return 2000;double base=10*u.getCurrentWeight()+6.25*u.getHeightCm()-5*u.getAge()+("MALE".equalsIgnoreCase(u.getGender())?5:-161);double mult=switch(u.getActivityLevel()==null?"":u.getActivityLevel()){case "LIGHTLY_ACTIVE"->1.375;case "MODERATELY_ACTIVE"->1.55;case "VERY_ACTIVE"->1.725;case "EXTRA_ACTIVE"->1.9;default->1.2;};return (int)Math.round(base*mult);}
}
