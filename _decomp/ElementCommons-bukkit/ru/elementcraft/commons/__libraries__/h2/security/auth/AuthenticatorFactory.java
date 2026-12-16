// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.security.auth;

public class AuthenticatorFactory
{
    public static Authenticator createAuthenticator() {
        return DefaultAuthenticator.getInstance();
    }
}
