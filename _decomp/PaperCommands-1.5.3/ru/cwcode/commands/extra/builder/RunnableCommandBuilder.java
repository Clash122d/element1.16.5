// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder;

import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.extra.command.executor.ExtraExecutor;
import ru.cwcode.cwutils.collections.CollectionUtils;
import ru.cwcode.commands.arguments.ExactStringArg;
import java.util.Collection;
import ru.cwcode.commands.Command;
import java.util.ArrayList;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import ru.cwcode.commands.Argument;
import java.util.List;
import ru.cwcode.commands.ArgumentParser;
import ru.cwcode.commands.extra.TriConsumer;
import ru.cwcode.commands.api.Sender;

public class RunnableCommandBuilder<E, K, S extends Sender> extends CommandBuilder<E, K, S>
{
    TriConsumer<S, E, ArgumentParser> onExecute;
    String subcommandName;
    List<Argument> arguments;
    Consumer<ArgumentSet> argumentSetConsumer;
    
    public RunnableCommandBuilder(final RepositoryAccessor<E, K, S> builder) {
        super(builder);
        this.subcommandName = "run";
        this.arguments = new ArrayList<Argument>();
        this.argumentSetConsumer = (__ -> {});
    }
    
    public RunnableCommandBuilder<E, K, S> withSubcommandName(final String subcommandName) {
        this.subcommandName = subcommandName;
        return this;
    }
    
    public RunnableCommandBuilder<E, K, S> argumentSetEdit(final Consumer<ArgumentSet> argumentSet) {
        this.argumentSetConsumer = argumentSet;
        return this;
    }
    
    public RunnableCommandBuilder<E, K, S> runnable(final TriConsumer<S, E, ArgumentParser> onExecute) {
        this.onExecute = onExecute;
        return this;
    }
    
    public RunnableCommandBuilder<E, K, S> withArguments(final Argument... arguments) {
        this.arguments = List.of(arguments);
        return this;
    }
    
    @Override
    public void register(final Command command) {
        final Argument[] args = CollectionUtils.combine(List.of(new ExactStringArg(this.subcommandName), this.repositoryAccessor.keyArgument()), this.arguments).toArray(Argument[]::new);
        final ArgumentSet argumentSet = new ArgumentSet(new ExtraExecutor<Object, Object, Object>(this.repositoryAccessor, (sender, element, parser) -> this.onExecute.accept((S)sender, (E)element, parser), 1), args);
        this.argumentSetConsumer.accept(argumentSet);
        command.arguments(argumentSet);
    }
}
