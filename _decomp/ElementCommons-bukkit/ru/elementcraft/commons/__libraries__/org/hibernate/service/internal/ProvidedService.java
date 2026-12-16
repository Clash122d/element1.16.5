// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.internal;

public class ProvidedService<R>
{
    private final Class<R> serviceRole;
    private final R service;
    
    public ProvidedService(final Class<R> serviceRole, final R service) {
        this.serviceRole = serviceRole;
        this.service = service;
    }
    
    public Class<R> getServiceRole() {
        return this.serviceRole;
    }
    
    public R getService() {
        return this.service;
    }
}
