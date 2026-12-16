// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.minecraft.extras;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience.Audience;

final class NativeAudienceProvider<C extends Audience> implements AudienceProvider<C>
{
    static final NativeAudienceProvider<?> INSTANCE;
    
    private NativeAudienceProvider() {
    }
    
    @Override
    public Audience apply(final C sender) {
        return sender;
    }
    
    static {
        INSTANCE = new NativeAudienceProvider<Object>();
    }
}
