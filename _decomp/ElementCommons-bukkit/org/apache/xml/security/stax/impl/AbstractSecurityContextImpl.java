// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl;

import java.util.Collection;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.stax.securityEvent.SecurityEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.apache.xml.security.stax.securityEvent.SecurityEventListener;
import java.util.List;
import java.util.Map;

public class AbstractSecurityContextImpl
{
    private final Map content;
    private final List<SecurityEventListener> securityEventListeners;
    
    public AbstractSecurityContextImpl() {
        this.content = Collections.synchronizedMap(new HashMap<Object, Object>());
        this.securityEventListeners = new ArrayList<SecurityEventListener>(2);
    }
    
    public void addSecurityEventListener(final SecurityEventListener securityEventListener) {
        if (securityEventListener != null) {
            this.securityEventListeners.add(securityEventListener);
        }
    }
    
    public synchronized void registerSecurityEvent(final SecurityEvent securityEvent) throws XMLSecurityException {
        this.forwardSecurityEvent(securityEvent);
    }
    
    protected void forwardSecurityEvent(final SecurityEvent securityEvent) throws XMLSecurityException {
        for (int i = 0; i < this.securityEventListeners.size(); ++i) {
            final SecurityEventListener securityEventListener = this.securityEventListeners.get(i);
            securityEventListener.registerSecurityEvent(securityEvent);
        }
    }
    
    public <T> void put(final String key, final T value) {
        this.content.put(key, value);
    }
    
    public <T> T get(final String key) {
        return this.content.get(key);
    }
    
    public <T> T remove(final String key) {
        return this.content.remove(key);
    }
    
    public <T extends List> void putList(final Object key, final T value) {
        if (value == null) {
            return;
        }
        List<T> entry = this.content.get(key);
        if (entry == null) {
            entry = new ArrayList<T>();
            this.content.put(key, entry);
        }
        entry.addAll(value);
    }
    
    public <T> void putAsList(final Object key, final T value) {
        List<T> entry = this.content.get(key);
        if (entry == null) {
            entry = new ArrayList<T>();
            this.content.put(key, entry);
        }
        entry.add(value);
    }
    
    public <T> List<T> getAsList(final Object key) {
        return this.content.get(key);
    }
    
    public <T, U> void putAsMap(final Object key, final T mapKey, final U mapValue) {
        Map<T, U> entry = this.content.get(key);
        if (entry == null) {
            entry = new HashMap<T, U>();
            this.content.put(key, entry);
        }
        entry.put(mapKey, mapValue);
    }
    
    public <T, U> Map<T, U> getAsMap(final Object key) {
        return this.content.get(key);
    }
}
