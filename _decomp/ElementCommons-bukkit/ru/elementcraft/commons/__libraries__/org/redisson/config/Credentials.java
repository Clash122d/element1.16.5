// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.config;

import java.io.Serializable;

public class Credentials implements Serializable
{
    private String username;
    private String password;
    
    public Credentials() {
    }
    
    public Credentials(final String username, final String password) {
        this.username = username;
        this.password = password;
    }
    
    public String getPassword() {
        return this.password;
    }
    
    public String getUsername() {
        return this.username;
    }
}
