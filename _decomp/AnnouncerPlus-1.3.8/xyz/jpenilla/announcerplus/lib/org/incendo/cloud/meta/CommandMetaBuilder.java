// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.meta;

import java.util.HashMap;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.key.CloudKey;
import java.util.Map;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE)
public class CommandMetaBuilder
{
    private final Map<CloudKey<?>, Object> map;
    
    CommandMetaBuilder() {
        this.map = new HashMap<CloudKey<?>, Object>();
    }
    
    public CommandMetaBuilder with(final CommandMeta commandMeta) {
        this.map.putAll(commandMeta.all());
        return this;
    }
    
    public <V> CommandMetaBuilder with(final CloudKey<V> key, final V value) {
        this.map.put(key, value);
        return this;
    }
    
    public CommandMeta build() {
        return new SimpleCommandMeta(this.map);
    }
}
