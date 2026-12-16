// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.id.enhanced;

import ru.elementcraft.commons.__libraries__.org.hibernate.id.IntegralDataTypeHolder;

public interface AccessCallback
{
    IntegralDataTypeHolder getNextValue();
    
    String getTenantIdentifier();
}
