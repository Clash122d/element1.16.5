// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public final class StandardParameters
{
    public static final ParserParameter<Number> RANGE_MIN;
    public static final ParserParameter<Number> RANGE_MAX;
    public static final ParserParameter<Boolean> GREEDY;
    @API(status = API.Status.STABLE)
    public static final ParserParameter<Boolean> FLAG_YIELDING;
    @API(status = API.Status.STABLE)
    public static final ParserParameter<Boolean> QUOTED;
    @API(status = API.Status.STABLE)
    public static final ParserParameter<Boolean> LIBERAL;
    
    private StandardParameters() {
    }
    
    private static <T> ParserParameter<T> create(final String key, final TypeToken<T> expectedType) {
        return new ParserParameter<T>(key, expectedType);
    }
    
    static {
        RANGE_MIN = create("min", (TypeToken<Number>)TypeToken.get((Class<T>)Number.class));
        RANGE_MAX = create("max", (TypeToken<Number>)TypeToken.get((Class<T>)Number.class));
        GREEDY = create("greedy", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
        FLAG_YIELDING = create("flag_yielding", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
        QUOTED = create("quoted", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
        LIBERAL = create("liberal", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
    }
}
