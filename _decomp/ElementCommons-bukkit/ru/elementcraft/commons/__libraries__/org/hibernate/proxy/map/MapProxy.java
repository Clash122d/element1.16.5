// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.proxy.map;

import java.util.Set;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.LazyInitializer;
import java.io.Serializable;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.proxy.HibernateProxy;

public class MapProxy implements HibernateProxy, Map, Serializable
{
    private final MapLazyInitializer li;
    private Object replacement;
    
    MapProxy(final MapLazyInitializer li) {
        this.li = li;
    }
    
    @Override
    public LazyInitializer getHibernateLazyInitializer() {
        return this.li;
    }
    
    @Override
    public int size() {
        return this.li.getMap().size();
    }
    
    @Override
    public void clear() {
        this.li.getMap().clear();
    }
    
    @Override
    public boolean isEmpty() {
        return this.li.getMap().isEmpty();
    }
    
    @Override
    public boolean containsKey(final Object key) {
        return this.li.getMap().containsKey(key);
    }
    
    @Override
    public boolean containsValue(final Object value) {
        return this.li.getMap().containsValue(value);
    }
    
    @Override
    public Collection values() {
        return this.li.getMap().values();
    }
    
    @Override
    public void putAll(final Map t) {
        this.li.getMap().putAll(t);
    }
    
    @Override
    public Set entrySet() {
        return this.li.getMap().entrySet();
    }
    
    @Override
    public Set keySet() {
        return this.li.getMap().keySet();
    }
    
    @Override
    public Object get(final Object key) {
        return this.li.getMap().get(key);
    }
    
    @Override
    public Object remove(final Object key) {
        return this.li.getMap().remove(key);
    }
    
    @Override
    public Object put(final Object key, final Object value) {
        return this.li.getMap().put(key, value);
    }
    
    @Override
    public Object writeReplace() {
        this.li.initializeWithoutLoadIfPossible();
        if (this.li.isUninitialized()) {
            if (this.replacement == null) {
                this.li.prepareForPossibleLoadingOutsideTransaction();
                this.replacement = this.serializableProxy();
            }
            return this.replacement;
        }
        return this.li.getImplementation();
    }
    
    private Object serializableProxy() {
        return new SerializableMapProxy(this.li.getEntityName(), this.li.getInternalIdentifier(), this.li.isReadOnlySettingAvailable() ? this.li.isReadOnly() : this.li.isReadOnlyBeforeAttachedToSession(), this.li.getSessionFactoryUuid(), this.li.getSessionFactoryName(), this.li.isAllowLoadOutsideTransaction());
    }
}
