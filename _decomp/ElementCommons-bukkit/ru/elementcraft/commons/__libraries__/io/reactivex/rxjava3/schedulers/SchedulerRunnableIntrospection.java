// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.schedulers;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.annotations.NonNull;

public interface SchedulerRunnableIntrospection
{
    @NonNull
    Runnable getWrappedRunnable();
}
