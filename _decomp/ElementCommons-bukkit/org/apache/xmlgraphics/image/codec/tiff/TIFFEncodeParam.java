// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import org.apache.xmlgraphics.image.codec.util.PropertyUtil;
import java.util.Iterator;
import org.apache.xmlgraphics.image.codec.util.ImageEncodeParam;

public class TIFFEncodeParam implements ImageEncodeParam
{
    private static final long serialVersionUID = 2471949735040024055L;
    private CompressionValue compression;
    private boolean writeTiled;
    private int tileWidth;
    private int tileHeight;
    private Iterator extraImages;
    private TIFFField[] extraFields;
    private boolean convertJPEGRGBToYCbCr;
    private int deflateLevel;
    
    public TIFFEncodeParam() {
        this.compression = CompressionValue.NONE;
        this.convertJPEGRGBToYCbCr = true;
        this.deflateLevel = -1;
    }
    
    public CompressionValue getCompression() {
        return this.compression;
    }
    
    public void setCompression(final CompressionValue compression) {
        switch (compression) {
            case NONE:
            case PACKBITS:
            case DEFLATE: {
                this.compression = compression;
                return;
            }
            default: {
                throw new RuntimeException(PropertyUtil.getString("TIFFEncodeParam0"));
            }
        }
    }
    
    public boolean getWriteTiled() {
        return this.writeTiled;
    }
    
    public void setWriteTiled(final boolean writeTiled) {
        this.writeTiled = writeTiled;
    }
    
    public void setTileSize(final int tileWidth, final int tileHeight) {
        this.tileWidth = tileWidth;
        this.tileHeight = tileHeight;
    }
    
    public int getTileWidth() {
        return this.tileWidth;
    }
    
    public int getTileHeight() {
        return this.tileHeight;
    }
    
    public synchronized void setExtraImages(final Iterator extraImages) {
        this.extraImages = extraImages;
    }
    
    public synchronized Iterator getExtraImages() {
        return this.extraImages;
    }
    
    public void setDeflateLevel(final int deflateLevel) {
        if (deflateLevel != -1) {
            throw new RuntimeException(PropertyUtil.getString("TIFFEncodeParam1"));
        }
        this.deflateLevel = deflateLevel;
    }
    
    public int getDeflateLevel() {
        return this.deflateLevel;
    }
    
    public void setJPEGCompressRGBToYCbCr(final boolean convertJPEGRGBToYCbCr) {
        this.convertJPEGRGBToYCbCr = convertJPEGRGBToYCbCr;
    }
    
    public boolean getJPEGCompressRGBToYCbCr() {
        return this.convertJPEGRGBToYCbCr;
    }
    
    public void setExtraFields(final TIFFField[] extraFields) {
        this.extraFields = extraFields;
    }
    
    public TIFFField[] getExtraFields() {
        if (this.extraFields == null) {
            return new TIFFField[0];
        }
        return this.extraFields;
    }
}
