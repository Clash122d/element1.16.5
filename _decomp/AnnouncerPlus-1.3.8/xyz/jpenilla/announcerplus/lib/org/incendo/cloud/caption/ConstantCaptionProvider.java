// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import java.util.Map;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public abstract class ConstantCaptionProvider<C> implements CaptionProvider<C>
{
    public abstract Map<Caption, String> captions();
    
    @Override
    public final String provide(final Caption caption, final C recipient) {
        return this.captions().get(caption);
    }
}
