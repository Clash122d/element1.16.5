// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextScaleDecimal;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextScalePercent;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STTextScale;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTextScaleImpl extends XmlUnionImpl implements STTextScale, STTextScalePercent, STTextScaleDecimal
{
    private static final long serialVersionUID = 1L;
    
    public STTextScaleImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTextScaleImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
