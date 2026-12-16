// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class Param
{
    private final String name;
    private final String value;
    
    public Param(final String name, final String value) {
        this.name = name;
        this.value = value;
    }
    
    public static List<Param> map2ParamList(final Map<String, List<String>> map) {
        if (map == null) {
            return null;
        }
        final List<Param> params = new ArrayList<Param>(map.size());
        for (final Map.Entry<String, List<String>> entries : map.entrySet()) {
            final String name = entries.getKey();
            for (final String value : entries.getValue()) {
                params.add(new Param(name, value));
            }
        }
        return params;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getValue() {
        return this.value;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = 31 * result + ((this.name == null) ? 0 : this.name.hashCode());
        result = 31 * result + ((this.value == null) ? 0 : this.value.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Param)) {
            return false;
        }
        final Param other = (Param)obj;
        if (this.name == null) {
            if (other.name != null) {
                return false;
            }
        }
        else if (!this.name.equals(other.name)) {
            return false;
        }
        if (this.value == null) {
            if (other.value != null) {
                return false;
            }
        }
        else if (!this.value.equals(other.value)) {
            return false;
        }
        return true;
    }
}
