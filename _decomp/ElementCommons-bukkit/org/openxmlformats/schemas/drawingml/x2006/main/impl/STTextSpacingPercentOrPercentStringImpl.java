// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextSpacingPercent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextSpacingPercentOrPercentString;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTextSpacingPercentOrPercentStringImpl extends XmlUnionImpl implements STTextSpacingPercentOrPercentString, STTextSpacingPercent, STPercentage
{
    private static final long serialVersionUID = 1L;
    
    public STTextSpacingPercentOrPercentStringImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTextSpacingPercentOrPercentStringImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
