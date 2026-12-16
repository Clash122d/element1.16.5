// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util;

import java.lang.reflect.Method;
import java.util.AbstractSet;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.Map;
import java.util.Collections;
import java.beans.IndexedPropertyDescriptor;
import java.beans.Introspector;
import java.util.HashSet;
import java.beans.IntrospectionException;
import java.beans.PropertyDescriptor;
import java.util.Set;
import java.io.Serializable;
import java.util.AbstractMap;

public final class BeanMap extends AbstractMap<String, Object> implements Serializable, Cloneable
{
    private final Object bean;
    private transient Set<PropertyDescriptor> descriptors;
    
    public BeanMap(final Object bean) throws IntrospectionException {
        if (bean == null) {
            throw new IllegalArgumentException("bean == null");
        }
        this.bean = bean;
        this.descriptors = initDescriptors(bean);
    }
    
    private static Set<PropertyDescriptor> initDescriptors(final Object o) throws IntrospectionException {
        final HashSet s = new HashSet();
        for (final PropertyDescriptor propertyDescriptor : Introspector.getBeanInfo(o.getClass()).getPropertyDescriptors()) {
            if (!"class".equals(propertyDescriptor.getName()) || propertyDescriptor.getPropertyType() != Class.class) {
                if (!(propertyDescriptor instanceof IndexedPropertyDescriptor)) {
                    s.add(propertyDescriptor);
                }
            }
        }
        return (Set<PropertyDescriptor>)Collections.unmodifiableSet((Set<?>)s);
    }
    
    @Override
    public Set<Map.Entry<String, Object>> entrySet() {
        return new BeanSet();
    }
    
    @Override
    public Object get(final Object key) {
        return super.get(key);
    }
    
    @Override
    public Object put(final String anObject, final Object value) {
        this.checkKey(anObject);
        for (final Map.Entry entry : this.entrySet()) {
            if (((String)entry.getKey()).equals(anObject)) {
                return entry.setValue(value);
            }
        }
        return null;
    }
    
    @Override
    public Object remove(final Object o) {
        return super.remove(this.checkKey(o));
    }
    
    @Override
    public int size() {
        return this.descriptors.size();
    }
    
    private String checkKey(final Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("key == null");
        }
        final String key = (String)obj;
        if (!this.containsKey(key)) {
            throw new IllegalArgumentException("Bad key: " + obj);
        }
        return key;
    }
    
    private Object readResolve() throws IntrospectionException {
        this.descriptors = initDescriptors(this.bean);
        return this;
    }
    
    private static Object unwrap(final Wrapped wrapped) {
        try {
            return wrapped.run();
        }
        catch (final IllegalAccessException cause) {
            throw new RuntimeException(cause);
        }
        catch (final InvocationTargetException ex) {
            throw (RuntimeException)ex.getCause();
        }
    }
    
    private class BeanSet extends AbstractSet<Map.Entry<String, Object>>
    {
        @Override
        public Iterator<Map.Entry<String, Object>> iterator() {
            return new BeanIterator(BeanMap.this.descriptors.iterator());
        }
        
        @Override
        public int size() {
            return BeanMap.this.descriptors.size();
        }
    }
    
    private class BeanIterator implements Iterator<Map.Entry<String, Object>>
    {
        private final Iterator<PropertyDescriptor> mIterator;
        
        public BeanIterator(final Iterator<PropertyDescriptor> mIterator) {
            this.mIterator = mIterator;
        }
        
        @Override
        public boolean hasNext() {
            return this.mIterator.hasNext();
        }
        
        @Override
        public BeanEntry next() {
            return new BeanEntry(this.mIterator.next());
        }
        
        @Override
        public void remove() {
            this.mIterator.remove();
        }
    }
    
    private class BeanEntry implements Map.Entry<String, Object>
    {
        private final PropertyDescriptor mDescriptor;
        
        public BeanEntry(final PropertyDescriptor mDescriptor) {
            this.mDescriptor = mDescriptor;
        }
        
        @Override
        public String getKey() {
            return this.mDescriptor.getName();
        }
        
        @Override
        public Object getValue() {
            return unwrap(new Wrapped() {
                @Override
                public Object run() throws IllegalAccessException, InvocationTargetException {
                    final Method readMethod = BeanEntry.this.mDescriptor.getReadMethod();
                    if (readMethod == null) {
                        throw new UnsupportedOperationException("No getter: " + BeanEntry.this.mDescriptor.getName());
                    }
                    return readMethod.invoke(BeanMap.this.bean, new Object[0]);
                }
            });
        }
        
        @Override
        public Object setValue(final Object o) {
            return unwrap(new Wrapped() {
                @Override
                public Object run() throws IllegalAccessException, InvocationTargetException {
                    final Method writeMethod = BeanEntry.this.mDescriptor.getWriteMethod();
                    if (writeMethod == null) {
                        throw new UnsupportedOperationException("No write method for property: " + BeanEntry.this.mDescriptor.getName());
                    }
                    final Object value = BeanEntry.this.getValue();
                    writeMethod.invoke(BeanMap.this.bean, o);
                    return value;
                }
            });
        }
        
        @Override
        public boolean equals(final Object o) {
            if (!(o instanceof Map.Entry)) {
                return false;
            }
            final Map.Entry entry = (Map.Entry)o;
            final String key = this.getKey();
            final Object key2 = entry.getKey();
            if (key == key2 || (key != null && key.equals(key2))) {
                final Object value = this.getValue();
                final Object value2 = entry.getValue();
                if (value == value2 || (value != null && value.equals(value2))) {
                    return true;
                }
            }
            return false;
        }
        
        @Override
        public int hashCode() {
            return ((this.getKey() == null) ? 0 : this.getKey().hashCode()) ^ ((this.getValue() == null) ? 0 : this.getValue().hashCode());
        }
        
        @Override
        public String toString() {
            return this.getKey() + "=" + this.getValue();
        }
    }
    
    private interface Wrapped
    {
        Object run() throws IllegalAccessException, InvocationTargetException;
    }
}
