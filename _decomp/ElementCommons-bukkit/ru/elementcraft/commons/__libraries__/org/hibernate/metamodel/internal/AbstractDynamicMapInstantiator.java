// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import java.util.HashMap;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.Instantiator;

public abstract class AbstractDynamicMapInstantiator implements Instantiator
{
    public static final String TYPE_KEY = "$type$";
    private final String roleName;
    
    public AbstractDynamicMapInstantiator(final String roleName) {
        if (roleName == null) {
            throw new IllegalArgumentException("`roleName` passed to dynamic-map instantiator cannot be null");
        }
        this.roleName = roleName;
    }
    
    public String getRoleName() {
        return this.roleName;
    }
    
    @Override
    public boolean isInstance(final Object object, final SessionFactoryImplementor sessionFactory) {
        if (object instanceof Map) {
            final String type = ((Map)object).get("$type$");
            return this.isSameRole(type);
        }
        return false;
    }
    
    protected boolean isSameRole(final String type) {
        return this.roleName.equals(type);
    }
    
    @Override
    public boolean isSameClass(final Object object, final SessionFactoryImplementor sessionFactory) {
        return this.isInstance(object, sessionFactory);
    }
    
    protected Map generateDataMap() {
        final Map map = new HashMap();
        map.put("$type$", this.roleName);
        return map;
    }
}
