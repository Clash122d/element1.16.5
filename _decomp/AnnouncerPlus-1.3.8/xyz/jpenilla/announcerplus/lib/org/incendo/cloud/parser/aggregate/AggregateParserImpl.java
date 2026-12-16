// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.aggregate;

import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.component.CommandComponent;
import java.util.List;

final class AggregateParserImpl<C, O> implements AggregateParser<C, O>
{
    private final List<CommandComponent<C>> components;
    private final TypeToken<O> valueType;
    private final AggregateResultMapper<C, O> mapper;
    
    AggregateParserImpl(final List<CommandComponent<C>> components, final TypeToken<O> valueType, final AggregateResultMapper<C, O> mapper) {
        this.components = components;
        this.valueType = valueType;
        this.mapper = mapper;
    }
    
    @Override
    public List<CommandComponent<C>> components() {
        return Collections.unmodifiableList((List<? extends CommandComponent<C>>)this.components);
    }
    
    @Override
    public AggregateResultMapper<C, O> mapper() {
        return this.mapper;
    }
    
    @Override
    public TypeToken<O> valueType() {
        return this.valueType;
    }
}
