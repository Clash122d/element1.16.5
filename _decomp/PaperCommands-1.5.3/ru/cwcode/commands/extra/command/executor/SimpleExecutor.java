// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.command.executor;

import java.util.Optional;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.commands.ArgumentParser;
import java.util.function.BiConsumer;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.api.Sender;

public class SimpleExecutor<S extends Sender> extends AbstractExecutor
{
    BiConsumer<S, ArgumentParser> onExecute;
    
    public SimpleExecutor(final BiConsumer<S, ArgumentParser> onExecute) {
        this.onExecute = onExecute;
    }
    
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        this.onExecute.accept((S)this.sender, this.parser);
    }
    
    @Override
    public void handleError(final Exception exception) {
        exception.printStackTrace();
    }
    
    @Override
    protected Audience sender() {
        return null;
    }
    
    @Override
    protected Optional<? extends Audience> argP(final int index) {
        return Optional.empty();
    }
}
