// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.parallel;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

@FunctionalInterface
public interface ParallelTransformer<Upstream, Downstream>
{
    @NonNull
    ParallelFlowable<Downstream> apply(@NonNull final ParallelFlowable<Upstream> upstream);
}
