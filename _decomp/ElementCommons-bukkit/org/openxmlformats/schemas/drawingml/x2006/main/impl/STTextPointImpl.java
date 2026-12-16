// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUniversalMeasure;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextPointUnqualified;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextPoint;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTextPointImpl extends XmlUnionImpl implements STTextPoint, STTextPointUnqualified, STUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STTextPointImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTextPointImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
