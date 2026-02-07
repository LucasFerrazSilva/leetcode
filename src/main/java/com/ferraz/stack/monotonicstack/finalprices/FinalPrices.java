package com.ferraz.stack.monotonicstack.finalprices;

import com.ferraz.Problem;

import java.util.ArrayDeque;
import java.util.Deque;

public class FinalPrices implements Problem<int[], int[]> {

    @Override
    public int[] execute(int[] prices) {
        int[] answer = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = prices.length - 1; i >= 0; i--) {
            int actualPrice = prices[i];
            while (!stack.isEmpty() && stack.peek() > actualPrice) stack.pop();
            answer[i] = stack.isEmpty() ? actualPrice : actualPrice - stack.peek();
            stack.push(actualPrice);
        }

        return answer;
    }

    public int[] bruteForce(int[] prices) {
        for (int i = 0; i < prices.length - 1; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                if (prices[j] <= prices[i]) {
                    prices[i] -= prices[j];
                    break;
                }
            }
        }

        return prices;
    }

}
