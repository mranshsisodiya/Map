package com.routefinder.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private final Map<Long,Node> nodes = new HashMap<>();
    private final List<Way> ways = new ArrayList<>();
    private final Map<Long, List<Edge>> adjacency = new HashMap<>();

    //nodes
    public void addNode(Node node){
        Node existing= nodes.putIfAbsent(node.id(),node);
        if(existing!=null) {
            throw new IllegalArgumentException("already exists in map");
        }
    }
    public Node getNode(long id){
        Node node=nodes.get(id);
        if(node==null) {
            throw new IllegalArgumentException("missing id");
        }else{
            return node;
        }
    }
    public int nodeCount(){
        return nodes.size();
    }

    //ways
    public void addWay(Way way){
        List<Long> nodeIds=way.nodeIds();
        for(long id:nodeIds){
            getNode(id);
        }
        for(int i=1;i<nodeIds.size();i++){
            long from=nodeIds.get(i-1);
            long to=nodeIds.get(i);
            if (way.isReversed()) {
                addEdge(to,from);
            } else {
                addEdge(from,to);
                if(!way.isOneWay()){
                    addEdge(to,from);
                }
            }

        }
        ways.add(way);

    }
    public int wayCount(){return ways.size();}
    public long oneWayCount(){
        long count=0;
        for(Way e:ways){
            if(e.isOneWay()) count++;
        }
        return count;
    }

    //edge
    private void addEdge(long from, long to){
        double metres = Haversine.metres(getNode(from), getNode(to));
        adjacency.computeIfAbsent(from, k-> new ArrayList<>()).add(new Edge(from, to,metres));
    }
    public List<Edge> neighbours(long id){
        getNode(id);
        return List.copyOf(adjacency.getOrDefault(id,List.of()));
    }
}
