// 
// Decompiled by Procyon v0.6.0
// 

package com.graphbuilder.curve;

public class Polyline extends Curve
{
    public Polyline(final ControlPath cp, final GroupIterator gi) {
        super(cp, gi);
    }
    
    @Override
    public void appendTo(final MultiPath mp) {
        if (!this.gi.isInRange(0, this.cp.numPoints())) {
            throw new IllegalArgumentException("Group iterator not in range");
        }
        this.gi.set(0, 0);
        if (this.connect) {
            mp.lineTo(this.cp.getPoint(this.gi.next()).getLocation());
        }
        else {
            mp.moveTo(this.cp.getPoint(this.gi.next()).getLocation());
        }
        while (this.gi.hasNext()) {
            mp.lineTo(this.cp.getPoint(this.gi.next()).getLocation());
        }
    }
}
