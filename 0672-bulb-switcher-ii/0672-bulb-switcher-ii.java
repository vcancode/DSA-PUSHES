class Solution {
    Set<List<Integer>> st = new HashSet<>();

    void solve(int idx, int cnt, int presses, int n, int[] buttons) {
        if (idx == 4) {
            if (cnt > presses) {
                return;
            }

            if ((presses - cnt) % 2 != 0) {
                return;
            }

            List<Integer> temp = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                temp.add(1);
            }

            for (int i = 1; i <= n; i++) {
                if (buttons[0] == 1) {
                    temp.set(i - 1, 1 - temp.get(i - 1));
                }

                if (buttons[1] == 1 && i % 2 == 0) {
                    temp.set(i - 1, 1 - temp.get(i - 1));
                }

                if (buttons[2] == 1 && i % 2 == 1) {
                    temp.set(i - 1, 1 - temp.get(i - 1));
                }

                if (buttons[3] == 1 && i % 3 == 1) {
                    temp.set(i - 1, 1 - temp.get(i - 1));
                }
            }

            st.add(temp);
            return;
        }

        buttons[idx] = 0;
        solve(idx + 1, cnt, presses, n, buttons);

        buttons[idx] = 1;
        solve(idx + 1, cnt + 1, presses, n, buttons);

        buttons[idx] = 0;
    }

    public int flipLights(int n, int presses) {
        st.clear();

        int[] buttons = new int[4];

        solve(0, 0, presses, n, buttons);

        return st.size();
    }
}