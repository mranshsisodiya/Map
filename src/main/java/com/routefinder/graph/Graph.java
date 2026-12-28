package com.routefinder.graph;

import java.util.HashMap;
import java.util.Map;

public class Graph {
    private final Map<Long,Node> nodes = new HashMap<>();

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
}
