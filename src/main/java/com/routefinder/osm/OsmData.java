package com.routefinder.osm;

import com.routefinder.graph.Node;
import com.routefinder.graph.Way;
import java.util.List;

public record OsmData(List<Node> nodes, List<Way> ways){

}
