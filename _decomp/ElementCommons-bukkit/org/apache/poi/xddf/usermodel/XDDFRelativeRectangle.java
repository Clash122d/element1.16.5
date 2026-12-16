// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xddf.usermodel;

import org.apache.poi.ooxml.util.POIXMLUnits;
import org.apache.poi.util.Internal;
import org.openxmlformats.schemas.drawingml.x2006.main.CTRelativeRect;

public class XDDFRelativeRectangle
{
    private final CTRelativeRect rect;
    
    public XDDFRelativeRectangle() {
        this(CTRelativeRect.Factory.newInstance());
    }
    
    protected XDDFRelativeRectangle(final CTRelativeRect rectangle) {
        this.rect = rectangle;
    }
    
    @Internal
    protected CTRelativeRect getXmlObject() {
        return this.rect;
    }
    
    public Integer getBottom() {
        if (this.rect.isSetB()) {
            return POIXMLUnits.parsePercent(this.rect.xgetB());
        }
        return null;
    }
    
    public void setBottom(final Integer bottom) {
        if (bottom == null) {
            if (this.rect.isSetB()) {
                this.rect.unsetB();
            }
        }
        else {
            this.rect.setB(bottom);
        }
    }
    
    public Integer getLeft() {
        if (this.rect.isSetL()) {
            return POIXMLUnits.parsePercent(this.rect.xgetL());
        }
        return null;
    }
    
    public void setLeft(final Integer left) {
        if (left == null) {
            if (this.rect.isSetL()) {
                this.rect.unsetL();
            }
        }
        else {
            this.rect.setL(left);
        }
    }
    
    public Integer getRight() {
        if (this.rect.isSetR()) {
            return POIXMLUnits.parsePercent(this.rect.xgetR());
        }
        return null;
    }
    
    public void setRight(final Integer right) {
        if (right == null) {
            if (this.rect.isSetR()) {
                this.rect.unsetR();
            }
        }
        else {
            this.rect.setR(right);
        }
    }
    
    public Integer getTop() {
        if (this.rect.isSetT()) {
            return POIXMLUnits.parsePercent(this.rect.xgetT());
        }
        return null;
    }
    
    public void setTop(final Integer top) {
        if (top == null) {
            if (this.rect.isSetT()) {
                this.rect.unsetT();
            }
        }
        else {
            this.rect.setT(top);
        }
    }
}
