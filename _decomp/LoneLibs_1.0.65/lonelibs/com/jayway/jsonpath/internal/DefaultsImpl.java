// 
// Decompiled by Procyon v0.6.0
// 

package lonelibs.com.jayway.jsonpath.internal;

import lonelibs.com.jayway.jsonpath.spi.mapper.JsonSmartMappingProvider;
import java.util.EnumSet;
import lonelibs.com.jayway.jsonpath.Option;
import java.util.Set;
import lonelibs.com.jayway.jsonpath.spi.json.JsonSmartJsonProvider;
import lonelibs.com.jayway.jsonpath.spi.json.JsonProvider;
import lonelibs.com.jayway.jsonpath.spi.mapper.MappingProvider;
import lonelibs.com.jayway.jsonpath.Configuration;

public final class DefaultsImpl implements Configuration.Defaults
{
    public static final DefaultsImpl INSTANCE;
    private final MappingProvider mappingProvider;
    
    @Override
    public JsonProvider jsonProvider() {
        return new JsonSmartJsonProvider();
    }
    
    @Override
    public Set<Option> options() {
        return EnumSet.noneOf(Option.class);
    }
    
    @Override
    public MappingProvider mappingProvider() {
        return this.mappingProvider;
    }
    
    private DefaultsImpl() {
        this.mappingProvider = new JsonSmartMappingProvider();
    }
    
    static {
        INSTANCE = new DefaultsImpl();
    }
}
