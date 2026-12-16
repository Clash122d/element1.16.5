// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.tuple;

import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import java.util.HashSet;
import java.util.Set;

@Deprecated(since = "6.2")
public class DynamicMapInstantiator implements Instantiator
{
    public static final String KEY = "$type$";
    private final String roleName;
    private final Set<String> isInstanceEntityNames;
    
    public DynamicMapInstantiator() {
        this.isInstanceEntityNames = new HashSet<String>();
        this.roleName = null;
    }
    
    public DynamicMapInstantiator(final PersistentClass mappingInfo) {
        this.isInstanceEntityNames = new HashSet<String>();
        this.roleName = mappingInfo.getEntityName();
        this.isInstanceEntityNames.add(this.roleName);
        if (mappingInfo.hasSubclasses()) {
            for (final PersistentClass subclassInfo : mappingInfo.getSubclassClosure()) {
                this.isInstanceEntityNames.add(subclassInfo.getEntityName());
            }
        }
    }
    
    @Override
    public final Object instantiate(final Object id) {
        return this.instantiate();
    }
    
    @Override
    public final Object instantiate() {
        final Map map = this.generateMap();
        if (this.roleName != null) {
            map.put("$type$", this.roleName);
        }
        return map;
    }
    
    @Override
    public final boolean isInstance(final Object object) {
        if (!(object instanceof Map)) {
            return false;
        }
        if (this.roleName == null) {
            return true;
        }
        final String type = ((Map)object).get("$type$");
        return type == null || this.isInstanceEntityNames.contains(type);
    }
    
    protected Map generateMap() {
        return new HashMap();
    }
}
