// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPositiveUniversalMeasure;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUnsignedDecimalNumber;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHpsMeasure;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STHpsMeasureImpl extends XmlUnionImpl implements STHpsMeasure, STUnsignedDecimalNumber, STPositiveUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STHpsMeasureImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STHpsMeasureImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
