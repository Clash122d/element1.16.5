// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.image;

import java.awt.image.ReplicateScaleFilter;

public class SubsamplingFilter extends ReplicateScaleFilter
{
    private int xSub;
    private int ySub;
    
    public SubsamplingFilter(final int xSub, final int ySub) {
        super(1, 1);
        if (xSub < 1 || ySub < 1) {
            throw new IllegalArgumentException("Subsampling factors must be positive.");
        }
        this.xSub = xSub;
        this.ySub = ySub;
    }
    
    @Override
    public void setDimensions(final int w, final int h) {
        this.destWidth = (w + this.xSub - 1) / this.xSub;
        this.destHeight = (h + this.ySub - 1) / this.ySub;
        super.setDimensions(w, h);
    }
}
