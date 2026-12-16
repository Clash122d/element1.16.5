// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.ss.usermodel;

import org.apache.poi.util.Removal;

public interface CellStyle
{
    short getIndex();
    
    void setDataFormat(final short p0);
    
    short getDataFormat();
    
    String getDataFormatString();
    
    void setFont(final Font p0);
    
    int getFontIndex();
    
    @Deprecated
    @Removal(version = "6.0.0")
    int getFontIndexAsInt();
    
    void setHidden(final boolean p0);
    
    boolean getHidden();
    
    void setLocked(final boolean p0);
    
    boolean getLocked();
    
    void setQuotePrefixed(final boolean p0);
    
    boolean getQuotePrefixed();
    
    void setAlignment(final HorizontalAlignment p0);
    
    HorizontalAlignment getAlignment();
    
    void setWrapText(final boolean p0);
    
    boolean getWrapText();
    
    void setVerticalAlignment(final VerticalAlignment p0);
    
    VerticalAlignment getVerticalAlignment();
    
    void setRotation(final short p0);
    
    short getRotation();
    
    void setIndention(final short p0);
    
    short getIndention();
    
    void setBorderLeft(final BorderStyle p0);
    
    BorderStyle getBorderLeft();
    
    void setBorderRight(final BorderStyle p0);
    
    BorderStyle getBorderRight();
    
    void setBorderTop(final BorderStyle p0);
    
    BorderStyle getBorderTop();
    
    void setBorderBottom(final BorderStyle p0);
    
    BorderStyle getBorderBottom();
    
    void setLeftBorderColor(final short p0);
    
    short getLeftBorderColor();
    
    void setRightBorderColor(final short p0);
    
    short getRightBorderColor();
    
    void setTopBorderColor(final short p0);
    
    short getTopBorderColor();
    
    void setBottomBorderColor(final short p0);
    
    short getBottomBorderColor();
    
    void setFillPattern(final FillPatternType p0);
    
    FillPatternType getFillPattern();
    
    void setFillBackgroundColor(final short p0);
    
    short getFillBackgroundColor();
    
    Color getFillBackgroundColorColor();
    
    void setFillForegroundColor(final short p0);
    
    short getFillForegroundColor();
    
    Color getFillForegroundColorColor();
    
    void cloneStyleFrom(final CellStyle p0);
    
    void setShrinkToFit(final boolean p0);
    
    boolean getShrinkToFit();
}
