// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.parser.selector;

import java.util.concurrent.CompletableFuture;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandInput;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.context.CommandContext;
import java.util.Collections;
import org.bukkit.entity.Entity;
import java.util.Collection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data.MultipleEntitySelector;

public final class MultipleEntitySelectorParser<C> extends SelectorUtils.EntitySelectorParser<C, MultipleEntitySelector>
{
    private final boolean allowEmpty;
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, MultipleEntitySelector> multipleEntitySelectorParser() {
        return multipleEntitySelectorParser(true);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> ParserDescriptor<C, MultipleEntitySelector> multipleEntitySelectorParser(final boolean allowEmpty) {
        return ParserDescriptor.of((ArgumentParser<C, MultipleEntitySelector>)new MultipleEntitySelectorParser(allowEmpty), MultipleEntitySelector.class);
    }
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static <C> CommandComponent.Builder<C, MultipleEntitySelector> multipleEntitySelectorComponent() {
        return CommandComponent.builder().parser(multipleEntitySelectorParser());
    }
    
    @API(status = API.Status.STABLE, since = "1.8.0")
    public MultipleEntitySelectorParser(final boolean allowEmpty) {
        super(false);
        this.allowEmpty = allowEmpty;
    }
    
    public MultipleEntitySelectorParser() {
        this(true);
    }
    
    @API(status = API.Status.INTERNAL, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
    @Override
    public MultipleEntitySelector mapResult(final String input, final SelectorUtils.EntitySelectorWrapper wrapper) {
        final List<Entity> entities = wrapper.entities();
        if (entities.isEmpty() && !this.allowEmpty) {
            new Thrower(MultipleEntitySelectorParser.NO_ENTITIES_EXCEPTION_TYPE.get()).throwIt();
        }
        return new MultipleEntitySelector() {
            @Override
            public String inputString() {
                return input;
            }
            
            @Override
            public Collection<Entity> values() {
                return Collections.unmodifiableCollection((Collection<? extends Entity>)entities);
            }
        };
    }
}
