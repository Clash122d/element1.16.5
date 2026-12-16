// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.google.common.util.concurrent;

import ru.elementcraft.commons.__libraries__.com.google.common.annotations.GwtCompatible;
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
