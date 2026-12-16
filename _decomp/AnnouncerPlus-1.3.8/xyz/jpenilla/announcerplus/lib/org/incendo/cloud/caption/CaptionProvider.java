// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import java.util.function.Function;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CaptionProvider<C>
{
    default <C> ImmutableConstantCaptionProvider.Builder<C> constantProvider() {
        return ImmutableConstantCaptionProvider.builder();
    }
    
    default <C> CaptionProvider<C> constantProvider(final Caption caption, final String value) {
        return (CaptionProvider<C>)constantProvider().putCaption(caption, value).build();
    }
    
    default <C> CaptionProvider<C> forCaption(final Caption caption, final Function<C, String> provider) {
        return (key, recipient) -> {
            if (key.equals(caption)) {
                return (String)provider.apply(recipient);
            }
            else {
                return null;
            }
        };
    }
    
    String provide(final Caption caption, final C recipient);
}
