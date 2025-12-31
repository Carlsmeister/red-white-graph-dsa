import edu.princeton.cs.algs4.Graph;

public class RedWhite {
    public static int count(Graph G, int[] redNodes) {
        int rwCount = 0;

        // Count how many of the edges in G connect a white node (one that
        // isn't in rednodes) with a red node (one that is in rednodes).

        for (int v = 0; v < G.V(); v++) {
            for (int w : G.adj(v)) {
                if (v > w) continue;
                boolean vIsRed = false;
                boolean wIsRed = false;

                for (int redNode : redNodes) {
                    if (v == redNode) {
                        vIsRed = true;
                    }
                    if (w == redNode) {
                        wIsRed = true;
                    }
                }

                if (vIsRed != wIsRed) {
                    rwCount++;
                }
            }
        }

        return rwCount;
    }
}