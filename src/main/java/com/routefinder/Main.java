package com.routefinder;
import com.routefinder.graph.Graph;
import com.routefinder.graph.Haversine;
import com.routefinder.graph.Node;
import com.routefinder.graph.Way;
import com.routefinder.osm.OsmData;
import com.routefinder.osm.OsmParser;
import com.routefinder.osm.OsmReader;
import com.routefinder.routing.QueueEntry;

import java.nio.file.Path;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Main {
    public static void main(String[] args){
        /*
        // 1. Two-way road: Node 1 <-> Node 2 <-> Node 3
        Graph twoWayGraph = new Graph();
        twoWayGraph.addNode(new Node(1L, 0.0, 0.0)); // Adjust if your Node fields differ
        twoWayGraph.addNode(new Node(2L, 0.0, 1.0));
        twoWayGraph.addNode(new Node(3L, 0.0, 2.0));

        Way twoWayRoad = new Way(100L, List.of(1L, 2L, 3L), Map.of());
        twoWayGraph.addWay(twoWayRoad);

        System.out.println("=== Two-Way Road ===");
        System.out.println("Node 2 neighbours (" + twoWayGraph.neighbours(2L).size() + "): " + twoWayGraph.neighbours(2L));
        // Expected: 2 neighbours -> [Edge[from=2, to=1], Edge[from=2, to=3]]

        // 2. One-way road: Node 1 -> Node 2 -> Node 3
        Graph oneWayGraph = new Graph();
        oneWayGraph.addNode(new Node(1L, 0.0, 0.0));
        oneWayGraph.addNode(new Node(2L, 0.0, 1.0));
        oneWayGraph.addNode(new Node(3L, 0.0, 2.0));

        Way oneWayRoad = new Way(101L, List.of(1L, 2L, 3L), Map.of("oneway", "yes"));
        oneWayGraph.addWay(oneWayRoad);

        System.out.println("\n=== One-Way Road ===");
        System.out.println("Node 2 neighbours (" + oneWayGraph.neighbours(2L).size() + "): " + oneWayGraph.neighbours(2L));
        // Expected: 1 neighbour  -> [Edge[from=2, to=3]]
        System.out.println("Node 3 neighbours (" + oneWayGraph.neighbours(3L).size() + "): " + oneWayGraph.neighbours(3L));
        // Expected: 0 neighbours -> []



        Node a = new Node(1, 0, 0);
        Node b = new Node(2, 0, 1);
        System.out.println(Haversine.metres(a, b));   // about 111195


         */
        PriorityQueue<QueueEntry> queue=new PriorityQueue<>(Comparator.comparingDouble(QueueEntry::distance));
        queue.add(new QueueEntry(1, 500));
        queue.add(new QueueEntry(2, 120));
        queue.add(new QueueEntry(3, 300));
        while (!queue.isEmpty()) {
            System.out.println(queue.poll());
        }

    }
}
