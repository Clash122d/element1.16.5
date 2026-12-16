// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras.annotation.specifier;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import java.util.function.Function;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;
import org.apiguardian.api.API;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@API(status = API.Status.STABLE, since = "2.0.0")
public @interface Decoder {
    @API(status = API.Status.STABLE, since = "2.0.0")
    Class<? extends Provider> value();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public interface Provider
    {
        @API(status = API.Status.STABLE, since = "2.0.0")
        Function<String, ? extends Component> decoder(final TypeToken<?> parsedType);
    }
    
    @Documented
    @Target({ ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    @API(status = API.Status.STABLE, since = "2.0.0")
    public @interface Json {
        @API(status = API.Status.STABLE, since = "2.0.0")
        boolean downsampleColors() default false;
    }
    
    @Documented
    @Target({ ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    @API(status = API.Status.STABLE, since = "2.0.0")
    public @interface Legacy {
        @API(status = API.Status.STABLE, since = "2.0.0")
        char value() default '&';
    }
    
    @Documented
    @Target({ ElementType.PARAMETER })
    @Retention(RetentionPolicy.RUNTIME)
    @API(status = API.Status.STABLE, since = "2.0.0")
    public @interface MiniMessage {
    }
}
