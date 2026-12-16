// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUniversalMeasure;
import org.apache.xmlbeans.XmlInteger;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STSignedHpsMeasure;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STSignedHpsMeasureImpl extends XmlUnionImpl implements STSignedHpsMeasure, XmlInteger, STUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STSignedHpsMeasureImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STSignedHpsMeasureImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
