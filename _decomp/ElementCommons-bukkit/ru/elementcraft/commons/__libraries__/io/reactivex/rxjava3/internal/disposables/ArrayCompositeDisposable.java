// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

public final class ArrayCompositeDisposable extends AtomicReferenceArray<Disposable> implements Disposable
{
    private static final long serialVersionUID = 2746389416410565408L;
    
    public ArrayCompositeDisposable(final int capacity) {
        super(capacity);
    }
    
    public boolean setResource(final int index, final Disposable resource) {
        while (true) {
            final Disposable o = this.get(index);
            if (o == DisposableHelper.DISPOSED) {
                resource.dispose();
                return false;
            }
            if (this.compareAndSet(index, o, resource)) {
                if (o != null) {
                    o.dispose();
                }
                return true;
            }
        }
    }
    
    public Disposable replaceResource(final int index, final Disposable resource) {
        while (true) {
            final Disposable o = this.get(index);
            if (o == DisposableHelper.DISPOSED) {
                resource.dispose();
                return null;
            }
            if (this.compareAndSet(index, o, resource)) {
                return o;
            }
        }
    }
    
    @Override
    public void dispose() {
        if (this.get(0) != DisposableHelper.DISPOSED) {
            for (int s = this.length(), i = 0; i < s; ++i) {
                Disposable o = this.get(i);
                if (o != DisposableHelper.DISPOSED) {
                    o = ((AtomicReferenceArray<DisposableHelper>)this).getAndSet(i, DisposableHelper.DISPOSED);
                    if (o != DisposableHelper.DISPOSED && o != null) {
                        o.dispose();
                    }
                }
            }
        }
    }
    
    @Override
    public boolean isDisposed() {
        return this.get(0) == DisposableHelper.DISPOSED;
    }
}
