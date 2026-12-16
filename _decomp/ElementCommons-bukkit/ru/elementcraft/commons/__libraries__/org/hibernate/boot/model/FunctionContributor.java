// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.JavaServiceLoadable;

@JavaServiceLoadable
public interface FunctionContributor
{
    void contributeFunctions(final FunctionContributions p0);
    
    default int ordinal() {
        return 1000;
    }
}
