// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record.common;

import org.apache.poi.util.LittleEndianOutput;
import org.apache.poi.common.usermodel.GenericRecord;

public interface SharedFeature extends GenericRecord
{
    String toString();
    
    void serialize(final LittleEndianOutput p0);
    
    int getDataSize();
    
    SharedFeature copy();
}
