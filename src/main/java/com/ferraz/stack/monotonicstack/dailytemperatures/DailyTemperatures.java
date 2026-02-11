package com.ferraz.stack.monotonicstack.dailytemperatures;

import com.ferraz.Problem;

import java.util.ArrayDeque;
import java.util.Deque;

public class DailyTemperatures implements Problem<int[], int[]> {

    @Override
    public int[] execute(int[] input) {
        int[] answer = new int[input.length];
        Deque<Pair> stack = new ArrayDeque<>();

        for (int i = 0; i < input.length; i++) {
            Pair pair = new Pair(i, input[i]);

            while (!stack.isEmpty() && pair.temperature() > stack.peek().temperature()) {
                Pair stackPair = stack.pop();
                answer[stackPair.index()] = i - stackPair.index();
            }

            stack.push(pair);
        }

        return answer;
    }

    public int[] bruteForce(int[] input) {
        int[] answer = new int[input.length];

        for (int i = 0; i < input.length - 1; i++) {
            int numberOfDays = 0;
            boolean found = false;
            for (int j = i + 1; j < input.length; j++) {
                numberOfDays++;
                if (input[j] > input[i]) {
                    found = true;
                    break;
                }
            }
            answer[i] = found ? numberOfDays : 0;
        }

        return answer;
    }

}

record Pair (int index, int temperature){}
