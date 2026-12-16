// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

import com.graphbuilder.struc.Bag;

public class ControlPath
{
    private Bag curveBag;
    private Bag pointBag;
    
    public ControlPath() {
        this.curveBag = new Bag();
        this.pointBag = new Bag();
    }
    
    public void addCurve(final Curve c) {
        if (c == null) {
            throw new IllegalArgumentException("Curve cannot be null.");
        }
        this.curveBag.add(c);
    }
    
    public void addPoint(final Point p) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        this.pointBag.add(p);
    }
    
    public void insertCurve(final Curve c, final int index) {
        if (c == null) {
            throw new IllegalArgumentException("Curve cannot be null.");
        }
        this.curveBag.insert(c, index);
    }
    
    public void insertPoint(final Point p, final int index) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        this.pointBag.insert(p, index);
    }
    
    public Curve setCurve(final Curve c, final int index) {
        if (c == null) {
            throw new IllegalArgumentException("Curve cannot be null.");
        }
        return (Curve)this.curveBag.set(c, index);
    }
    
    public Point setPoint(final Point p, final int index) {
        if (p == null) {
            throw new IllegalArgumentException("Point cannot be null.");
        }
        return (Point)this.pointBag.set(p, index);
    }
    
    public Curve getCurve(final int index) {
        return (Curve)this.curveBag.get(index);
    }
    
    public Point getPoint(final int index) {
        return (Point)this.pointBag.get(index);
    }
    
    public int numCurves() {
        return this.curveBag.size();
    }
    
    public int numPoints() {
        return this.pointBag.size();
    }
    
    public void removeCurve(final Curve c) {
        this.curveBag.remove(c);
    }
    
    public void removePoint(final Point p) {
        this.pointBag.remove(p);
    }
    
    public void removeCurve(final int index) {
        this.curveBag.remove(index);
    }
    
    public void removePoint(final int index) {
        this.pointBag.remove(index);
    }
    
    public void ensureCurveCapacity(final int capacity) {
        this.curveBag.ensureCapacity(capacity);
    }
    
    public void ensurePointCapacity(final int capacity) {
        this.pointBag.ensureCapacity(capacity);
    }
    
    public void trimCurveArray() {
        this.curveBag.trimArray();
    }
    
    public void trimPointArray() {
        this.pointBag.trimArray();
    }
}
