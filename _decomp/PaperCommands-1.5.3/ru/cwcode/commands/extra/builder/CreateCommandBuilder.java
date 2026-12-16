// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder;

import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.extra.command.executor.SimpleExecutor;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import ru.cwcode.commands.ArgumentParser;
import java.util.function.BiConsumer;
import ru.cwcode.commands.api.Sender;

public class CreateCommandBuilder<E, K, S extends Sender> extends CommandBuilder<E, K, S>
{
    BiConsumer<ArgumentParser, S> onExecute;
    String name;
    Consumer<ArgumentSet> argumentSetConsumer;
    private Argument[] arguments;
    
    public CreateCommandBuilder(final RepositoryAccessor<E, K, S> builder) {
        super(builder);
        this.name = "create";
        this.argumentSetConsumer = (__ -> {});
    }
    
    public CreateCommandBuilder<E, K, S> argumentSetEdit(final Consumer<ArgumentSet> argumentSet) {
        this.argumentSetConsumer = argumentSet;
        return this;
    }
    
    public CreateCommandBuilder<E, K, S> name(final String name) {
        this.name = name;
        return this;
    }
    
    public <A extends Argument> CreateCommandBuilder<E, K, S> fields(final A... arguments) {
        this.arguments = arguments;
        return this;
    }
    
    public CreateCommandBuilder<E, K, S> onExecute(final BiConsumer<ArgumentParser, S> onExecute) {
        this.onExecute = onExecute;
        return this;
    }
    
    @Override
    public void register(final Command command) {
        final ArgumentSet argumentSet = new ArgumentSet(new SimpleExecutor<Object>((s, argumentParser) -> this.onExecute.accept(argumentParser, (S)s)), new ExactStringArg(this.name), this.arguments);
        this.argumentSetConsumer.accept(argumentSet);
        command.arguments(argumentSet);
    }
}
