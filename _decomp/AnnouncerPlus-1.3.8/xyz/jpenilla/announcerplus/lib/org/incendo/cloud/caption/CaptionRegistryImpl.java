// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import java.util.Iterator;
import java.util.LinkedList;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class CaptionRegistryImpl<C> implements CaptionRegistry<C>
{
    private final LinkedList<CaptionProvider<C>> providers;
    
    CaptionRegistryImpl() {
        this.providers = new LinkedList<CaptionProvider<C>>();
    }
    
    @Override
    public String caption(final Caption caption, final C sender) {
        for (final CaptionProvider<C> provider : this.providers) {
            final String result = provider.provide(caption, sender);
            if (result != null) {
                return result;
            }
        }
        throw new IllegalArgumentException(String.format("There is no caption stored with key '%s'", caption));
    }
    
    @Override
    public CaptionRegistry<C> registerProvider(final CaptionProvider<C> provider) {
        this.providers.addFirst(provider);
        return this;
    }
}
