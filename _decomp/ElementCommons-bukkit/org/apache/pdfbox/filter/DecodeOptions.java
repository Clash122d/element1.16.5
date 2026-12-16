// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.pdfbox.filter;

import java.awt.Rectangle;

public class DecodeOptions
{
    public static final DecodeOptions DEFAULT;
    private Rectangle sourceRegion;
    private int subsamplingX;
    private int subsamplingY;
    private int subsamplingOffsetX;
    private int subsamplingOffsetY;
    private boolean filterSubsampled;
    
    public DecodeOptions() {
        this.sourceRegion = null;
        this.subsamplingX = 1;
        this.subsamplingY = 1;
        this.subsamplingOffsetX = 0;
        this.subsamplingOffsetY = 0;
        this.filterSubsampled = false;
    }
    
    public DecodeOptions(final Rectangle sourceRegion) {
        this.sourceRegion = null;
        this.subsamplingX = 1;
        this.subsamplingY = 1;
        this.subsamplingOffsetX = 0;
        this.subsamplingOffsetY = 0;
        this.filterSubsampled = false;
        this.sourceRegion = sourceRegion;
    }
    
    public DecodeOptions(final int x, final int y, final int width, final int height) {
        this(new Rectangle(x, y, width, height));
    }
    
    public DecodeOptions(final int subsampling) {
        this.sourceRegion = null;
        this.subsamplingX = 1;
        this.subsamplingY = 1;
        this.subsamplingOffsetX = 0;
        this.subsamplingOffsetY = 0;
        this.filterSubsampled = false;
        this.subsamplingX = subsampling;
        this.subsamplingY = subsampling;
    }
    
    public Rectangle getSourceRegion() {
        return this.sourceRegion;
    }
    
    public void setSourceRegion(final Rectangle sourceRegion) {
        this.sourceRegion = sourceRegion;
    }
    
    public int getSubsamplingX() {
        return this.subsamplingX;
    }
    
    public void setSubsamplingX(final int ssX) {
        this.subsamplingX = ssX;
    }
    
    public int getSubsamplingY() {
        return this.subsamplingY;
    }
    
    public void setSubsamplingY(final int ssY) {
        this.subsamplingY = ssY;
    }
    
    public int getSubsamplingOffsetX() {
        return this.subsamplingOffsetX;
    }
    
    public void setSubsamplingOffsetX(final int ssOffsetX) {
        this.subsamplingOffsetX = ssOffsetX;
    }
    
    public int getSubsamplingOffsetY() {
        return this.subsamplingOffsetY;
    }
    
    public void setSubsamplingOffsetY(final int ssOffsetY) {
        this.subsamplingOffsetY = ssOffsetY;
    }
    
    public boolean isFilterSubsampled() {
        return this.filterSubsampled;
    }
    
    void setFilterSubsampled(final boolean filterSubsampled) {
        this.filterSubsampled = filterSubsampled;
    }
    
    static {
        DEFAULT = new FinalDecodeOptions(true);
    }
    
    private static class FinalDecodeOptions extends DecodeOptions
    {
        FinalDecodeOptions(final boolean filterSubsampled) {
            super.setFilterSubsampled(filterSubsampled);
        }
        
        @Override
        public void setSourceRegion(final Rectangle sourceRegion) {
            throw new UnsupportedOperationException("This instance may not be modified.");
        }
        
        @Override
        public void setSubsamplingX(final int ssX) {
            throw new UnsupportedOperationException("This instance may not be modified.");
        }
        
        @Override
        public void setSubsamplingY(final int ssY) {
            throw new UnsupportedOperationException("This instance may not be modified.");
        }
        
        @Override
        public void setSubsamplingOffsetX(final int ssOffsetX) {
            throw new UnsupportedOperationException("This instance may not be modified.");
        }
        
        @Override
        public void setSubsamplingOffsetY(final int ssOffsetY) {
            throw new UnsupportedOperationException("This instance may not be modified.");
        }
        
        @Override
        void setFilterSubsampled(final boolean filterSubsampled) {
        }
    }
}
