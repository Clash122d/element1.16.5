// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra;

import ru.cwcode.commands.Command;
import ru.cwcode.commands.extra.builder.list.ListCommandBuilder;
import ru.cwcode.commands.extra.builder.CreateCommandBuilder;
import ru.cwcode.commands.extra.builder.RunnableCommandBuilder;
import ru.cwcode.commands.extra.builder.update.UpdateCommandBuilder;
import ru.cwcode.commands.extra.builder.DeleteCommandBuilder;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.function.Function;
import java.util.function.BiFunction;
import java.util.ArrayList;
import ru.cwcode.commands.extra.builder.CommandBuilder;
import java.util.List;
import ru.cwcode.commands.api.Sender;

public class ExtraCommandBuilder<E, K, S extends Sender>
{
    private final RepositoryAccessor<E, K, S> repositoryAccessor;
    private final List<CommandBuilder<E, K, S>> builders;
    
    public ExtraCommandBuilder(final RepositoryAccessor<E, K, S> repositoryAccessor) {
        this.builders = new ArrayList<CommandBuilder<E, K, S>>();
        this.repositoryAccessor = repositoryAccessor;
    }
    
    public static <E, S extends Sender> ExtraCommandBuilder<E, String, S> of(final BiFunction<E, S, String> elementToKey, final BiFunction<String, S, E> keyToElement, final Function<S, Collection<String>> keys) {
        return new ExtraCommandBuilder<E, String, S>(new RepositoryAccessor<E, String, S>(elementToKey, keyToElement, s -> s, s -> s, keys));
    }
    
    public static <E, K, S extends Sender> ExtraCommandBuilder<E, K, S> of(final BiFunction<E, S, K> elementToKey, final BiFunction<K, S, E> keyToElement, final Function<K, String> keyToString, final Function<String, K> stringToKey, final Function<S, Collection<K>> keys) {
        return new ExtraCommandBuilder<E, K, S>(new RepositoryAccessor<E, K, S>(elementToKey, keyToElement, keyToString, stringToKey, keys));
    }
    
    public <B extends CommandBuilder<E, K, S>> ExtraCommandBuilder<E, K, S> builder(final Function<RepositoryAccessor<E, K, S>, B> builderCreator, final Consumer<B> builder) {
        final B b = builderCreator.apply(this.repositoryAccessor);
        builder.accept(b);
        this.builders.add(b);
        return this;
    }
    
    public ExtraCommandBuilder<E, K, S> delete(final Consumer<DeleteCommandBuilder<E, K, S>> builder) {
        return this.builder(DeleteCommandBuilder::new, (Consumer<DeleteCommandBuilder>)builder);
    }
    
    public ExtraCommandBuilder<E, K, S> update(final Consumer<UpdateCommandBuilder<E, K, S>> builder) {
        return this.builder(UpdateCommandBuilder::new, (Consumer<UpdateCommandBuilder>)builder);
    }
    
    public ExtraCommandBuilder<E, K, S> runnable(final Consumer<RunnableCommandBuilder<E, K, S>> builder) {
        return this.builder(RunnableCommandBuilder::new, (Consumer<RunnableCommandBuilder>)builder);
    }
    
    public ExtraCommandBuilder<E, K, S> create(final Consumer<CreateCommandBuilder<E, K, S>> builder) {
        return this.builder(CreateCommandBuilder::new, (Consumer<CreateCommandBuilder>)builder);
    }
    
    public ExtraCommandBuilder<E, K, S> list(final Consumer<ListCommandBuilder<E, K, S>> builder) {
        return this.builder(ListCommandBuilder::new, (Consumer<ListCommandBuilder>)builder);
    }
    
    public Command build(final String commandName) {
        final Command command = new Command(commandName);
        this.builders.forEach(builder -> builder.register(command));
        return command;
    }
}
