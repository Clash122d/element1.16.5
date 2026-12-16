// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import java.util.HashMap;
import java.util.Map;
import java.util.Date;

public class BreadcrumbBuilder
{
    private Breadcrumb.Type type;
    private Date timestamp;
    private Breadcrumb.Level level;
    private String message;
    private String category;
    private Map<String, String> data;
    
    public BreadcrumbBuilder setType(final Breadcrumb.Type newType) {
        this.type = newType;
        return this;
    }
    
    public BreadcrumbBuilder setTimestamp(final Date newTimestamp) {
        this.timestamp = new Date(newTimestamp.getTime());
        return this;
    }
    
    public BreadcrumbBuilder setLevel(final Breadcrumb.Level newLevel) {
        this.level = newLevel;
        return this;
    }
    
    public BreadcrumbBuilder setMessage(final String newMessage) {
        this.message = newMessage;
        return this;
    }
    
    public BreadcrumbBuilder setCategory(final String newCategory) {
        this.category = newCategory;
        return this;
    }
    
    public BreadcrumbBuilder setData(final Map<String, String> newData) {
        this.data = newData;
        return this;
    }
    
    public BreadcrumbBuilder withData(final String name, final String value) {
        if (this.data == null) {
            this.data = new HashMap<String, String>();
        }
        this.data.put(name, value);
        return this;
    }
    
    public Breadcrumb build() {
        return new Breadcrumb(this.type, this.timestamp, this.level, this.message, this.category, this.data);
    }
}
