// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.jodd.net;

public enum HttpMethod
{
    CONNECT, 
    DELETE, 
    GET, 
    HEAD, 
    OPTIONS, 
    PATCH, 
    POST, 
    PUT, 
    TRACE;
    
    public boolean equalsName(final String name) {
        return this.name().equalsIgnoreCase(name);
    }
}
