// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPercentage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STUnqualifiedPercentage;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumberOrPercent;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STDecimalNumberOrPercentImpl extends XmlUnionImpl implements STDecimalNumberOrPercent, STUnqualifiedPercentage, STPercentage
{
    private static final long serialVersionUID = 1L;
    
    public STDecimalNumberOrPercentImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STDecimalNumberOrPercentImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
