// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.service.spi;

import ru.elementcraft.commons.__libraries__.org.jboss.logging.Logger;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.Service;

public final class ServiceBinding<R extends Service>
{
    private static final Logger log;
    private final ServiceLifecycleOwner lifecycleOwner;
    private final Class<R> serviceRole;
    private final ServiceInitiator<R> serviceInitiator;
    private volatile R service;
    
    public ServiceBinding(final ServiceLifecycleOwner lifecycleOwner, final Class<R> serviceRole, final R service) {
        this.lifecycleOwner = lifecycleOwner;
        this.serviceRole = serviceRole;
        this.serviceInitiator = null;
        this.service = service;
    }
    
    public ServiceBinding(final ServiceLifecycleOwner lifecycleOwner, final ServiceInitiator<R> serviceInitiator) {
        this.lifecycleOwner = lifecycleOwner;
        this.serviceRole = serviceInitiator.getServiceInitiated();
        this.serviceInitiator = serviceInitiator;
    }
    
    public ServiceLifecycleOwner getLifecycleOwner() {
        return this.lifecycleOwner;
    }
    
    public Class<R> getServiceRole() {
        return this.serviceRole;
    }
    
    public ServiceInitiator<R> getServiceInitiator() {
        return this.serviceInitiator;
    }
    
    public R getService() {
        return this.service;
    }
    
    public void setService(final R service) {
        if (this.service != null && ServiceBinding.log.isDebugEnabled()) {
            ServiceBinding.log.debug("Overriding existing service binding [" + this.serviceRole.getName());
        }
        this.service = service;
    }
    
    static {
        log = Logger.getLogger(ServiceBinding.class);
    }
    
    public interface ServiceLifecycleOwner
    {
         <R extends Service> R initiateService(final ServiceInitiator<R> p0);
        
         <R extends Service> void configureService(final ServiceBinding<R> p0);
        
         <R extends Service> void injectDependencies(final ServiceBinding<R> p0);
        
         <R extends Service> void startService(final ServiceBinding<R> p0);
        
         <R extends Service> void stopService(final ServiceBinding<R> p0);
    }
}
