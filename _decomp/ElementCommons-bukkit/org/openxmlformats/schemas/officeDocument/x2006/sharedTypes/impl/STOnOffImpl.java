// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff1;
import org.apache.xmlbeans.XmlBoolean;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STOnOff;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STOnOffImpl extends XmlUnionImpl implements STOnOff, XmlBoolean, STOnOff1
{
    private static final long serialVersionUID = 1L;
    
    public STOnOffImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STOnOffImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
