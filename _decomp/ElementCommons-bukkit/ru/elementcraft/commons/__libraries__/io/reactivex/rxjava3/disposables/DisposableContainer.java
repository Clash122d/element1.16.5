// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables;

public interface DisposableContainer
{
    boolean add(final Disposable d);
    
    boolean remove(final Disposable d);
    
    boolean delete(final Disposable d);
}
