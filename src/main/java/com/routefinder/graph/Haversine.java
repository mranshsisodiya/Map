package com.routefinder.graph;

public class Haversine {
    private static final double EARTH_RADIUS_M = 6_371_000;
    public static double metres(Node a, Node b){
        double lat1 = Math.toRadians(a.latitude());
        double lat2 = Math.toRadians(b.latitude());
        double deltaLat=Math.toRadians(b.latitude()-a.latitude());
        double deltaLon=Math.toRadians(b.longitude()-a.longitude());

        double sinHalfLat=Math.sin(deltaLat/2);
        double sinHalfLon=Math.sin(deltaLon/2);

        double haversineA=(sinHalfLat*sinHalfLat)+Math.cos(lat1)*Math.cos(lat2)*(sinHalfLon*sinHalfLon);

        double c = Math.asin(Math.sqrt(haversineA));
        return 2 * EARTH_RADIUS_M * c;

    }
}
