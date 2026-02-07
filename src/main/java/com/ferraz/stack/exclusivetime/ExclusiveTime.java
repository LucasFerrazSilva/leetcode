package com.ferraz.stack.exclusivetime;

import com.ferraz.Problem;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;

public class ExclusiveTime implements Problem<int[], ExclusiveTimeInput> {

    @Override
    public int[] execute(ExclusiveTimeInput input) {
        return exclusiveTime(input.n(), input.logs());
    }

    public int[] exclusiveTime(int n, List<String> logs) {
        int[] answer = new int[n];
        Deque<Integer> stack = new ArrayDeque<>();
        int previousTime = 0;

        for(String log: logs) {
            String[] parts = log.split(":");
            int index = Integer.parseInt(parts[0]);
            boolean isStart = parts[1].equals("start");
            int time = Integer.parseInt(parts[2]);

            if (isStart) {
                if (!stack.isEmpty()) {
                    answer[stack.peek()] += time - previousTime;
                }
                stack.push(index);
                previousTime = time;
            } else {
                answer[stack.pop()] += time - previousTime + 1;
                previousTime = time + 1;
            }
        }

        return answer;
    }
}
