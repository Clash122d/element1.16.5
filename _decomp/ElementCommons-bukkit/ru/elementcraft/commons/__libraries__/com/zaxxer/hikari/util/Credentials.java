// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.zaxxer.hikari.util;

import javax.management.ConstructorParameters;

public final class Credentials
{
    private final String username;
    private final String password;
    
    public static Credentials of(final String username, final String password) {
        return new Credentials(username, password);
    }
    
    @ConstructorParameters({ "username", "password" })
    public Credentials(final String username, final String password) {
        this.username = username;
        this.password = password;
    }
    
    public String getUsername() {
        return this.username;
    }
    
    public String getPassword() {
        return this.password;
    }
}
