package com.juan;

public class PieceType {
    
    private final int north, east, south, west;
    private final String path;

    public PieceType(int north, int east, int south, int west, String path) {
        this.north = north;
        this.east = east;
        this.south = south;
        this.west = west;
        this.path = path;
    }

    public int getNorth() {
        return north;
    }

    public int getEast() {
        return east;
    }

    public int getSouth() {
        return south;
    }

    public int getWest() {
        return west;
    }

    public String getPath() {
        return path;
    }

}
