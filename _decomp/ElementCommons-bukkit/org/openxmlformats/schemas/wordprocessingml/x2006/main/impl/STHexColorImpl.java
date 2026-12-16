// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STHexColorRGB;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColorAuto;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHexColor;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STHexColorImpl extends XmlUnionImpl implements STHexColor, STHexColorAuto, STHexColorRGB
{
    private static final long serialVersionUID = 1L;
    
    public STHexColorImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STHexColorImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
