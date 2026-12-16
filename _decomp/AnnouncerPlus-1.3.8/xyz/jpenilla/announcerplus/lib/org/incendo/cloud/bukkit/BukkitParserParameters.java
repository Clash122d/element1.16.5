// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameter;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "1.7.0")
public final class BukkitParserParameters
{
    @API(status = API.Status.STABLE, since = "1.8.0")
    public static final ParserParameter<Boolean> ALLOW_EMPTY_SELECTOR_RESULT;
    public static final ParserParameter<Boolean> REQUIRE_EXPLICIT_NAMESPACE;
    public static final ParserParameter<String> DEFAULT_NAMESPACE;
    
    private BukkitParserParameters() {
    }
    
    private static <T> ParserParameter<T> create(final String key, final TypeToken<T> expectedType) {
        return new ParserParameter<T>(key, expectedType);
    }
    
    static {
        ALLOW_EMPTY_SELECTOR_RESULT = create("allow_empty_selector_result", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
        REQUIRE_EXPLICIT_NAMESPACE = create("require_explicit_namespace", (TypeToken<Boolean>)TypeToken.get((Class<T>)Boolean.class));
        DEFAULT_NAMESPACE = create("default_namespace", (TypeToken<String>)TypeToken.get((Class<T>)String.class));
    }
}
