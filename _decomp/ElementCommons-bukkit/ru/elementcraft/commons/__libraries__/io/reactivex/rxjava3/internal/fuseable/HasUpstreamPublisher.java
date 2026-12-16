// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.fuseable;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;
import ru.elementcraft.commons.__libraries__.org.reactivestreams.Publisher;

public interface HasUpstreamPublisher<T>
{
    @NonNull
    Publisher<T> source();
}
