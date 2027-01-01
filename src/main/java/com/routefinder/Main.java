package com.routefinder;

import com.routefinder.graph.Graph;
import com.routefinder.graph.Node;
import com.routefinder.graph.Way;
import com.routefinder.osm.OsmData;
import com.routefinder.osm.OsmParser;
import com.routefinder.osm.OsmReader;
import com.routefinder.routing.Dijkstra;
import com.routefinder.routing.Route;

import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        String text = new OsmReader().read(Path.of("data/vellore.json"));
        OsmData data = new OsmParser().parse(text);

        Graph graph = new Graph();
        for (Node node : data.nodes()) {
            graph.addNode(node);
        }
        for (Way way : data.ways()) {
            graph.addWay(way);
        }

        long start = data.ways().getFirst().nodeIds().getFirst();
        Dijkstra dijkstra = new Dijkstra();
        Route longest = null;
        int reachable = 0;

        for (Way way : data.ways()) {
            long end = way.nodeIds().getLast();
            Optional<Route> route = dijkstra.findRoute(graph, start, end);

            if (route.isPresent()) {
                reachable++;
                if (longest == null || route.get().metres() > longest.metres()) {
                    longest = route.get();
                }
            }
        }

        System.out.println("Reachable: " + reachable + " of " + data.ways().size());
        System.out.println(longest);
    }
}