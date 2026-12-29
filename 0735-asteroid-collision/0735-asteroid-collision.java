class Solution {
    public int[] asteroidCollision(int[] asteroids) {

        Stack<Integer> st = new Stack<>();

        // 1. Process all asteroids
        for (int asteroid : asteroids) {

            boolean alive = true;

            while (!st.isEmpty() && st.peek() > 0 && asteroid < 0) {

                if (Math.abs(asteroid) > st.peek()) {
                    st.pop();
                }
                else if (Math.abs(asteroid) < st.peek()) {
                    alive = false;
                    break;
                }
                else {
                    st.pop();
                    alive = false;
                    break;
                }
            }

            if (alive) {
                st.push(asteroid);
            }
        }

        // 2. This part executes AFTER the for loop finishes
        int[] result = new int[st.size()];

        for (int i = st.size() - 1; i >= 0; i--) {
            result[i] = st.pop();
        }

        return result;
    }
}