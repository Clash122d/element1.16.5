// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public interface CaptionRegistry<C>
{
    String caption(final Caption caption, final C sender);
    
    CaptionRegistry<C> registerProvider(final CaptionProvider<C> provider);
    
    default <C> CaptionRegistry<C> captionRegistry() {
        return new CaptionRegistryImpl<C>();
    }
}
