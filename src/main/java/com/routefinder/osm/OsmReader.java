package com.routefinder.osm;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class OsmReader {
    public String read(Path path){
        try{
            return Files.readString(path);
        }catch (IOException e){
            throw new UncheckedIOException( "path not found"+path, e);
        }
    }
}
