// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.mapping;

import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import java.io.Serializable;

public class MetaAttribute implements Serializable
{
    private final String name;
    private final List<String> values;
    
    public MetaAttribute(final String name) {
        this.values = new ArrayList<String>();
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getValues() {
        return Collections.unmodifiableList((List<? extends String>)this.values);
    }
    
    public void addValue(final String value) {
        this.values.add(value);
    }
    
    public String getValue() {
        if (this.values.size() != 1) {
            throw new IllegalStateException("no unique value");
        }
        return this.values.get(0);
    }
    
    public boolean isMultiValued() {
        return this.values.size() > 1;
    }
    
    @Override
    public String toString() {
        return "[" + this.name + "=" + this.values;
    }
}
