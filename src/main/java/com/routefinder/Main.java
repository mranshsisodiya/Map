package com.routefinder;
import com.routefinder.graph.Graph;
import com.routefinder.graph.Node;
import com.routefinder.graph.Way;
import com.routefinder.osm.OsmData;
import com.routefinder.osm.OsmParser;
import com.routefinder.osm.OsmReader;

import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args){

        String text = new OsmReader().read(Path.of("data/vellore.json"));
        OsmData data = new OsmParser().parse(text);

        Graph graph = new Graph();
        for (Node node : data.nodes()) {
            graph.addNode(node);
        }
        for (Way way : data.ways()) {
            graph.addWay(way);
        }

        System.out.println("Nodes: " + graph.nodeCount());
        System.out.println("Ways: " + graph.wayCount());
        System.out.println("One-way: " + graph.oneWayCount());


    }
}
