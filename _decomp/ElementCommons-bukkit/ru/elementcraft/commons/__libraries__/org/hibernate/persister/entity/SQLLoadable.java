// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;

@Deprecated(since = "6", forRemoval = true)
public interface SQLLoadable extends Loadable
{
    String[] getSubclassPropertyColumnAliases(final String p0, final String p1);
    
    String[] getSubclassPropertyColumnNames(final String p0);
    
    String selectFragment(final String p0, final String p1);
    
    Type getType();
}
