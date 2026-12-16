// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector;

import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import org.bukkit.entity.Entity;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.SingleEntitySelector;

public final class SingleEntitySelectorParser<C> extends SelectorUtils.EntitySelectorParser<C, SingleEntitySelector>
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, SingleEntitySelector> singleEntitySelectorParser() {
        return ParserDescriptor.of((ArgumentParser<C, SingleEntitySelector>)new SingleEntitySelectorParser(), SingleEntitySelector.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, SingleEntitySelector> singleEntitySelectorComponent() {
        return CommandComponent.builder().parser(singleEntitySelectorParser());
    }
    
    public SingleEntitySelectorParser() {
        super(true);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    @Override
    public SingleEntitySelector mapResult(final String input, final SelectorUtils.EntitySelectorWrapper wrapper) {
        final Entity entity = wrapper.singleEntity();
        return new SingleEntitySelector() {
            @Override
            public Entity single() {
                return entity;
            }
            
            @Override
            public String inputString() {
                return input;
            }
        };
    }
}
