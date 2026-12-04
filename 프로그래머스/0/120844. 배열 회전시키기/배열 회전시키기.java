import java.util.ArrayDeque;

class Solution {
    public int[] solution(int[] numbers, String direction) {
        ArrayDeque<Integer> deque = new ArrayDeque<>();
        for (int number : numbers) {
            deque.add(number);
        }
        if (direction.equals("right")) {
            deque.addFirst(deque.pollLast());
        } else {
            deque.addLast(deque.pollFirst());
        }
        return deque.stream().mapToInt(i -> i).toArray();
    }
}