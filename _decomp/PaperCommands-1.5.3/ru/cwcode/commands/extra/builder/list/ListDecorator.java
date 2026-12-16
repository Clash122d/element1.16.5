// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.extra.builder.list;

import net.kyori.adventure.text.event.ClickEvent;
import ru.cwcode.commands.api.CommandsAPI;
import ru.cwcode.commands.extra.TriFunction;
import net.kyori.adventure.text.Component;
import java.util.function.BiFunction;
import ru.cwcode.commands.api.Sender;

public class ListDecorator<S extends Sender>
{
    BiFunction<ListContext, S, Component> header;
    TriFunction<ListContext, Integer, S, Component> indexField;
    BiFunction<ListContext, S, Component> noElements;
    BiFunction<ListContext, S, Component> footer;
    
    public ListDecorator() {
        this.header = (BiFunction<ListContext, S, Component>)((listContext, s) -> null);
        this.indexField = (TriFunction<ListContext, Integer, S, Component>)((listContext, index, s) -> Component.text("" + index, listContext.colorScheme().written(true)));
        this.noElements = (BiFunction<ListContext, S, Component>)((listContext, s) -> Component.text(CommandsAPI.l10n.get("extra.list.decorator.noElements", new Object[0]), listContext.colorScheme().accent(true)));
        this.footer = (BiFunction<ListContext, S, Component>)((listContext, s) -> Component.text(" <<< ").clickEvent(ClickEvent.runCommand(listContext.firstPageCommand())).append(Component.text("< ").clickEvent(ClickEvent.runCommand(listContext.prevPageCommand()))).append(Component.text(String.format("%s/%s ", listContext.page, listContext.pages)).clickEvent(ClickEvent.suggestCommand(listContext.fullCommandPath()))).append(Component.text("> ").clickEvent(ClickEvent.runCommand(listContext.nextPageCommand()))).append(Component.text(">>> ").clickEvent(ClickEvent.runCommand(listContext.lastPageCommand()))).color(listContext.colorScheme().accent(true)));
    }
    
    public ListDecorator<S> setHeader(final BiFunction<ListContext, S, Component> header) {
        this.header = header;
        return this;
    }
    
    public ListDecorator<S> setIndexField(final TriFunction<ListContext, Integer, S, Component> indexField) {
        this.indexField = indexField;
        return this;
    }
    
    public ListDecorator<S> setNoElements(final BiFunction<ListContext, S, Component> noElements) {
        this.noElements = noElements;
        return this;
    }
    
    public ListDecorator<S> setFooter(final BiFunction<ListContext, S, Component> footer) {
        this.footer = footer;
        return this;
    }
}
