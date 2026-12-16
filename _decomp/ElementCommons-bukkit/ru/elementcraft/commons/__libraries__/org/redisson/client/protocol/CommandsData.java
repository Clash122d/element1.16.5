// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.client.protocol;

import ru.elementcraft.commons.__libraries__.org.redisson.misc.LogHelper;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.concurrent.CompletableFuture;
import java.util.List;

public class CommandsData implements QueueCommand
{
    private final List<CommandData<?, ?>> commands;
    private final List<CommandData<?, ?>> attachedCommands;
    private final CompletableFuture<Void> promise;
    private final boolean skipResult;
    private final boolean atomic;
    private final boolean queued;
    private final boolean syncSlaves;
    
    public CommandsData(final CompletableFuture<Void> promise, final List<CommandData<?, ?>> commands, final boolean queued, final boolean syncSlaves) {
        this(promise, commands, null, false, false, queued, syncSlaves);
    }
    
    public CommandsData(final CompletableFuture<Void> promise, final List<CommandData<?, ?>> commands, final boolean skipResult, final boolean atomic, final boolean queued, final boolean syncSlaves) {
        this(promise, commands, null, skipResult, atomic, queued, syncSlaves);
    }
    
    public CommandsData(final CompletableFuture<Void> promise, final List<CommandData<?, ?>> commands, final List<CommandData<?, ?>> attachedCommands, final boolean skipResult, final boolean atomic, final boolean queued, final boolean syncSlaves) {
        this.promise = promise;
        this.commands = commands;
        this.skipResult = skipResult;
        this.atomic = atomic;
        this.attachedCommands = attachedCommands;
        this.queued = queued;
        this.syncSlaves = syncSlaves;
    }
    
    public boolean isSyncSlaves() {
        return this.syncSlaves;
    }
    
    public CompletableFuture<Void> getPromise() {
        return this.promise;
    }
    
    public boolean isQueued() {
        return this.queued;
    }
    
    public boolean isAtomic() {
        return this.atomic;
    }
    
    public boolean isSkipResult() {
        return this.skipResult;
    }
    
    public List<CommandData<?, ?>> getAttachedCommands() {
        return this.attachedCommands;
    }
    
    public List<CommandData<?, ?>> getCommands() {
        return this.commands;
    }
    
    @Override
    public List<CommandData<Object, Object>> getPubSubOperations() {
        final List<CommandData<Object, Object>> result = new ArrayList<CommandData<Object, Object>>();
        for (final CommandData<?, ?> commandData : this.commands) {
            if (RedisCommands.PUBSUB_COMMANDS.contains(commandData.getCommand().getName())) {
                result.add((CommandData<Object, Object>)commandData);
            }
        }
        return result;
    }
    
    @Override
    public boolean tryFailure(final Throwable cause) {
        return this.promise.completeExceptionally(cause);
    }
    
    @Override
    public String toString() {
        return "CommandsData{commands=" + LogHelper.toString(this.commands) + ", promise=" + this.promise + ", skipResult=" + this.skipResult + ", atomic=" + this.atomic + ", queued=" + this.queued + ", syncSlaves=" + this.syncSlaves + '}';
    }
    
    @Override
    public boolean isExecuted() {
        return this.promise.isDone();
    }
    
    @Override
    public boolean isBlockingCommand() {
        return false;
    }
}
