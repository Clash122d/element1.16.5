// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.drawingml.x2006.main.STFixedPercentageDecimal;
import org.openxmlformats.schemas.drawingml.x2006.main.STFixedPercentage;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STFixedPercentageImpl extends XmlUnionImpl implements STFixedPercentage, STFixedPercentageDecimal, org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STFixedPercentage
{
    private static final long serialVersionUID = 1L;
    
    public STFixedPercentageImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STFixedPercentageImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
