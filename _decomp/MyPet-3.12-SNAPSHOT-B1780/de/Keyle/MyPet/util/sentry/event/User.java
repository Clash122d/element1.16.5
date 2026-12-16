// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event;

import java.util.Map;
import java.io.Serializable;

public class User implements Serializable
{
    private final String id;
    private final String username;
    private final String ipAddress;
    private final String email;
    private final Map<String, Object> data;
    
    public User(final String id, final String username, final String ipAddress, final String email, final Map<String, Object> data) {
        this.id = id;
        this.username = username;
        this.ipAddress = ipAddress;
        this.email = email;
        this.data = data;
    }
    
    public User(final String id, final String username, final String ipAddress, final String email) {
        this(id, username, ipAddress, email, null);
    }
    
    public String getId() {
        return this.id;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public String getIpAddress() {
        return this.ipAddress;
    }
    
    public String getEmail() {
        return this.email;
    }
    
    public Map<String, Object> getData() {
        return this.data;
    }
}
