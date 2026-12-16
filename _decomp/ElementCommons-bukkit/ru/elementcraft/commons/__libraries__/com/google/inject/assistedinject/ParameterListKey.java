// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject;

import java.util.Arrays;
import java.util.Collection;
import java.util.ArrayList;
import java.lang.reflect.Type;
import java.util.List;

class ParameterListKey
{
    private final List<Type> paramList;
    
    public ParameterListKey(final List<Type> paramList) {
        this.paramList = new ArrayList<Type>(paramList);
    }
    
    public ParameterListKey(final Type[] types) {
        this(Arrays.asList(types));
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ParameterListKey)) {
            return false;
        }
        final ParameterListKey other = (ParameterListKey)o;
        return this.paramList.equals(other.paramList);
    }
    
    @Override
    public int hashCode() {
        return this.paramList.hashCode();
    }
    
    @Override
    public String toString() {
        return this.paramList.toString();
    }
}
