// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.internal.util;

import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Action;
import ru.elementcraft.commons.__libraries__.io.reactivex.rxjava3.functions.Consumer;
import java.util.concurrent.CountDownLatch;

public final class BlockingIgnoringReceiver extends CountDownLatch implements Consumer<Throwable>, Action
{
    public Throwable error;
    
    public BlockingIgnoringReceiver() {
        super(1);
    }
    
    @Override
    public void accept(final Throwable e) {
        this.error = e;
        this.countDown();
    }
    
    @Override
    public void run() {
        this.countDown();
    }
}
