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
        
        Node ok=new Node(1L, 12.9165, 79.1325);
        System.out.println(ok.latitude());

        Way oneWay = new Way(1L, List.of(1L, 2L), Map.of("oneway", "yes"));
        Way twoWay = new Way(2L, List.of(1L, 2L), Map.of("oneway", "no"));
        Way noTag  = new Way(3L, List.of(1L, 2L), Map.of());

        System.out.println(oneWay.isOneWay());
        System.out.println(twoWay.isOneWay());
        System.out.println(noTag.isOneWay());

        Graph graph = new Graph();
        graph.addNode(new Node(1L, 12.9165, 79.1325));
        graph.addNode(new Node(2L, 12.9200, 79.1350));
        Way road = new Way(10L, List.of(1L, 2L), Map.of("oneway", "yes"));

        for (long nodeId : road.nodeIds()) {
            System.out.println(graph.getNode(nodeId));
        }
        System.out.println(graph.nodeCount());             // 2
        System.out.println(graph.getNode(2L).latitude());  // 12.92
        //graph.addNode(new Node(1L, 12.0, 79.0));           // should throw

        OsmReader reader=new OsmReader();
        String text=reader.read(Path.of("data/vellore.json"));
        System.out.println(text.length());


        OsmData data = new OsmParser().parse(text);
        System.out.println("Nodes: " + data.nodes().size());
        System.out.println("Ways: " + data.ways().size());




    }
}
