// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserDescriptor;
import java.util.Collection;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class AggregateParserBuilder<C>
{
    private final List<CommandComponent<C>> components;
    
    AggregateParserBuilder(final List<? extends CommandComponent<C>> components) {
        this.components = Collections.unmodifiableList(components);
    }
    
    AggregateParserBuilder() {
        this.components = Collections.emptyList();
    }
    
    public final <O> MappedAggregateParserBuilder<C, O> withMapper(final TypeToken<O> valueType, final AggregateResultMapper<C, O> mapper) {
        return new MappedAggregateParserBuilder<C, O>(this.components(), valueType, mapper);
    }
    
    public final <O> MappedAggregateParserBuilder<C, O> withMapper(final Class<O> valueType, final AggregateResultMapper<C, O> mapper) {
        return new MappedAggregateParserBuilder<C, O>(this.components(), TypeToken.get(valueType), mapper);
    }
    
    public final <O> MappedAggregateParserBuilder<C, O> withDirectMapper(final Class<O> valueType, final AggregateResultMapper.DirectSuccessMapper<C, O> mapper) {
        return new MappedAggregateParserBuilder<C, O>(this.components(), TypeToken.get(valueType), mapper);
    }
    
    public final <O> MappedAggregateParserBuilder<C, O> withDirectMapper(final TypeToken<O> valueType, final AggregateResultMapper.DirectSuccessMapper<C, O> mapper) {
        return new MappedAggregateParserBuilder<C, O>(this.components(), valueType, mapper);
    }
    
    public AggregateParserBuilder<C> withComponent(final CommandComponent<C> component) {
        final List<CommandComponent<C>> components = new ArrayList<CommandComponent<C>>(this.components());
        components.add(component);
        return new AggregateParserBuilder<C>(components);
    }
    
    public <T> AggregateParserBuilder<C> withComponent(final String name, final ParserDescriptor<C, T> parserDescriptor) {
        return this.withComponent((CommandComponent<C>)CommandComponent.builder().name(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).build());
    }
    
    public <T> AggregateParserBuilder<C> withComponent(final String name, final ParserDescriptor<C, T> parserDescriptor, final SuggestionProvider<C> suggestionProvider) {
        return this.withComponent((CommandComponent<C>)CommandComponent.builder().name(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).suggestionProvider((SuggestionProvider<? super Object>)suggestionProvider).build());
    }
    
    public <T> AggregateParserBuilder<C> withComponent(final CloudKey<T> name, final ParserDescriptor<C, T> parserDescriptor) {
        return this.withComponent((CommandComponent<C>)CommandComponent.builder().key(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).build());
    }
    
    public <T> AggregateParserBuilder<C> withComponent(final CloudKey<T> name, final ParserDescriptor<C, T> parserDescriptor, final SuggestionProvider<C> suggestionProvider) {
        return this.withComponent((CommandComponent<C>)CommandComponent.builder().key(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).suggestionProvider((SuggestionProvider<? super Object>)suggestionProvider).build());
    }
    
    final List<CommandComponent<C>> components() {
        return this.components;
    }
    
    public static final class MappedAggregateParserBuilder<C, O> extends AggregateParserBuilder<C>
    {
        private final AggregateResultMapper<C, O> mapper;
        private final TypeToken<O> valueType;
        
        MappedAggregateParserBuilder(final List<CommandComponent<C>> components, final TypeToken<O> valueType, final AggregateResultMapper<C, O> mapper) {
            super((List<? extends CommandComponent<Object>>)components);
            this.valueType = valueType;
            this.mapper = mapper;
        }
        
        @Override
        public MappedAggregateParserBuilder<C, O> withComponent(final CommandComponent<C> component) {
            final List<CommandComponent<C>> components = new ArrayList<CommandComponent<C>>(this.components());
            components.add(component);
            return new MappedAggregateParserBuilder<C, O>(components, this.valueType, this.mapper);
        }
        
        @Override
        public <T> MappedAggregateParserBuilder<C, O> withComponent(final String name, final ParserDescriptor<C, T> parserDescriptor) {
            return this.withComponent((CommandComponent<C>)CommandComponent.builder().name(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).build());
        }
        
        @Override
        public <T> MappedAggregateParserBuilder<C, O> withComponent(final String name, final ParserDescriptor<C, T> parserDescriptor, final SuggestionProvider<C> suggestionProvider) {
            return this.withComponent((CommandComponent<C>)CommandComponent.builder().name(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).suggestionProvider((SuggestionProvider<? super Object>)suggestionProvider).build());
        }
        
        @Override
        public <T> MappedAggregateParserBuilder<C, O> withComponent(final CloudKey<T> name, final ParserDescriptor<C, T> parserDescriptor) {
            return this.withComponent((CommandComponent<C>)CommandComponent.builder().key(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).build());
        }
        
        @Override
        public <T> MappedAggregateParserBuilder<C, O> withComponent(final CloudKey<T> name, final ParserDescriptor<C, T> parserDescriptor, final SuggestionProvider<C> suggestionProvider) {
            return this.withComponent((CommandComponent<C>)CommandComponent.builder().key(name).parser((ParserDescriptor<? super Object, T>)parserDescriptor).suggestionProvider((SuggestionProvider<? super Object>)suggestionProvider).build());
        }
        
        public AggregateParser<C, O> build() {
            return new AggregateParserImpl<C, O>(this.components(), this.valueType, this.mapper);
        }
    }
}
