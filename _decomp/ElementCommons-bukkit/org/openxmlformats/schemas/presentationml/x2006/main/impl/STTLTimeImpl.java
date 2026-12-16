// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.presentationml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTimeIndefinite;
import org.apache.xmlbeans.XmlUnsignedInt;
import org.openxmlformats.schemas.presentationml.x2006.main.STTLTime;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTLTimeImpl extends XmlUnionImpl implements STTLTime, XmlUnsignedInt, STTLTimeIndefinite
{
    private static final long serialVersionUID = 1L;
    
    public STTLTimeImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTLTimeImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
