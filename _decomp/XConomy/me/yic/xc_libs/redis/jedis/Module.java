// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis;

public class Module
{
    private final String name;
    private final int version;
    
    public Module(final String name, final int version) {
        this.name = name;
        this.version = version;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getVersion() {
        return this.version;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == null) {
            return false;
        }
        if (o == this) {
            return true;
        }
        if (!(o instanceof Module)) {
            return false;
        }
        final Module module = (Module)o;
        if (this.version != module.version) {
            return false;
        }
        if (this.name != null) {
            if (!this.name.equals(module.name)) {
                return false;
            }
        }
        else if (module.name != null) {
            return false;
        }
        return true;
        b = false;
        return b;
    }
    
    @Override
    public int hashCode() {
        int result = (this.name != null) ? this.name.hashCode() : 0;
        result = 31 * result + this.version;
        return result;
    }
}
