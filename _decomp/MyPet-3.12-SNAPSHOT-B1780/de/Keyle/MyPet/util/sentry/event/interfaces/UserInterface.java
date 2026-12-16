// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.event.interfaces;

import java.util.Objects;
import java.util.Map;

public class UserInterface implements SentryInterface
{
    public static final String USER_INTERFACE = "sentry.interfaces.User";
    private final String id;
    private final String username;
    private final String ipAddress;
    private final String email;
    private final Map<String, Object> data;
    
    public UserInterface(final String id, final String username, final String ipAddress, final String email, final Map<String, Object> data) {
        this.id = id;
        this.username = username;
        this.ipAddress = ipAddress;
        this.email = email;
        this.data = data;
    }
    
    public UserInterface(final String id, final String username, final String ipAddress, final String email) {
        this(id, username, ipAddress, email, null);
    }
    
    @Override
    public String getInterfaceName() {
        return "sentry.interfaces.User";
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
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final UserInterface that = (UserInterface)o;
        return Objects.equals(this.id, that.id) && Objects.equals(this.username, that.username) && Objects.equals(this.ipAddress, that.ipAddress) && Objects.equals(this.email, that.email) && Objects.equals(this.data, that.data);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.id, this.username, this.ipAddress, this.email, this.data);
    }
    
    @Override
    public String toString() {
        return "UserInterface{id='" + this.id + '\'' + ", username='" + this.username + '\'' + ", ipAddress='" + this.ipAddress + '\'' + ", email='" + this.email + '\'' + ", data=" + this.data + '}';
    }
}
