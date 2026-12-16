// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.jdk8;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.SingleObserver;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observer;
import java.util.stream.Stream;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Function;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Single;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core.Observable;

public final class SingleFlattenStreamAsObservable<T, R> extends Observable<R>
{
    final Single<T> source;
    final Function<? super T, ? extends Stream<? extends R>> mapper;
    
    public SingleFlattenStreamAsObservable(final Single<T> source, final Function<? super T, ? extends Stream<? extends R>> mapper) {
        this.source = source;
        this.mapper = mapper;
    }
    
    @Override
    protected void subscribeActual(@NonNull final Observer<? super R> s) {
        this.source.subscribe(new MaybeFlattenStreamAsObservable.FlattenStreamMultiObserver<Object, Object>(s, this.mapper));
    }
}
