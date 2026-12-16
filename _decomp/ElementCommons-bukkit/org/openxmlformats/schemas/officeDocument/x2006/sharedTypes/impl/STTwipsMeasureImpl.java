// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STPositiveUniversalMeasure;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUnsignedDecimalNumber;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STTwipsMeasure;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STTwipsMeasureImpl extends XmlUnionImpl implements STTwipsMeasure, STUnsignedDecimalNumber, STPositiveUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STTwipsMeasureImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STTwipsMeasureImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
