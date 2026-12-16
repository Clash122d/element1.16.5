// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.executor;

import ru.elementcraft.commons.__libraries__.org.redisson.api.RFuture;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandAsyncExecutor;
import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.command.CommandBatchService;

public class TasksBatchService extends TasksService
{
    private final CommandBatchService batchCommandService;
    
    public TasksBatchService(final Codec codec, final String name, final CommandAsyncExecutor commandExecutor, final String executorId) {
        super(codec, name, commandExecutor, executorId);
        this.batchCommandService = new CommandBatchService(commandExecutor);
    }
    
    @Override
    protected CommandAsyncExecutor getAddCommandExecutor() {
        return this.batchCommandService;
    }
    
    public List<Boolean> executeAdd() {
        return (List<Boolean>)this.batchCommandService.execute().getResponses();
    }
    
    public RFuture<List<Boolean>> executeAddAsync() {
        return (RFuture)this.batchCommandService.executeAsync();
    }
}
