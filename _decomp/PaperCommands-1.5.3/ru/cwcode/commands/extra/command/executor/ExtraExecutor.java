// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.command.executor;

import java.util.Optional;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.cwutils.messages.TargetableMessageReturn;
import ru.cwcode.cwutils.messages.MessageReturn;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.ArgumentParser;
import ru.cwcode.commands.extra.TriConsumer;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.api.Sender;

public class ExtraExecutor<E, K, S extends Sender> extends AbstractExecutor
{
    private final TriConsumer<S, E, ArgumentParser> onExecute;
    private final int keyIndex;
    private final RepositoryAccessor<E, K, S> builder;
    
    public ExtraExecutor(final RepositoryAccessor<E, K, S> builder, final TriConsumer<S, E, ArgumentParser> onExecute, final int keyIndex) {
        this.onExecute = onExecute;
        this.keyIndex = keyIndex;
        this.builder = builder;
    }
    
    @Override
    public void executeForPlayer() throws MessageReturn, TargetableMessageReturn {
        final S senderCast = (S)this.sender;
        final String stringKey = this.arg(this.keyIndex).toString();
        final K key = this.builder.stringToKey(stringKey);
        final E element = this.builder.keyToElement(senderCast, key);
        this.onExecute.accept(senderCast, element, this.parser);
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
