// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.client;

import ru.elementcraft.commons.__libraries__.org.apache.http.auth.Credentials;
import ru.elementcraft.commons.__libraries__.org.apache.http.auth.AuthScope;

public interface CredentialsProvider
{
    void setCredentials(final AuthScope p0, final Credentials p1);
    
    Credentials getCredentials(final AuthScope p0);
    
    void clear();
}
