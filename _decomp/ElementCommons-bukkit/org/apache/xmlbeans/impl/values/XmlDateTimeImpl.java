// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.values;

import org.apache.xmlbeans.SchemaType;
import org.apache.xmlbeans.XmlDateTime;

public class XmlDateTimeImpl extends JavaGDateHolderEx implements XmlDateTime
{
    public XmlDateTimeImpl() {
        super(XmlDateTime.type, false);
    }
    
    public XmlDateTimeImpl(final SchemaType type, final boolean complex) {
        super(type, complex);
    }
}
