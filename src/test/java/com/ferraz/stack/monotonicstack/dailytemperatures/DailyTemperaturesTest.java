package com.ferraz.stack.monotonicstack.dailytemperatures;

import com.ferraz.Problem;
import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class DailyTemperaturesTest {

    private final Problem<int[], int[]> problem = new DailyTemperatures();

    @Test
    public void case1() {
        int[] input = new int[]{73,74,75,71,69,72,76,73};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{1,1,4,2,1,1,0,0});
    }

    @Test
    public void case2() {
        int[] input = new int[]{30,40,50,60};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{1,1,1,0});
    }

    @Test
    public void case3() {
        int[] input = new int[]{30,60,90};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{1,1,0});
    }

    @Test
    public void case4() {
        int[] input = new int[]{89,62,70,58,47,47,46,76,100,70};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{8,1,5,4,3,2,1,1,0,0});
    }

}