// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.operators.observable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.plugins.RxJavaPlugins;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.exceptions.Exceptions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util.ExceptionHelper;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.functions.Functions;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Supplier;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.ObservableSource;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable.FuseToObservable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import java.util.Collection;

public final class ObservableToListSingle<T, U extends Collection<? super T>> extends Single<U> implements FuseToObservable<U>
{
    final ObservableSource<T> source;
    final Supplier<U> collectionSupplier;
    
    public ObservableToListSingle(final ObservableSource<T> source, final int defaultCapacityHint) {
        this.source = source;
        this.collectionSupplier = (Supplier<U>)Functions.createArrayList(defaultCapacityHint);
    }
    
    public ObservableToListSingle(final ObservableSource<T> source, final Supplier<U> collectionSupplier) {
        this.source = source;
        this.collectionSupplier = collectionSupplier;
    }
    
    public void subscribeActual(final SingleObserver<? super U> t) {
        U coll;
        try {
            coll = ExceptionHelper.nullCheck(this.collectionSupplier.get(), "The collectionSupplier returned a null Collection.");
        }
        catch (final Throwable e) {
            Exceptions.throwIfFatal(e);
            EmptyDisposable.error(e, t);
            return;
        }
        this.source.subscribe(new ToListObserver<Object, Object>(t, coll));
    }
    
    @Override
    public Observable<U> fuseToObservable() {
        return RxJavaPlugins.onAssembly((Observable<U>)new ObservableToList((ObservableSource<Object>)this.source, (Supplier<Collection>)this.collectionSupplier));
    }
    
    static final class ToListObserver<T, U extends Collection<? super T>> implements Observer<T>, Disposable
    {
        final SingleObserver<? super U> downstream;
        U collection;
        Disposable upstream;
        
        ToListObserver(final SingleObserver<? super U> actual, final U collection) {
            this.downstream = actual;
            this.collection = collection;
        }
        
        @Override
        public void onSubscribe(final Disposable d) {
            if (DisposableHelper.validate(this.upstream, d)) {
                this.upstream = d;
                this.downstream.onSubscribe(this);
            }
        }
        
        @Override
        public void dispose() {
            this.upstream.dispose();
        }
        
        @Override
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }
        
        @Override
        public void onNext(final T t) {
            this.collection.add(t);
        }
        
        @Override
        public void onError(final Throwable t) {
            this.collection = null;
            this.downstream.onError(t);
        }
        
        @Override
        public void onComplete() {
            final U c = this.collection;
            this.collection = null;
            this.downstream.onSuccess(c);
        }
    }
}
