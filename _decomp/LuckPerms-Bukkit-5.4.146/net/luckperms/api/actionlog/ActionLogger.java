// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.actionlog;

import net.luckperms.api.util.Page;
import java.util.List;
import net.luckperms.api.actionlog.filter.ActionFilter;
import java.util.concurrent.CompletableFuture;

public interface ActionLogger
{
    Action.Builder actionBuilder();
    
    @Deprecated
    CompletableFuture<ActionLog> getLog();
    
    CompletableFuture<List<Action>> queryActions(final ActionFilter p0);
    
    CompletableFuture<Page<Action>> queryActions(final ActionFilter p0, final int p1, final int p2);
    
    CompletableFuture<Void> submit(final Action p0);
    
    CompletableFuture<Void> submitToStorage(final Action p0);
    
    CompletableFuture<Void> broadcastAction(final Action p0);
}
