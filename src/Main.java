
import java.io.*;
import java.util.*;

public class Main {

    static final long INF = Long.MAX_VALUE / 4;

    static class FastScanner {
        BufferedReader br = new BufferedReader(
            new InputStreamReader(System.in)
        );
        StringTokenizer st;

        int nextInt() throws IOException {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            return Integer.parseInt(st.nextToken());
        }
    }

    static class Change {
        int time, travel;

        Change(int time, int travel) {
            this.time = time;
            this.travel = travel;
        }
    }

    static class Road {
        int u, v, initial;
        ArrayList<Change> changes = new ArrayList<>();

        Road(int u, int v, int initial) {
            this.u = u;
            this.v = v;
            this.initial = initial;
        }
    }

    static class State implements Comparable<State> {
        int node;
        long time;

        State(int node, long time) {
            this.node = node;
            this.time = time;
        }

        public int compareTo(State other) {
            return Long.compare(time, other.time);
        }
    }

    static ArrayList<Road>[] graph;

    static long earliestArrival(Road road, long arrivalTime) {
        long best = INF;
        long start = 0;
        int travel = road.initial;

        for (int i = 0; i <= road.changes.size(); i++) {
            long end = (i < road.changes.size())
                    ? road.changes.get(i).time : INF;

            if (travel != -1) {
                long departure = Math.max(arrivalTime, start);

                if (departure < end) {
                    best = Math.min(best, departure + travel);
                }
            }

            if (i < road.changes.size()) {
                Change c = road.changes.get(i);
                start = c.time;
                travel = c.travel;
            }
        }

        return best;
    }

    static long latestDeparture(Road road, long deadline) {
        long best = -1;
        long start = 0;
        int travel = road.initial;

        for (int i = 0; i <= road.changes.size(); i++) {
            long end = (i < road.changes.size())
                    ? road.changes.get(i).time : INF;

            if (travel != -1) {
                long latest = deadline - travel;

                if (end != INF) {
                    latest = Math.min(latest, end - 1);
                }

                if (latest >= start) {
                    best = Math.max(best, latest);
                }
            }

            if (i < road.changes.size()) {
                Change c = road.changes.get(i);
                start = c.time;
                travel = c.travel;
            }
        }

        return best;
    }

    static long dijkstra(int n, int source, int destination) {
        long[] dist = new long[n + 1];
        Arrays.fill(dist, INF);

        PriorityQueue<State> pq = new PriorityQueue<>();

        dist[source] = 0;
        pq.add(new State(source, 0));

        while (!pq.isEmpty()) {
            State current = pq.poll();

            int u = current.node;
            long time = current.time;

            if (time != dist[u]) continue;

            if (u == destination) return time;

            for (Road road : graph[u]) {
                int v = (road.u == u) ? road.v : road.u;

                long newTime = earliestArrival(road, time);

                if (newTime < dist[v]) {
                    dist[v] = newTime;
                    pq.add(new State(v, newTime));
                }
            }
        }

        return INF;
    }

    static long[][] buildLatestTable(
            int n, int destination, long minTime) {

        long[][] latest = new long[n][n + 1];

        for (int i = 0; i < n; i++) {
            Arrays.fill(latest[i], -1);
        }

        latest[0][destination] = minTime;

        for (int k = 1; k < n; k++) {
            System.arraycopy(
                latest[k - 1], 0,
                latest[k], 0, n + 1
            );

            for (int u = 1; u <= n; u++) {
                for (Road road : graph[u]) {
                    int v = (road.u == u) ? road.v : road.u;

                    if (latest[k - 1][v] < 0) continue;

                    long candidate = latestDeparture(
                        road, latest[k - 1][v]
                    );

                    latest[k][u] = Math.max(
                        latest[k][u], candidate
                    );
                }
            }
        }

        return latest;
    }

    static ArrayList<Integer> buildRoute(
            int n, int source, int destination,
            int minEdges, long[][] latest) {

        ArrayList<Integer> route = new ArrayList<>();
        boolean[] visited = new boolean[n + 1];

        int current = source;
        long currentTime = 0;

        route.add(source);
        visited[source] = true;

        while (current != destination) {
            int remaining = minEdges - (route.size() - 1);

            int selected = -1;
            long selectedTime = INF;

            for (int next = 1; next <= n; next++) {
                if (visited[next]) continue;

                long bestArrival = INF;

                for (Road road : graph[current]) {
                    int other = (road.u == current)
                            ? road.v : road.u;

                    if (other != next) continue;

                    long arrival = earliestArrival(
                        road, currentTime
                    );

                    if (arrival <= latest[remaining - 1][next]) {
                        bestArrival = Math.min(
                            bestArrival, arrival
                        );
                    }
                }

                if (bestArrival != INF) {
                    selected = next;
                    selectedTime = bestArrival;
                    break;
                }
            }

            if (selected == -1) {
                return new ArrayList<>();
            }

            current = selected;
            currentTime = selectedTime;

            visited[current] = true;
            route.add(current);
        }

        return route;
    }

    @SuppressWarnings("unchecked")
    public static void main(String[] args) throws Exception {
        FastScanner fs = new FastScanner();

        int n = fs.nextInt();
        int m = fs.nextInt();

        graph = new ArrayList[n + 1];

        for (int i = 1; i <= n; i++) {
            graph[i] = new ArrayList<>();
        }

        for (int i = 0; i < m; i++) {
            int u = fs.nextInt();
            int v = fs.nextInt();
            int initial = fs.nextInt();
            int k = fs.nextInt();

            Road road = new Road(u, v, initial);

            for (int j = 0; j < k; j++) {
                int time = fs.nextInt();
                int travel = fs.nextInt();

                road.changes.add(new Change(time, travel));
            }

            graph[u].add(road);
            graph[v].add(road);
        }

        int source = fs.nextInt();
        int destination = fs.nextInt();

        if (source == destination) {
            System.out.println(0);
            System.out.println(source);
            System.out.println(1);
            return;
        }

        long minTime = dijkstra(n, source, destination);

        if (minTime == INF) {
            System.out.println("NO ROUTE");
            return;
        }

        long[][] latest = buildLatestTable(
            n, destination, minTime
        );

        int minEdges = -1;

        for (int k = 1; k < n; k++) {
            if (latest[k][source] >= 0) {
                minEdges = k;
                break;
            }
        }

        if (minEdges == -1) {
            System.out.println("NO ROUTE");
            return;
        }

        ArrayList<Integer> route = buildRoute(
            n, source, destination, minEdges, latest
        );

        if (route.isEmpty()) {
            System.out.println("NO ROUTE");
            return;
        }

        StringBuilder output = new StringBuilder();

        output.append(minTime).append('\n');

        for (int i = 0; i < route.size(); i++) {
            if (i > 0) output.append(' ');
            output.append(route.get(i));
        }

        output.append('\n');
        output.append(route.size()).append('\n');

        System.out.print(output);
    }
}
