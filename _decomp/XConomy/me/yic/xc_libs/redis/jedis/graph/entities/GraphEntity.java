// 
// Decompiled by Procyon v0.6.0
// 

package me.yic.xc_libs.redis.jedis.graph.entities;

import java.util.Objects;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;

public abstract class GraphEntity
{
    protected long id;
    protected final Map<String, Property<?>> propertyMap;
    
    public GraphEntity() {
        this.propertyMap = new HashMap<String, Property<?>>();
    }
    
    public GraphEntity(final int propertiesCapacity) {
        this.propertyMap = new HashMap<String, Property<?>>(propertiesCapacity);
    }
    
    public long getId() {
        return this.id;
    }
    
    public void setId(final long id) {
        this.id = id;
    }
    
    public void addProperty(final String name, final Object value) {
        this.addProperty(new Property(name, (T)value));
    }
    
    public Set<String> getEntityPropertyNames() {
        return this.propertyMap.keySet();
    }
    
    public void addProperty(final Property property) {
        this.propertyMap.put(property.getName(), property);
    }
    
    public int getNumberOfProperties() {
        return this.propertyMap.size();
    }
    
    public Property getProperty(final String propertyName) {
        return this.propertyMap.get(propertyName);
    }
    
    public void removeProperty(final String name) {
        this.propertyMap.remove(name);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GraphEntity)) {
            return false;
        }
        final GraphEntity that = (GraphEntity)o;
        return this.id == that.id && Objects.equals(this.propertyMap, that.propertyMap);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.propertyMap);
    }
    
    @Override
    public abstract String toString();
}
