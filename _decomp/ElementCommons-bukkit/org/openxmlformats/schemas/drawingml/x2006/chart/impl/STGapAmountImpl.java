// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.chart.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGapAmountUShort;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGapAmountPercent;
import org.openxmlformats.schemas.drawingml.x2006.chart.STGapAmount;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STGapAmountImpl extends XmlUnionImpl implements STGapAmount, STGapAmountPercent, STGapAmountUShort
{
    private static final long serialVersionUID = 1L;
    
    public STGapAmountImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STGapAmountImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
