// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import java.util.Iterator;
import java.util.Collection;

public interface NodePath extends Iterable<Object>
{
    default NodePath of(final Object[] path) {
        if (path.length == 0) {
            return NodePathImpl.EMPTY;
        }
        return new NodePathImpl(path, true);
    }
    
    default NodePath of(final Collection<?> path) {
        if (path.isEmpty()) {
            return NodePathImpl.EMPTY;
        }
        return new NodePathImpl(path.toArray(), false);
    }
    
    default NodePath path(final Object... elements) {
        return of(elements);
    }
    
    default NodePath path() {
        return NodePathImpl.EMPTY;
    }
    
    Object get(final int i);
    
    int size();
    
    Object[] array();
    
    NodePath withAppendedChild(final Object childKey);
    
    NodePath with(final int index, final Object value) throws IndexOutOfBoundsException;
    
    NodePath plus(final NodePath other);
    
    Iterator<Object> iterator();
    
    NodePath copy();
}
