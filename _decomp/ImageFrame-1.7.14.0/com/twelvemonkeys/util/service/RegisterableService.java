// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.util.service;

public interface RegisterableService
{
    void onRegistration(final ServiceRegistry p0, final Class p1);
    
    void onDeregistration(final ServiceRegistry p0, final Class p1);
}
