// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.transformation;

import java.util.Iterator;

public interface NodePath extends Iterable<Object>
{
    Object get(final int i);
    
    int size();
    
    Object[] getArray();
    
    Iterator<Object> iterator();
}
