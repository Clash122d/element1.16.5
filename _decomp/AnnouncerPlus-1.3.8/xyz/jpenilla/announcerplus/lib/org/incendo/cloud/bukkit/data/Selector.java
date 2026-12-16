// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.bukkit.data;

import java.util.Collections;
import java.util.Collection;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, since = "2.0.0")
public interface Selector<V>
{
    String inputString();
    
    Collection<V> values();
    
    @API(status = API.Status.STABLE, since = "2.0.0")
    public interface Single<V> extends Selector<V>
    {
        default Collection<V> values() {
            return (Collection<V>)Collections.singletonList(this.single());
        }
        
        V single();
    }
}
