// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.observers.DefaultObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;

public final class BlockingObservableMostRecent<T> implements Iterable<T>
{
    final ObservableSource<T> source;
    final T initialValue;
    
    public BlockingObservableMostRecent(final ObservableSource<T> source, final T initialValue) {
        this.source = source;
        this.initialValue = initialValue;
    }
    
    @Override
    public Iterator<T> iterator() {
        final MostRecentObserver<T> mostRecentObserver = new MostRecentObserver<T>(this.initialValue);
        this.source.subscribe(mostRecentObserver);
        return (Iterator<T>)mostRecentObserver.getIterable();
    }
    
    static final class MostRecentObserver<T> extends DefaultObserver<T>
    {
        volatile Object value;
        
        MostRecentObserver(final T value) {
            this.value = NotificationLite.next(value);
        }
        
        @Override
        public void onComplete() {
            this.value = NotificationLite.complete();
        }
        
        @Override
        public void onError(final Throwable e) {
            this.value = NotificationLite.error(e);
        }
        
        @Override
        public void onNext(final T args) {
            this.value = NotificationLite.next(args);
        }
        
        public MostRecentIterator getIterable() {
            return new MostRecentIterator();
        }
        
        final class MostRecentIterator implements Iterator<T>
        {
            private Object buf;
            
            @Override
            public boolean hasNext() {
                this.buf = MostRecentObserver.this.value;
                return !NotificationLite.isComplete(this.buf);
            }
            
            @Override
            public T next() {
                try {
                    if (this.buf == null) {
                        this.buf = MostRecentObserver.this.value;
                    }
                    if (NotificationLite.isComplete(this.buf)) {
                        throw new NoSuchElementException();
                    }
                    if (NotificationLite.isError(this.buf)) {
                        throw ExceptionHelper.wrapOrThrow(NotificationLite.getError(this.buf));
                    }
                    return NotificationLite.getValue(this.buf);
                }
                finally {
                    this.buf = null;
                }
            }
            
            @Override
            public void remove() {
                throw new UnsupportedOperationException("Read only iterator");
            }
        }
    }
}
