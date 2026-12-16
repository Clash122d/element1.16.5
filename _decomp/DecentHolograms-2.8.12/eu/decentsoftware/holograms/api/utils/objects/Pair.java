// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api.utils.objects;

import lombok.Generated;

public class Pair<K, V>
{
    private K key;
    private V value;
    
    @Generated
    public K getKey() {
        return this.key;
    }
    
    @Generated
    public V getValue() {
        return this.value;
    }
    
    @Generated
    public void setKey(final K key) {
        this.key = key;
    }
    
    @Generated
    public void setValue(final V value) {
        this.value = value;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Pair)) {
            return false;
        }
        final Pair<?, ?> other = (Pair<?, ?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        final Object this$key = this.getKey();
        final Object other$key = other.getKey();
        Label_0065: {
            if (this$key == null) {
                if (other$key == null) {
                    break Label_0065;
                }
            }
            else if (this$key.equals(other$key)) {
                break Label_0065;
            }
            return false;
        }
        final Object this$value = this.getValue();
        final Object other$value = other.getValue();
        if (this$value == null) {
            if (other$value == null) {
                return true;
            }
        }
        else if (this$value.equals(other$value)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof Pair;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $key = this.getKey();
        result = result * 59 + (($key == null) ? 43 : $key.hashCode());
        final Object $value = this.getValue();
        result = result * 59 + (($value == null) ? 43 : $value.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "Pair(key=" + this.getKey() + ", value=" + this.getValue() + ")";
    }
    
    @Generated
    public Pair(final K key, final V value) {
        this.key = key;
        this.value = value;
    }
}
