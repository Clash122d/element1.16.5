// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import java.util.HashMap;
import java.util.Map;

public class UserBuilder
{
    private String id;
    private String username;
    private String ipAddress;
    private String email;
    private Map<String, Object> data;
    
    public UserBuilder setId(final String value) {
        this.id = value;
        return this;
    }
    
    public UserBuilder setUsername(final String value) {
        this.username = value;
        return this;
    }
    
    public UserBuilder setIpAddress(final String value) {
        this.ipAddress = value;
        return this;
    }
    
    public UserBuilder setEmail(final String value) {
        this.email = value;
        return this;
    }
    
    public UserBuilder setData(final Map<String, Object> value) {
        this.data = value;
        return this;
    }
    
    public UserBuilder withData(final String name, final Object value) {
        if (this.data == null) {
            this.data = new HashMap<String, Object>();
        }
        this.data.put(name, value);
        return this;
    }
    
    public User build() {
        return new User(this.id, this.username, this.ipAddress, this.email, this.data);
    }
}
