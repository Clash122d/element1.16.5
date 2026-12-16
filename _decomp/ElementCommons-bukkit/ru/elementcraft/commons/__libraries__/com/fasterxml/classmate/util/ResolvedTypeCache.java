// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.util;

import java.util.List;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.types.TypePlaceHolder;
import ru.elementcraft.commons.__libraries__.com.fasterxml.classmate.ResolvedType;
import java.io.Serializable;

public abstract class ResolvedTypeCache implements Serializable
{
    public static ResolvedTypeCache lruCache(final int maxEntries) {
        return new LRUTypeCache(maxEntries);
    }
    
    public static ResolvedTypeCache concurrentCache(final int maxEntries) {
        return new ConcurrentTypeCache(maxEntries);
    }
    
    public ResolvedTypeKey key(final Class<?> simpleType) {
        return new ResolvedTypeKey(simpleType);
    }
    
    public ResolvedTypeKey key(final Class<?> simpleType, final ResolvedType[] tp) {
        final int len = (tp == null) ? 0 : tp.length;
        if (len == 0) {
            return new ResolvedTypeKey(simpleType);
        }
        for (int i = 0; i < len; ++i) {
            if (tp[i] instanceof TypePlaceHolder) {
                return null;
            }
        }
        return new ResolvedTypeKey(simpleType, tp);
    }
    
    public abstract ResolvedType find(final ResolvedTypeKey p0);
    
    public abstract int size();
    
    public abstract void put(final ResolvedTypeKey p0, final ResolvedType p1);
    
    protected void _addForTest(final ResolvedType type) {
        final List<ResolvedType> tp = type.getTypeParameters();
        final ResolvedType[] tpa = tp.toArray(new ResolvedType[0]);
        this.put(this.key(type.getErasedType(), tpa), type);
    }
}
