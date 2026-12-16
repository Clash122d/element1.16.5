// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import java.util.AbstractMap;
import me.yic.xc_libs.redis.jedis.util.SafeEncoder;
import me.yic.xc_libs.redis.jedis.util.KeyValue;

@Deprecated
public class KeyedListElement extends KeyValue<String, String>
{
    public KeyedListElement(final byte[] key, final byte[] element) {
        this(SafeEncoder.encode(key), SafeEncoder.encode(element));
    }
    
    public KeyedListElement(final String key, final String element) {
        super(key, element);
    }
    
    @Deprecated
    public String getElement() {
        return ((AbstractMap.SimpleImmutableEntry<K, String>)this).getValue();
    }
}
