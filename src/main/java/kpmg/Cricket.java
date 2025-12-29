package kpmg;

import java.util.Arrays;

public class Cricket implements Sport{

    int[] playerIDs;

    Cricket() {
        playerIDs = new int[11];
        for(int i=0;i<11;i++) {
            playerIDs[i]=1;
        }
        System.out.println("A new cricket team has been formed");
    }

    @Override
    public void calculateAvgAge(int[] age) {
        float avgAge = (float) Arrays.stream(age).asDoubleStream().average().getAsDouble();
        System.out.printf("The average age of team is %.2f ", avgAge);
        System.out.println();
    }

    @Override
    public void retirePlayer(int id) {
        if(playerIDs[id-1] == -1) {
            System.out.println("Player with id: "+id+" has already retired");
        } else {
            playerIDs[id-1]=-1;
            System.out.println("Player with id: " + id + " has retired");
        }
    }
}
