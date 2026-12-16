// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder.update;

import ru.cwcode.commands.ArgumentParser;
import java.util.Iterator;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.extra.command.executor.ExtraExecutor;
import ru.cwcode.commands.Command;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.extra.TriConsumer;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import java.util.HashMap;
import ru.cwcode.commands.extra.builder.CommandBuilder;
import ru.cwcode.commands.api.Sender;

public class UpdateCommandBuilder<E, K, S extends Sender> extends CommandBuilder<E, K, S>
{
    HashMap<String, UpdatableField<E, Object, S>> fields;
    String name;
    Consumer<ArgumentSet> argumentSetConsumer;
    
    public UpdateCommandBuilder(final RepositoryAccessor<E, K, S> builder) {
        super(builder);
        this.fields = new HashMap<String, UpdatableField<E, Object, S>>();
        this.name = "update";
        this.argumentSetConsumer = (__ -> {});
    }
    
    public UpdateCommandBuilder<E, K, S> argumentSetEdit(final Consumer<ArgumentSet> argumentSet) {
        this.argumentSetConsumer = argumentSet;
        return this;
    }
    
    public UpdateCommandBuilder<E, K, S> name(final String name) {
        this.name = name;
        return this;
    }
    
    public <A extends Argument> UpdateCommandBuilder<E, K, S> field(final String name, final A argument, final TriConsumer<E, Object, S> consumer) {
        this.fields.put(name, new UpdatableField<E, Object, S>(name, argument, consumer));
        return this;
    }
    
    @Override
    public void register(final Command command) {
        for (final UpdatableField<E, Object, S> field : this.fields.values()) {
            final ArgumentSet argumentSet = new ArgumentSet(new ExtraExecutor<Object, Object, Object>(this.repositoryAccessor, (s, e, __) -> this.update(s, e, field), 1), new ExactStringArg(this.name), new Argument[] { this.repositoryAccessor.keyArgument(), new ExactStringArg("set"), new ExactStringArg(field.name), field.argument });
            this.argumentSetConsumer.accept(argumentSet);
            command.arguments(argumentSet);
        }
    }
    
    private void update(final S sender, final E element, final UpdatableField<E, Object, S> field) {
        field.consumer.accept(element, field.argument.map(), sender);
    }
}
