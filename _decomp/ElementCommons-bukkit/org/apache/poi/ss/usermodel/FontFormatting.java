// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.usermodel;

public interface FontFormatting
{
    short getEscapementType();
    
    void setEscapementType(final short p0);
    
    short getFontColorIndex();
    
    void setFontColorIndex(final short p0);
    
    Color getFontColor();
    
    void setFontColor(final Color p0);
    
    int getFontHeight();
    
    void setFontHeight(final int p0);
    
    short getUnderlineType();
    
    void setUnderlineType(final short p0);
    
    boolean isBold();
    
    boolean isItalic();
    
    boolean isStruckout();
    
    void setFontStyle(final boolean p0, final boolean p1);
    
    void resetFontStyle();
}
