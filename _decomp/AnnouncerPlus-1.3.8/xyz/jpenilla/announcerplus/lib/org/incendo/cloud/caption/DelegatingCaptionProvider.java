// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

public abstract class DelegatingCaptionProvider<C> implements CaptionProvider<C>
{
    public abstract CaptionProvider<C> delegate();
    
    @Override
    public final String provide(final Caption caption, final C recipient) {
        return this.delegate().provide(caption, recipient);
    }
}
