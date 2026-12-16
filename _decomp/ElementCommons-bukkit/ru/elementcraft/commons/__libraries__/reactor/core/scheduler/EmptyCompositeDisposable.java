// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.reactor.core.Disposable;

final class EmptyCompositeDisposable implements Disposable.Composite
{
    @Override
    public boolean add(final Disposable d) {
        return false;
    }
    
    @Override
    public boolean addAll(final Collection<? extends Disposable> ds) {
        return false;
    }
    
    @Override
    public boolean remove(final Disposable d) {
        return false;
    }
    
    @Override
    public int size() {
        return 0;
    }
    
    @Override
    public void dispose() {
    }
    
    @Override
    public boolean isDisposed() {
        return false;
    }
}
