// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentageDecimal;
import org.openxmlformats.schemas.drawingml.x2006.main.STPercentage;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STPercentageImpl extends XmlUnionImpl implements STPercentage, STPercentageDecimal, org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPercentage
{
    private static final long serialVersionUID = 1L;
    
    public STPercentageImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STPercentageImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
