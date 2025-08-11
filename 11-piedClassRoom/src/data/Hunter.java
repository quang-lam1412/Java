package data;

import java.util.Random;

public class Hunter {
    //props
    
   private String name;
    private int yob;
    private double weight;
    private String gear;
    public static final double RECEPTIVE = 50;
    
    //constructor
    public Hunter(String name, int yob, double weight, String gear) {
        this.name = name;
        this.yob = yob;
        this.weight = weight;
        this.gear = gear;
    }
    //getter
    //method
    
    public double study() {
        return new Random().nextDouble()*RECEPTIVE;
    }

    public void showLearningOutcomes() {
        String str = String.format("Horse |%-15s|%4d|%6.2f|%6.2f|%s",
                        name, yob, weight, study(),  gear);
        System.out.println(str);
    }
}
