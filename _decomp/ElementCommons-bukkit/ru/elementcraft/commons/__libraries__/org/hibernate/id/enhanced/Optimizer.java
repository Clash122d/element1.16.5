// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;
import java.io.Serializable;

public interface Optimizer
{
    Serializable generate(final AccessCallback p0);
    
    IntegralDataTypeHolder getLastSourceValue();
    
    int getIncrementSize();
    
    boolean applyIncrementSizeToSourceValues();
}
