// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUniversalMeasure;
import org.apache.xmlbeans.XmlInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedTwipsMeasure;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STSignedTwipsMeasureImpl extends XmlUnionImpl implements STSignedTwipsMeasure, XmlInteger, STUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STSignedTwipsMeasureImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STSignedTwipsMeasureImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
