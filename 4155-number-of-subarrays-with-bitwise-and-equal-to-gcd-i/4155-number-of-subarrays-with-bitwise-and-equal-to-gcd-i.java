import java.util.*;

class Solution {

    static class Node {
        int l, r, val;

        Node(int l, int r, int val) {
            this.l = l;
            this.r = r;
            this.val = val;
        }
    }

    static int GCD(int a, int b) {
        if (b == 0) return a;
        return GCD(b, a % b);
    }

    static int ck(int l1, int r1, int l2, int r2) {
        int a = Math.max(l1, l2);
        int b = Math.min(r1, r2);

        if (a <= b) {
            return (b - a) + 1;
        }

        return 0;
    }

    public long countSubarrays(int[] a) {

        ArrayList<Node> And = new ArrayList<>();
        ArrayList<Node> gcd = new ArrayList<>();

        ArrayList<Node> andnew = new ArrayList<>();
        ArrayList<Node> andnew2 = new ArrayList<>();
        ArrayList<Node> gcdnew = new ArrayList<>();
        ArrayList<Node> gcdnew2 = new ArrayList<>();

        HashMap<Integer, int[]> first = new HashMap<>();
        HashMap<Integer, int[]> second = new HashMap<>();

        int n = a.length;
        long cost = 0;

        for (int i = 0; i < n; i++) {

            andnew.clear();
            andnew2.clear();
            gcdnew.clear();
            gcdnew2.clear();

            // AND calculations
            andnew.add(new Node(i, i, a[i]));

            for (Node u : And) {

                int l = u.l;
                int r = u.r;
                int value = u.val;

                int finalValue = value & a[i];

                andnew.add(new Node(l, r, finalValue));
            }

            int left = i;
            int right = i;
            int vl = a[i];

            for (int j = 1; j < andnew.size(); j++) {

                int cl = andnew.get(j).l;
                int cr = andnew.get(j).r;

                if (andnew.get(j).val == vl) {

                    left = cl;

                } else {

                    andnew2.add(new Node(left, right, vl));

                    left = cl;
                    right = cr;
                    vl = andnew.get(j).val;
                }
            }

            andnew2.add(new Node(left, right, vl));

            And = new ArrayList<>(andnew2);

            // GCD calculations
            gcdnew.add(new Node(i, i, a[i]));

            for (Node u : gcd) {

                int l = u.l;
                int r = u.r;
                int value = u.val;

                int finalValue = GCD(value, a[i]);

                gcdnew.add(new Node(l, r, finalValue));
            }

            left = i;
            right = i;
            vl = a[i];

            for (int j = 1; j < gcdnew.size(); j++) {

                int cl = gcdnew.get(j).l;
                int cr = gcdnew.get(j).r;

                if (gcdnew.get(j).val == vl) {

                    left = cl;

                } else {

                    gcdnew2.add(new Node(left, right, vl));

                    left = cl;
                    right = cr;
                    vl = gcdnew.get(j).val;
                }
            }

            gcdnew2.add(new Node(left, right, vl));

            gcd = new ArrayList<>(gcdnew2);

            // Store AND ranges in first map
            first.clear();
            second.clear();

            for (Node u : And) {

                int l = u.l;
                int r = u.r;
                int val = u.val;

                first.put(val, new int[]{l, r});
            }

            // Store GCD ranges in second map
            for (Node u : gcd) {

                int l = u.l;
                int r = u.r;
                int val = u.val;

                second.put(val, new int[]{l, r});
            }

            // Find common values and count overlapping ranges
            for (Map.Entry<Integer, int[]> entry : first.entrySet()) {

                int z = entry.getKey();
                int[] x = entry.getValue();

                if (second.containsKey(z)) {

                    int[] y = second.get(z);

                    int l1 = x[0];
                    int r1 = x[1];

                    int l2 = y[0];
                    int r2 = y[1];

                    cost += ck(l1, r1, l2, r2);
                }
            }
        }

        return cost;
    }
}