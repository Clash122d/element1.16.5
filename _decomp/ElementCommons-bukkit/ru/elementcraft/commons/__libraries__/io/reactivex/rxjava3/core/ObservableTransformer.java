// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.core;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface ObservableTransformer<Upstream, Downstream>
{
    @NonNull
    ObservableSource<Downstream> apply(@NonNull final Observable<Upstream> upstream);
}
