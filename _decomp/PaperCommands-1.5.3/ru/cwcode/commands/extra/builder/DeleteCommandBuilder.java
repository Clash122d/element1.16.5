// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder;

import ru.cwcode.commands.ArgumentParser;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.extra.command.executor.ExtraExecutor;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import java.util.function.BiConsumer;
import ru.cwcode.commands.api.Sender;

public class DeleteCommandBuilder<E, K, S extends Sender> extends CommandBuilder<E, K, S>
{
    BiConsumer<S, E> onExecute;
    String name;
    Consumer<ArgumentSet> argumentSetConsumer;
    
    public DeleteCommandBuilder(final RepositoryAccessor<E, K, S> builder) {
        super(builder);
        this.name = "delete";
        this.argumentSetConsumer = (__ -> {});
    }
    
    public DeleteCommandBuilder<E, K, S> argumentSetEdit(final Consumer<ArgumentSet> argumentSet) {
        this.argumentSetConsumer = argumentSet;
        return this;
    }
    
    public DeleteCommandBuilder<E, K, S> name(final String name) {
        this.name = name;
        return this;
    }
    
    public DeleteCommandBuilder<E, K, S> onExecute(final BiConsumer<S, E> onExecute) {
        this.onExecute = onExecute;
        return this;
    }
    
    @Override
    public void register(final Command command) {
        final ArgumentSet argumentSet = new ArgumentSet(new ExtraExecutor<Object, Object, Object>(this.repositoryAccessor, (s, e, __) -> this.onExecute.accept((S)s, (E)e), 1), new ExactStringArg(this.name), new Argument[] { this.repositoryAccessor.keyArgument() });
        this.argumentSetConsumer.accept(argumentSet);
        command.arguments(argumentSet);
    }
}
