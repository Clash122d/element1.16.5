// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.resps;

import me.yic.xc_libs.redis.jedis.util.SafeEncoder;

public class KeyedZSetElement extends Tuple
{
    private final String key;
    
    public KeyedZSetElement(final byte[] key, final byte[] element, final Double score) {
        super(element, score);
        this.key = SafeEncoder.encode(key);
    }
    
    public KeyedZSetElement(final String key, final String element, final Double score) {
        super(element, score);
        this.key = key;
    }
    
    public String getKey() {
        return this.key;
    }
    
    @Override
    public boolean equals(final Object o) {
        return this == o || (o instanceof KeyedZSetElement && this.key.equals(((KeyedZSetElement)o).key) && super.equals(o));
    }
    
    @Override
    public int hashCode() {
        return 31 * this.key.hashCode() + super.hashCode();
    }
    
    @Override
    public String toString() {
        return "KeyedZSetElement{key=" + this.key + ", element='" + this.getElement() + "', score=" + this.getScore() + "} ";
    }
}
