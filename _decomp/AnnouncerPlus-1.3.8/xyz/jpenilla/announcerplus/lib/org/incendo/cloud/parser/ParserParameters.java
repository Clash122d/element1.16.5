// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class ParserParameters
{
    private final Map<ParserParameter<?>, Object> internalMap;
    
    public ParserParameters() {
        this.internalMap = new HashMap<ParserParameter<?>, Object>();
    }
    
    public static ParserParameters empty() {
        return new ParserParameters();
    }
    
    public static <T> ParserParameters single(final ParserParameter<T> parameter, final T value) {
        final ParserParameters parameters = new ParserParameters();
        parameters.store(parameter, value);
        return parameters;
    }
    
    public <T> boolean has(final ParserParameter<T> parameter) {
        return this.internalMap.containsKey(parameter);
    }
    
    public <T> void store(final ParserParameter<T> parameter, final T value) {
        this.internalMap.put(parameter, value);
    }
    
    public <T> T get(final ParserParameter<T> parameter, final T defaultValue) {
        return (T)this.internalMap.getOrDefault(parameter, defaultValue);
    }
    
    public void merge(final ParserParameters other) {
        this.internalMap.putAll(other.internalMap);
    }
    
    public Map<ParserParameter<?>, Object> parameters() {
        return Collections.unmodifiableMap((Map<? extends ParserParameter<?>, ?>)this.internalMap);
    }
}
