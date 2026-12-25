public class Dec25P672 {
    public int flipLights(int n, int presses) {
        Set<Integer> states = new HashSet<>();
        int limit = Math.min(n, 6);

        for (int mask = 0; mask < 16; mask++) {
            int ones = Integer.bitCount(mask);
            if (presses < ones || (presses - ones) % 2 != 0) {
                continue;
            }

            int state = 0;
            for (int i = 0; i < limit; i++) {
                int flips = ((mask & 1) != 0 ? 1 : 0)
                        + ((mask & 2) != 0 && (i % 2 == 1) ? 1 : 0)
                        + ((mask & 4) != 0 && (i % 2 == 0) ? 1 : 0)
                        + ((mask & 8) != 0 && (i % 3 == 0) ? 1 : 0);

                if (flips % 2 != 0) {
                    state |= (1 << i);
                }
            }
            states.add(state);
        }
        return states.size();
    }
}
