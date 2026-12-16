// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.collections;

import java.util.Set;
import java.time.Duration;
import ru.cwcode.cwutils.datetime.Expireable;
import java.util.HashMap;

public class ExpiredSet<Element>
{
    protected final HashMap<Element, Expireable> expired;
    
    public ExpiredSet() {
        this.expired = new HashMap<Element, Expireable>();
    }
    
    public void setExpired(final Element element, final Duration duration) {
        this.expired.put(element, new Expireable(duration.toMillis(), System.currentTimeMillis()));
    }
    
    public boolean isActive(final Element element) {
        return this.getStatus(element).equals(Status.ACTIVE);
    }
    
    public Status getStatus(final Element element) {
        final Expireable expireable = this.expired.get(element);
        if (expireable == null) {
            return Status.NO_ELEMENT;
        }
        return expireable.isExpired() ? Status.EXPIRED : Status.ACTIVE;
    }
    
    public double getPercent(final Element element) {
        final Expireable expireable = this.expired.get(element);
        if (expireable == null) {
            return -1.0;
        }
        return expireable.getPercent();
    }
    
    public boolean remove(final Element element) {
        return this.expired.remove(element) != null;
    }
    
    public boolean has(final Element expired) {
        return this.expired.containsKey(expired);
    }
    
    public Set<Element> getExpired() {
        return this.expired.keySet();
    }
    
    public HashMap<Element, Expireable> entries() {
        return this.expired;
    }
    
    public enum Status
    {
        ACTIVE, 
        EXPIRED, 
        NO_ELEMENT;
    }
}
