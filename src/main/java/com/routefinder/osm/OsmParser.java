package com.routefinder.osm;
import com.routefinder.graph.Node;
import com.routefinder.graph.Way;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;
import java.util.*;
public class OsmParser {
    private final JsonMapper mapper=new JsonMapper();
    public OsmData parse(String json){
        List<Node> nodes= new ArrayList<>();
        List<Way> ways=new ArrayList<>();

        for(JsonNode e : mapper.readTree(json).path("elements")){
            String type=e.path("type").asString();

            if(type.equals("node")){
                nodes.add(new Node(e.path("id").asLong(),e.path("lat").asDouble(),e.path("lon").asDouble()));
            }else if(type.equals("way")){
                List<Long> nodeIds=new ArrayList<>();
                for(JsonNode n:e.path("nodes")){
                    nodeIds.add(n.asLong());
                }

                Map<String,String> tags=new HashMap<>();
                for(var entry:e.path("tags").properties()){
                    tags.put(entry.getKey(),entry.getValue().asString());
                }

                ways.add(new Way(e.path("id").asLong(),nodeIds,tags) );
            }
        }
        return new OsmData(nodes,ways);
    }
}
