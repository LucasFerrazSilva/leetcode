package com.ferraz.stack.monotonicstack.finalprices;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class FinalPricesTest {

    private final FinalPrices problem = new FinalPrices();

    @Test
    public void case1() {
        int[] input = new int[]{8,4,6,2,3};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{4,2,4,2,3});
    }

    @Test
    public void case2() {
        int[] input = new int[]{1,2,3,4,5};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{1,2,3,4,5});
    }

    @Test
    public void case3() {
        int[] input = new int[]{10,1,1,6};
        int[] answer = problem.execute(input);
        assertThat(answer).isEqualTo(new int[]{9,0,1,6});
    }

}