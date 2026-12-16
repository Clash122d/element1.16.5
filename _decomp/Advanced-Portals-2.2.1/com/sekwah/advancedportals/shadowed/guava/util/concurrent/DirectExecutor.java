// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.guava.util.concurrent;

import com.sekwah.advancedportals.shadowed.guava.annotations.GwtCompatible;
import java.util.concurrent.Executor;

@ElementTypesAreNonnullByDefault
@GwtCompatible
enum DirectExecutor implements Executor
{
    INSTANCE;
    
    @Override
    public void execute(final Runnable command) {
        command.run();
    }
    
    @Override
    public String toString() {
        return "MoreExecutors.directExecutor()";
    }
}
