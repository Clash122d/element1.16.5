// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.options;

import ru.elementcraft.commons.__libraries__.org.redisson.client.codec.Codec;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriter;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapWriterAsync;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.WriteMode;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoader;
import ru.elementcraft.commons.__libraries__.org.redisson.api.map.MapLoaderAsync;

public final class MapParams<K, V> extends BaseMapOptions<MapOptions<K, V>, K, V> implements MapOptions<K, V>
{
    private final String name;
    
    MapParams(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
}
