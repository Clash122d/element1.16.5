// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.flowable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import java.util.NoSuchElementException;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.NotificationLite;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.subscribers.DefaultSubscriber;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.FlowableSubscriber;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Flowable;

public final class BlockingFlowableMostRecent<T> implements Iterable<T>
{
    final Flowable<T> source;
    final T initialValue;
    
    public BlockingFlowableMostRecent(final Flowable<T> source, final T initialValue) {
        this.source = source;
        this.initialValue = initialValue;
    }
    
    @Override
    public Iterator<T> iterator() {
        final MostRecentSubscriber<T> mostRecentSubscriber = new MostRecentSubscriber<T>(this.initialValue);
        this.source.subscribe(mostRecentSubscriber);
        return (Iterator<T>)mostRecentSubscriber.getIterable();
    }
    
    static final class MostRecentSubscriber<T> extends DefaultSubscriber<T>
    {
        volatile Object value;
        
        MostRecentSubscriber(final T value) {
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
        
        public Iterator getIterable() {
            return new Iterator();
        }
        
        final class Iterator implements java.util.Iterator<T>
        {
            private Object buf;
            
            @Override
            public boolean hasNext() {
                this.buf = MostRecentSubscriber.this.value;
                return !NotificationLite.isComplete(this.buf);
            }
            
            @Override
            public T next() {
                try {
                    if (this.buf == null) {
                        this.buf = MostRecentSubscriber.this.value;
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
