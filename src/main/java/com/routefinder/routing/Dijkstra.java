package com.routefinder.routing;

import com.routefinder.graph.Edge;
import com.routefinder.graph.Graph;
import java.util.*;

public class Dijkstra {
    public Optional<Route> findRoute(Graph graph, long start, long end){
        graph.getNode(start);
        graph.getNode(end);

        Map<Long,Double> best= new HashMap<>();
        Map<Long,Long> previous= new HashMap<>();
        PriorityQueue<QueueEntry> queue=new PriorityQueue<>(Comparator.comparingDouble(QueueEntry::distance));

        best.put(start,0.0);
        queue.add(new QueueEntry(start,0));

        while (!queue.isEmpty()){
            QueueEntry current=queue.poll();
            if(current.distance()>best.get(current.nodeId())) continue;

            if(current.nodeId()==end){
                return Optional.of(new Route(buildPath(previous, start, end),  current.distance()));
            }

            for(Edge edge : graph.neighbours(current.nodeId())){
                long next=edge.to();
                double newDistance= current.distance()+ edge.metres();

                if(newDistance<best.getOrDefault(next,Double.MAX_VALUE)){
                    best.put(next,newDistance);
                    previous.put(next, current.nodeId());
                    queue.add(new QueueEntry(next,newDistance));
                }

            }
        }
        return Optional.empty();

    }
    private List<Long> buildPath(Map<Long, Long> previous, long start, long end) {
        List<Long> path = new ArrayList<>();
        long node = end;
        path.add(node);
        while (node != start) {
            node = previous.get(node);
            path.add(node);
        }
        Collections.reverse(path);
        return path;
    }
}
