// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public interface BrigadierMappings<C, S>
{
    default <C, S> BrigadierMappings<C, S> create() {
        return new BrigadierMappingsImpl<C, S>();
    }
    
     <T, K extends ArgumentParser<C, T>> BrigadierMapping<C, K, S> mapping(final Class<K> parserType);
    
    default <T, K extends ArgumentParser<C, T>> void registerMapping(final Class<K> parserType, final BrigadierMapping<?, K, S> mapping) {
        this.registerMappingUnsafe(parserType, mapping);
    }
    
     <K extends ArgumentParser<C, ?>> void registerMappingUnsafe(final Class<K> parserType, final BrigadierMapping<?, ?, S> mapping);
}
