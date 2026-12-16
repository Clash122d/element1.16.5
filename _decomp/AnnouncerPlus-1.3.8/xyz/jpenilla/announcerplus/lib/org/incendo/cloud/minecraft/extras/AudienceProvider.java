// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;
import java.util.function.Function;

@FunctionalInterface
public interface AudienceProvider<C> extends Function<C, Audience>
{
    Audience apply(final C sender);
    
    default <C extends Audience> AudienceProvider<C> nativeAudience() {
        return (AudienceProvider<C>)NativeAudienceProvider.INSTANCE;
    }
}
