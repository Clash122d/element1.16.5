// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder.list;

import java.util.Collection;
import net.kyori.adventure.text.event.ClickEvent;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import java.util.Iterator;
import ru.cwcode.commands.extra.command.argument.PageArgument;
import java.util.function.BiConsumer;
import ru.cwcode.commands.extra.command.executor.SimpleExecutor;
import ru.cwcode.commands.preconditions.impl.HiddenCommandPrecondition;
import ru.cwcode.commands.preconditions.Precondition;
import ru.cwcode.commands.executor.AbstractExecutor;
import ru.cwcode.commands.arguments.basic.StringArg;
import ru.cwcode.commands.Argument;
import ru.cwcode.commands.arguments.ExactStringArg;
import ru.cwcode.commands.ArgumentParser;
import ru.cwcode.commands.extra.TriConsumer;
import ru.cwcode.commands.extra.command.executor.ExtraExecutor;
import java.util.ArrayList;
import ru.cwcode.commands.extra.RepositoryAccessor;
import ru.cwcode.commands.ArgumentSet;
import java.util.function.Consumer;
import ru.cwcode.commands.Command;
import net.kyori.adventure.text.Component;
import java.util.List;
import ru.cwcode.commands.extra.builder.CommandBuilder;
import ru.cwcode.commands.api.Sender;

public class ListCommandBuilder<E, K, S extends Sender> extends CommandBuilder<E, K, S>
{
    List<ListField<E, S>> fields;
    int pageSize;
    Component separator;
    ListDecorator<S> listDecorator;
    String name;
    Command command;
    boolean showIndex;
    Consumer<ArgumentSet> argumentSetConsumer;
    
    public ListCommandBuilder(final RepositoryAccessor<E, K, S> builder) {
        super(builder);
        this.fields = new ArrayList<ListField<E, S>>();
        this.pageSize = 10;
        this.separator = Component.text(" ");
        this.listDecorator = new ListDecorator<S>();
        this.name = "list";
        this.showIndex = false;
        this.argumentSetConsumer = (__ -> {});
    }
    
    public ListCommandBuilder<E, K, S> argumentSetEdit(final Consumer<ArgumentSet> argumentSet) {
        this.argumentSetConsumer = argumentSet;
        return this;
    }
    
    public ListCommandBuilder<E, K, S> showIndex(final boolean showIndex) {
        this.showIndex = showIndex;
        return this;
    }
    
    public ListCommandBuilder<E, K, S> field(final Consumer<ListField<E, S>> fieldConsumer) {
        final ListField<E, S> field = new ListField<E, S>();
        fieldConsumer.accept(field);
        this.fields.add(field);
        return this;
    }
    
    public ListCommandBuilder<E, K, S> decorate(final Consumer<ListDecorator<S>> listDecorator) {
        listDecorator.accept(this.listDecorator);
        return this;
    }
    
    public ListCommandBuilder<E, K, S> separator(final Component separator) {
        this.separator = separator;
        return this;
    }
    
    public ListCommandBuilder<E, K, S> name(final String name) {
        this.name = name;
        return this;
    }
    
    public ListCommandBuilder<E, K, S> pageSize(final int pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    
    @Override
    public void register(final Command command) {
        this.command = command;
        final ArgumentSet clickHandler = new ArgumentSet(new ExtraExecutor<Object, Object, Object>(this.repositoryAccessor, this::click, 1), new ExactStringArg("handleClick"), new Argument[] { this.repositoryAccessor.keyArgument(), new StringArg() }).hidden().preconditions(new HiddenCommandPrecondition());
        final ArgumentSet list = new ArgumentSet(new SimpleExecutor<Object>(this::showList), new ExactStringArg(this.name), new Argument[] { new PageArgument<Object, Object, Object>(this.repositoryAccessor).optional() });
        this.argumentSetConsumer.accept(clickHandler);
        this.argumentSetConsumer.accept(list);
        command.arguments(clickHandler, list);
    }
    
    private void click(final S sender, final E element, final ArgumentParser argumentParser) {
        final String field = argumentParser.get(2).toString();
        for (final ListField<E, S> listField : this.fields) {
            if (listField.name.equals(field)) {
                listField.onClick.accept(element, sender);
            }
        }
    }
    
    private void showList(final S sender, final ArgumentParser argumentParser) {
        final int page = argumentParser.isPresent(1) ? argumentParser.get(1).toInt() : 1;
        int skip = (page - 1) * this.pageSize;
        int limit = this.pageSize;
        int currentIndex = 0;
        final Collection<K> keys = this.repositoryAccessor.keys(sender);
        final ListContext listContext = new ListContext(this.command, page, (int)Math.ceil(keys.size() / (double)this.pageSize));
        final Component header = this.listDecorator.header.apply(listContext, sender);
        if (header != null) {
            sender.sendMessage(header);
        }
        for (final K key : keys) {
            ++currentIndex;
            if (skip > 0) {
                --skip;
            }
            else {
                if (limit == 0) {
                    break;
                }
                --limit;
                final E element = this.repositoryAccessor.keyToElement(sender, key);
                Component row = Component.empty();
                if (this.showIndex) {
                    row = row.append(this.listDecorator.indexField.apply(listContext, currentIndex, sender));
                }
                for (final ListField<E, S> field : this.fields) {
                    if (!field.shouldShow.apply(element, sender)) {
                        continue;
                    }
                    Component text = field.text.apply(element, sender);
                    final Component hover = (field.hover == null) ? null : field.hover.apply(element, sender);
                    final BiConsumer<E, S> onClick = field.onClick;
                    if (hover != null) {
                        text = text.hoverEvent((HoverEventSource<?>)HoverEvent.showText(hover));
                    }
                    if (onClick != null) {
                        final String commandStr = String.format("/%s handleClick %s %s", this.command.getFullCommandPath(this.command.getRootCommand().getName()), this.repositoryAccessor.keyToString(key), field.name);
                        text = text.clickEvent(ClickEvent.runCommand(commandStr));
                    }
                    if (!row.equals(Component.empty())) {
                        row = row.append(this.separator);
                    }
                    row = row.append(text);
                }
                sender.sendMessage(row);
            }
        }
        if (limit == this.pageSize) {
            final Component noElementsMessage = this.listDecorator.noElements.apply(listContext, sender);
            if (noElementsMessage != null) {
                sender.sendMessage(noElementsMessage);
            }
        }
        final Component footer = this.listDecorator.footer.apply(listContext, sender);
        if (footer != null) {
            sender.sendMessage(footer);
        }
    }
}
