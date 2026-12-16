// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.math.interpolation;

import com.sk89q.worldedit.math.Vector3;

public class Node
{
    private Vector3 position;
    private double tension;
    private double bias;
    private double continuity;
    
    public Node() {
        this(Vector3.ZERO);
    }
    
    public Node(final Node other) {
        this.position = other.position;
        this.tension = other.tension;
        this.bias = other.bias;
        this.continuity = other.continuity;
    }
    
    public Node(final Vector3 position) {
        this.position = position;
    }
    
    public Vector3 getPosition() {
        return this.position;
    }
    
    public void setPosition(final Vector3 position) {
        this.position = position;
    }
    
    public double getTension() {
        return this.tension;
    }
    
    public void setTension(final double tension) {
        this.tension = tension;
    }
    
    public double getBias() {
        return this.bias;
    }
    
    public void setBias(final double bias) {
        this.bias = bias;
    }
    
    public double getContinuity() {
        return this.continuity;
    }
    
    public void setContinuity(final double continuity) {
        this.continuity = continuity;
    }
}
