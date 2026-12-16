// 
// Decompiled by Procyon v0.6.0
// 

package org.openxmlformats.schemas.wordprocessingml.x2006.main.impl;

import org.apache.xmlbeans.SchemaType;
import org.openxmlformats.schemas.officeDocument.x2006.sharedTypes.STUniversalMeasure;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STDecimalNumberOrPercent;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMeasurementOrPercent;
import org.apache.xmlbeans.impl.values.XmlUnionImpl;

public class STMeasurementOrPercentImpl extends XmlUnionImpl implements STMeasurementOrPercent, STDecimalNumberOrPercent, STUniversalMeasure
{
    private static final long serialVersionUID = 1L;
    
    public STMeasurementOrPercentImpl(final SchemaType sType) {
        super(sType, false);
    }
    
    protected STMeasurementOrPercentImpl(final SchemaType sType, final boolean b) {
        super(sType, b);
    }
}
