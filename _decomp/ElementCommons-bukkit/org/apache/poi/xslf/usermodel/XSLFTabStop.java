// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.xslf.usermodel;

import org.openxmlformats.schemas.drawingml.x2006.main.STTextTabAlignType;
import org.apache.poi.util.Units;
import org.apache.poi.ooxml.util.POIXMLUnits;
import org.openxmlformats.schemas.drawingml.x2006.main.CTTextTabStop;
import org.apache.poi.sl.usermodel.TabStop;

public class XSLFTabStop implements TabStop
{
    final CTTextTabStop tabStop;
    
    XSLFTabStop(final CTTextTabStop tabStop) {
        this.tabStop = tabStop;
    }
    
    public int getPosition() {
        return (int)POIXMLUnits.parseLength(this.tabStop.xgetPos());
    }
    
    public void setPosition(final int position) {
        this.tabStop.setPos(position);
    }
    
    @Override
    public double getPositionInPoints() {
        return Units.toPoints(this.getPosition());
    }
    
    @Override
    public void setPositionInPoints(final double points) {
        this.setPosition(Units.toEMU(points));
    }
    
    @Override
    public TabStopType getType() {
        return TabStopType.fromOoxmlId(this.tabStop.getAlgn().intValue());
    }
    
    @Override
    public void setType(final TabStopType tabStopType) {
        this.tabStop.setAlgn(STTextTabAlignType.Enum.forInt(tabStopType.ooxmlId));
    }
}
