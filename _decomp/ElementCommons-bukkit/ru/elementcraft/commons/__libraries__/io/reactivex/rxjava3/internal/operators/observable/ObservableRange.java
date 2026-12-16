// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.observers.BasicIntQueueDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class ObservableRange extends Observable<Integer>
{
    private final int start;
    private final long end;
    
    public ObservableRange(final int start, final int count) {
        this.start = start;
        this.end = start + (long)count;
    }
    
    @Override
    protected void subscribeActual(final Observer<? super Integer> o) {
        final RangeDisposable parent = new RangeDisposable(o, this.start, this.end);
        o.onSubscribe(parent);
        parent.run();
    }
    
    static final class RangeDisposable extends BasicIntQueueDisposable<Integer>
    {
        private static final long serialVersionUID = 396518478098735504L;
        final Observer<? super Integer> downstream;
        final long end;
        long index;
        boolean fused;
        
        RangeDisposable(final Observer<? super Integer> actual, final long start, final long end) {
            this.downstream = actual;
            this.index = start;
            this.end = end;
        }
        
        void run() {
            if (this.fused) {
                return;
            }
            final Observer<? super Integer> actual = this.downstream;
            for (long e = this.end, i = this.index; i != e && this.get() == 0; ++i) {
                actual.onNext((int)i);
            }
            if (this.get() == 0) {
                this.lazySet(1);
                actual.onComplete();
            }
        }
        
        @Nullable
        @Override
        public Integer poll() {
            final long i = this.index;
            if (i != this.end) {
                this.index = i + 1L;
                return (int)i;
            }
            this.lazySet(1);
            return null;
        }
        
        @Override
        public boolean isEmpty() {
            return this.index == this.end;
        }
        
        @Override
        public void clear() {
            this.index = this.end;
            this.lazySet(1);
        }
        
        @Override
        public void dispose() {
            this.set(1);
        }
        
        @Override
        public boolean isDisposed() {
            return this.get() != 0;
        }
        
        @Override
        public int requestFusion(final int mode) {
            if ((mode & 0x1) != 0x0) {
                this.fused = true;
                return 1;
            }
            return 0;
        }
    }
}
