package com.routefinder.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Graph {
    private final Map<Long,Node> nodes = new HashMap<>();
    private final List<Way> ways = new ArrayList<>();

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
    public void addWay(Way way){
        for(long id:way.nodeIds()){
            getNode(id);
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
}
