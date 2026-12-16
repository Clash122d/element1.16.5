// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import java.util.HashMap;
import java.util.Map;

final class BrigadierMappingsImpl<C, S> implements BrigadierMappings<C, S>
{
    private final Map<Class<?>, BrigadierMapping<?, ?, S>> mappers;
    
    BrigadierMappingsImpl() {
        this.mappers = new HashMap<Class<?>, BrigadierMapping<?, ?, S>>();
    }
    
    @Override
    public <T, K extends ArgumentParser<C, T>> BrigadierMapping<C, K, S> mapping(final Class<K> parserType) {
        final BrigadierMapping<?, ?, S> mapper = this.mappers.get(parserType);
        if (mapper == null) {
            return null;
        }
        return (BrigadierMapping<C, K, S>)mapper;
    }
    
    @Override
    public <K extends ArgumentParser<C, ?>> void registerMappingUnsafe(final Class<K> parserType, final BrigadierMapping<?, ?, S> mapping) {
        this.mappers.put(parserType, mapping);
    }
}
