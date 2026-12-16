// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service;

import ru.elementcraft.commons.__libraries__.org.hibernate.service.spi.ServiceException;

public class UnknownServiceException extends ServiceException
{
    public final Class serviceRole;
    
    public UnknownServiceException(final Class serviceRole) {
        super("Unknown service requested [" + serviceRole.getName());
        this.serviceRole = serviceRole;
    }
    
    public Class getServiceRole() {
        return this.serviceRole;
    }
}
