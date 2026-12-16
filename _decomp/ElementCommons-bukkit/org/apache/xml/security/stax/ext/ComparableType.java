// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.ext;

public abstract class ComparableType<T extends ComparableType> implements Comparable<T>
{
    private String name;
    
    public ComparableType(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    @Override
    public String toString() {
        return this.name;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (this.getClass().isAssignableFrom(obj.getClass())) {
            final T other = (T)obj;
            if (this.getName().equals(other.getName())) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.name.hashCode();
    }
    
    @Override
    public int compareTo(final T o) {
        return this.getName().compareTo(o.getName());
    }
}
