// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.drawingml.x2006.main.STGeomGuideName;
import org.openxmlformats.schemas.drawingml.x2006.main.STCoordinate;
import org.openxmlformats.schemas.drawingml.x2006.main.STAdjCoordinate;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STAdjCoordinateImpl extends XmlUnionImpl implements STAdjCoordinate, STCoordinate, STGeomGuideName
{
    private static final long serialVersionUID = 1L;
    
    public STAdjCoordinateImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STAdjCoordinateImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
