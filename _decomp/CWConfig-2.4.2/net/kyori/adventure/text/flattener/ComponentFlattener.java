// 
// Decompiled by Procyon v0.6.0
// 

package net.kyori.adventure.text.flattener;

import java.util.function.Consumer;
import java.util.function.BiConsumer;
import java.util.function.Function;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.util.Buildable;

public interface ComponentFlattener extends Buildable<ComponentFlattener, Builder>
{
    default Builder builder() {
        return new ComponentFlattenerImpl.BuilderImpl();
    }
    
    default ComponentFlattener basic() {
        return ComponentFlattenerImpl.BASIC;
    }
    
    default ComponentFlattener textOnly() {
        return ComponentFlattenerImpl.TEXT_ONLY;
    }
    
    void flatten(final Component input, final FlattenerListener listener);
    
    public interface Builder extends Buildable.Builder<ComponentFlattener>
    {
         <T extends Component> Builder mapper(final Class<T> type, final Function<T, String> converter);
        
         <T extends Component> Builder complexMapper(final Class<T> type, final BiConsumer<T, Consumer<Component>> converter);
        
        Builder unknownMapper(final Function<Component, String> converter);
    }
}
