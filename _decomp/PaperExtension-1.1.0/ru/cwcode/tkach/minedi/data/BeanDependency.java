// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.data;

public class BeanDependency
{
    Class<?> clazz;
    boolean startupRequired;
    
    public BeanDependency(final Class<?> clazz, final boolean startupRequired) {
        this.clazz = clazz;
        this.startupRequired = startupRequired;
    }
    
    public Class<?> getClazz() {
        return this.clazz;
    }
    
    public boolean isStartupRequired() {
        return this.startupRequired;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof BeanDependency)) {
            return false;
        }
        final BeanDependency other = (BeanDependency)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.isStartupRequired() != other.isStartupRequired()) {
            return false;
        }
        final Object this$clazz = this.getClazz();
        final Object other$clazz = other.getClazz();
        if (this$clazz == null) {
            if (other$clazz == null) {
                return true;
            }
        }
        else if (this$clazz.equals(other$clazz)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof BeanDependency;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + (this.isStartupRequired() ? 79 : 97);
        final Object $clazz = this.getClazz();
        result = result * 59 + (($clazz == null) ? 43 : $clazz.hashCode());
        return result;
    }
}
