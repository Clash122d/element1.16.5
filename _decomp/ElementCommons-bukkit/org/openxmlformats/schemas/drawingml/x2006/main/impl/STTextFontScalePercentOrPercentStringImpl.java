// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.drawingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPercentage;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontScalePercent;
import org.openxmlformats.schemas.drawingml.x2006.main.STTextFontScalePercentOrPercentString;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTextFontScalePercentOrPercentStringImpl extends XmlUnionImpl implements STTextFontScalePercentOrPercentString, STTextFontScalePercent, STPercentage
{
    private static final long serialVersionUID = 1L;
    
    public STTextFontScalePercentOrPercentStringImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTextFontScalePercentOrPercentStringImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
