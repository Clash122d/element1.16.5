// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.operators;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.Nullable;

public interface SimplePlainQueue<T> extends SimpleQueue<T>
{
    @Nullable
    T poll();
}
