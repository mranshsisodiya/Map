package com.routefinder.graph;
/*
public class Node {
    private final long id;
    private final double latitude;
    private final double longitude;

    public Node(long id, double latitude, double longitude){
        if (!(latitude >= -90 && latitude <= 90))
            throw new IllegalArgumentException("Latitude must be in [-90, 90]");
        if (!(longitude >= -180 && longitude <= 180))
            throw new IllegalArgumentException("Longitude must be in [-180, 180]");
        this.id=id;
        this.latitude=latitude;
        this.longitude=longitude;
    }
    public double latitude(){
        return latitude;
    }
    public double longitude(){
        return longitude;
    }
    public long id(){
        return id;
    }

}
*/
public record Node(long id, double latitude, double longitude){
    public Node{
        if (!(latitude >= -90 && latitude <= 90))
            throw new IllegalArgumentException("Latitude must be in [-90, 90]");
        if (!(longitude >= -180 && longitude <= 180))
            throw new IllegalArgumentException("Longitude must be in [-180, 180]");
    }
}
