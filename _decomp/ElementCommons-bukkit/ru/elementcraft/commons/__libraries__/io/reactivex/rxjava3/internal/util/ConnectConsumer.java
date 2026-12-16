// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.disposables.Disposable;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;

public final class ConnectConsumer implements Consumer<Disposable>
{
    public Disposable disposable;
    
    @Override
    public void accept(final Disposable t) {
        this.disposable = t;
    }
}
