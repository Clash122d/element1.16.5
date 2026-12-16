// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bean;

import java.util.Collection;
import java.util.Arrays;
import org.immutables.value.Value;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
@Value.Immutable
public interface CommandProperties
{
    default CommandProperties of(final String name, final String... aliases) {
        return CommandPropertiesImpl.of(name, Arrays.asList(aliases));
    }
    
    default CommandProperties commandProperties(final String name, final String... aliases) {
        return of(name, aliases);
    }
    
    String name();
    
    Collection<String> aliases();
}
