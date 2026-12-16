// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.context;

import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import de.Keyle.MyPet.util.sentry.event.interfaces.HttpInterface;
import java.util.Map;
import de.Keyle.MyPet.util.sentry.event.User;
import de.Keyle.MyPet.util.sentry.event.Breadcrumb;
import de.Keyle.MyPet.util.sentry.util.CircularFifoQueue;
import java.util.UUID;
import java.io.Serializable;

public class Context implements Serializable
{
    private static final int DEFAULT_BREADCRUMB_LIMIT = 100;
    private final int breadcrumbLimit;
    private volatile UUID lastEventId;
    private volatile CircularFifoQueue<Breadcrumb> breadcrumbs;
    private volatile User user;
    private volatile Map<String, String> tags;
    private volatile Map<String, Object> extra;
    private volatile HttpInterface http;
    
    public Context() {
        this(100);
    }
    
    public Context(final int breadcrumbLimit) {
        this.breadcrumbLimit = breadcrumbLimit;
    }
    
    public synchronized void clear() {
        this.setLastEventId(null);
        this.clearBreadcrumbs();
        this.clearUser();
        this.clearTags();
        this.clearExtra();
        this.clearHttp();
    }
    
    public synchronized List<Breadcrumb> getBreadcrumbs() {
        if (this.breadcrumbs == null || this.breadcrumbs.isEmpty()) {
            return Collections.emptyList();
        }
        final List<Breadcrumb> copyList = new ArrayList<Breadcrumb>(this.breadcrumbs.size());
        copyList.addAll(this.breadcrumbs);
        return copyList;
    }
    
    public synchronized Map<String, String> getTags() {
        if (this.tags == null || this.tags.isEmpty()) {
            return Collections.emptyMap();
        }
        return new HashMap<String, String>(this.tags);
    }
    
    public synchronized Map<String, Object> getExtra() {
        if (this.extra == null || this.extra.isEmpty()) {
            return Collections.emptyMap();
        }
        return new HashMap<String, Object>(this.extra);
    }
    
    public synchronized void addTag(final String name, final String value) {
        if (this.tags == null) {
            this.tags = new HashMap<String, String>();
        }
        this.tags.put(name, value);
    }
    
    public synchronized void removeTag(final String name) {
        if (this.tags == null) {
            return;
        }
        this.tags.remove(name);
    }
    
    public synchronized void clearTags() {
        this.tags = null;
    }
    
    public synchronized void addExtra(final String name, final Object value) {
        if (this.extra == null) {
            this.extra = new HashMap<String, Object>();
        }
        this.extra.put(name, value);
    }
    
    public synchronized void removeExtra(final String name) {
        if (this.extra == null) {
            return;
        }
        this.extra.remove(name);
    }
    
    public synchronized void clearExtra() {
        this.extra = null;
    }
    
    public synchronized void setHttp(final HttpInterface http) {
        this.http = http;
    }
    
    public synchronized HttpInterface getHttp() {
        return this.http;
    }
    
    public synchronized void clearHttp() {
        this.http = null;
    }
    
    public synchronized void recordBreadcrumb(final Breadcrumb breadcrumb) {
        if (this.breadcrumbs == null) {
            this.breadcrumbs = new CircularFifoQueue<Breadcrumb>(this.breadcrumbLimit);
        }
        this.breadcrumbs.add(breadcrumb);
    }
    
    public synchronized void clearBreadcrumbs() {
        this.breadcrumbs = null;
    }
    
    public void setLastEventId(final UUID id) {
        this.lastEventId = id;
    }
    
    public UUID getLastEventId() {
        return this.lastEventId;
    }
    
    public void setUser(final User user) {
        this.user = user;
    }
    
    public void clearUser() {
        this.setUser(null);
    }
    
    public User getUser() {
        return this.user;
    }
}
