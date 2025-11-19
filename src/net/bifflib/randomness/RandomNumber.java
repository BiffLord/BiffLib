package net.bifflib.randomness;

import java.util.List;
import java.util.Random;

public class RandomNumber {
    private Random random = new Random();

    public int randomInt(int upperBound){
        return random.nextInt(upperBound+1);
    }
    public int randomInt(int lowerBound, int upperBound){
        return random.nextInt(upperBound-lowerBound+1)+lowerBound;
    }
    public <T> T choice(List<T> list){
        return list.get(randomInt(list.size() - 1));
    }
    public float Float(){
        return (float) random.nextDouble();
    }
}
