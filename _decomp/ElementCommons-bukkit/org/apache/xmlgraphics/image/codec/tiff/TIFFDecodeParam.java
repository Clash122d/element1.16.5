// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.tiff;

import org.apache.xmlgraphics.image.codec.util.ImageDecodeParam;

public class TIFFDecodeParam implements ImageDecodeParam
{
    private static final long serialVersionUID = -2371665950056848358L;
    private boolean decodePaletteAsShorts;
    private Long ifdOffset;
    private boolean convertJPEGYCbCrToRGB;
    
    public TIFFDecodeParam() {
        this.convertJPEGYCbCrToRGB = true;
    }
    
    public void setDecodePaletteAsShorts(final boolean decodePaletteAsShorts) {
        this.decodePaletteAsShorts = decodePaletteAsShorts;
    }
    
    public boolean getDecodePaletteAsShorts() {
        return this.decodePaletteAsShorts;
    }
    
    public byte decode16BitsTo8Bits(final int s) {
        return (byte)(s >> 8 & 0xFFFF);
    }
    
    public byte decodeSigned16BitsTo8Bits(final short s) {
        return (byte)(s - 32768 >> 8);
    }
    
    public void setIFDOffset(final long offset) {
        this.ifdOffset = offset;
    }
    
    public Long getIFDOffset() {
        return this.ifdOffset;
    }
    
    public void setJPEGDecompressYCbCrToRGB(final boolean convertJPEGYCbCrToRGB) {
        this.convertJPEGYCbCrToRGB = convertJPEGYCbCrToRGB;
    }
    
    public boolean getJPEGDecompressYCbCrToRGB() {
        return this.convertJPEGYCbCrToRGB;
    }
}
