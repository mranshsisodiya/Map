package com.routefinder.routing;

import java.util.List;

public record Route(List<Long> nodeIds, double metres){
    public Route{
        if (nodeIds == null || nodeIds.size() < 2) {
            throw new IllegalArgumentException("Route needs at least one node");
        }
        nodeIds=List.copyOf(nodeIds);
    }
}
