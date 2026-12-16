// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.Supplier;
import java.util.Iterator;
import java.util.Collection;

@FunctionalInterface
public interface Disposable
{
    void dispose();
    
    default boolean isDisposed() {
        return false;
    }
    
    public interface Composite extends Disposable
    {
        boolean add(final Disposable p0);
        
        default boolean addAll(final Collection<? extends Disposable> ds) {
            boolean abort = this.isDisposed();
            for (final Disposable d : ds) {
                if (abort) {
                    d.dispose();
                }
                else {
                    abort = !this.add(d);
                }
            }
            return !abort;
        }
        
        void dispose();
        
        boolean isDisposed();
        
        boolean remove(final Disposable p0);
        
        int size();
    }
    
    public interface Swap extends Disposable, Supplier<Disposable>
    {
        boolean update(@Nullable final Disposable p0);
        
        boolean replace(@Nullable final Disposable p0);
    }
}
