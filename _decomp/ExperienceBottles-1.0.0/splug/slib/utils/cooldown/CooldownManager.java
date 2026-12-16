// 
// Decompiled by Procyon v0.6.0
// 

package splug.slib.utils.cooldown;

import lombok.Generated;
import java.util.HashMap;

public class CooldownManager<T>
{
    private final HashMap<T, Long> cooldownMap;
    private final long cooldown;
    
    public CooldownManager(final int seconds) {
        this.cooldownMap = new HashMap<T, Long>();
        this.cooldown = seconds * 1000L;
    }
    
    public int cooldown(final T key) {
        if (this.cooldownMap.containsKey(key)) {
            final long delay = this.cooldownMap.get(key) - System.currentTimeMillis();
            if (delay < this.cooldown) {
                return (int)delay / 1000;
            }
        }
        this.cooldownMap.put(key, System.currentTimeMillis());
        return 0;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof CooldownManager)) {
            return false;
        }
        final CooldownManager<?> other = (CooldownManager<?>)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.cooldown != other.cooldown) {
            return false;
        }
        final Object this$cooldownMap = this.cooldownMap;
        final Object other$cooldownMap = other.cooldownMap;
        if (this$cooldownMap == null) {
            if (other$cooldownMap == null) {
                return true;
            }
        }
        else if (this$cooldownMap.equals(other$cooldownMap)) {
            return true;
        }
        return false;
    }
    
    @Generated
    protected boolean canEqual(final Object other) {
        return other instanceof CooldownManager;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final long $cooldown = this.cooldown;
        result = result * 59 + (int)($cooldown >>> 32 ^ $cooldown);
        final Object $cooldownMap = this.cooldownMap;
        result = result * 59 + (($cooldownMap == null) ? 43 : $cooldownMap.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "CooldownManager(cooldownMap=" + String.valueOf(this.cooldownMap) + ", cooldown=" + this.cooldown;
    }
}
