// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.oauth;

final class Parameter implements Comparable<Parameter>
{
    final String key;
    final String value;
    
    public Parameter(final String key, final String value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public int compareTo(final Parameter other) {
        final int keyDiff = this.key.compareTo(other.key);
        return (keyDiff == 0) ? this.value.compareTo(other.value) : keyDiff;
    }
    
    @Override
    public String toString() {
        return this.key + "=" + this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final Parameter parameter = (Parameter)o;
        return this.key.equals(parameter.key) && this.value.equals(parameter.value);
    }
    
    @Override
    public int hashCode() {
        int result = this.key.hashCode();
        result = 31 * result + this.value.hashCode();
        return result;
    }
}
