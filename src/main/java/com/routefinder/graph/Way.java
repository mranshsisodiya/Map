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
        /*
        boolean result=false;
        if(tags.get("oneway").equals("yes")) result=true;  //if .get gives null then null.equals() throw nullpointerexception
        return result;
         */
        return "yes".equals(tags.get("oneway")); //change it to yes.equals(null) no exception
    }
}