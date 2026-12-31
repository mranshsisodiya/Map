package com.routefinder.graph;

import java.util.List;
import java.util.Map;

public record Way(long id, List<Long> nodeIds, Map<String, String> tags) {
    public Way {
        if (nodeIds == null || nodeIds.size() < 2) {
            throw new IllegalArgumentException("Node Ids must contain atleast 2 elements");
        }
        nodeIds=List.copyOf(nodeIds);
        tags=Map.copyOf(tags);
    }
    public boolean isOneWay(){
        String value=tags.get("oneway");
        if("no".equals(value)) return false;
        return "yes".equals(value)|| isReversed()|| "roundabout".equals(tags.get("junction"));
    }
    public boolean isReversed() {
        return "-1".equals(tags.get("oneway"));
    }
}