package com.ferraz.stack.monotonicstack.dailytemperatures;

import com.ferraz.Problem;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures implements Problem<int[], int[]> {

    @Override
    public int[] execute(int[] input) {
        int[] answer = new int[input.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = input.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && input[i] >= input[stack.peek()]) stack.pop();
            answer[i] = stack.isEmpty() ? 0 : stack.peek() - i;
            stack.push(i);
        }

        return answer;
    }

}

