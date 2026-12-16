// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.caption;

import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CaptionVariable
{
    default CaptionVariable of(final String key, final String value) {
        return CaptionVariableImpl.of(key, value);
    }
    
    String key();
    
    String value();
}
