// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ParserParameter;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "2.0.0")
public final class MinecraftExtrasParserParameters
{
    @API(status = API.Status.STABLE, since = "2.0.0")
    public static final ParserParameter<Function<String, ? extends Component>> COMPONENT_DECODER;
    
    private MinecraftExtrasParserParameters() {
    }
    
    private static <T> ParserParameter<T> create(final String key, final TypeToken<T> expectedType) {
        return new ParserParameter<T>(key, expectedType);
    }
    
    static {
        COMPONENT_DECODER = create("component_decoder", (TypeToken<Function<String, ? extends Component>>)new TypeToken<Function<String, ? extends Component>>() {});
    }
}
