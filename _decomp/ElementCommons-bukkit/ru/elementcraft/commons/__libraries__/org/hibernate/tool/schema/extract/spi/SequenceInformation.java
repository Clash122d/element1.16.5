// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.relational.QualifiedSequenceName;

public interface SequenceInformation
{
    QualifiedSequenceName getSequenceName();
    
    Number getStartValue();
    
    Number getMinValue();
    
    Number getMaxValue();
    
    Number getIncrementValue();
}
