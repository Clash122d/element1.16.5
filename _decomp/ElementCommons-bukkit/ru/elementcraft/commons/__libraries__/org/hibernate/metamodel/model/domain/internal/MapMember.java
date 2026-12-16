// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import java.lang.reflect.Member;

public class MapMember implements Member
{
    private String name;
    private final Class<?> type;
    
    public MapMember(final String name, final Class<?> type) {
        this.name = name;
        this.type = type;
    }
    
    public Class<?> getType() {
        return this.type;
    }
    
    @Override
    public int getModifiers() {
        return 1;
    }
    
    @Override
    public boolean isSynthetic() {
        return false;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Class<?> getDeclaringClass() {
        return null;
    }
}
