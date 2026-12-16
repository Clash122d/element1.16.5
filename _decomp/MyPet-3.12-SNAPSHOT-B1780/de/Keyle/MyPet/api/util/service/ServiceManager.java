// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.service;

import java.util.Optional;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import org.apache.commons.lang.ClassUtils;
import java.lang.annotation.Annotation;
import de.Keyle.MyPet.MyPetApi;
import java.util.HashMap;
import com.google.common.collect.ArrayListMultimap;
import java.util.Map;

public class ServiceManager
{
    Map<Class<? extends ServiceContainer>, ServiceContainer> services;
    Map<String, ServiceContainer> serviceByName;
    ArrayListMultimap<Load.State, ServiceContainer> registeredServices;
    
    public ServiceManager() {
        this.services = new HashMap<Class<? extends ServiceContainer>, ServiceContainer>();
        this.serviceByName = new HashMap<String, ServiceContainer>();
        this.registeredServices = (ArrayListMultimap<Load.State, ServiceContainer>)ArrayListMultimap.create();
    }
    
    public void listServices() {
        MyPetApi.getLogger().info("Loaded services: " + this.serviceByName.keySet());
    }
    
    public void registerService(final Class<? extends ServiceContainer> serviceClass) {
        Load.State loadingState = Load.State.OnEnable;
        if (serviceClass.isAnnotationPresent(Load.class)) {
            loadingState = serviceClass.getAnnotation(Load.class).value();
        }
        try {
            final ServiceContainer service = (ServiceContainer)serviceClass.newInstance();
            this.registeredServices.put((Object)loadingState, (Object)service);
        }
        catch (final Throwable e) {
            MyPetApi.getLogger().warning("Error occured while creating the " + serviceClass.getName() + " service.");
            e.printStackTrace();
        }
    }
    
    private void registerService(final ServiceContainer service) {
        boolean genericService = true;
        for (final Object o : ClassUtils.getAllInterfaces((Class)service.getClass())) {
            if (o != ServiceContainer.class && ServiceContainer.class.isAssignableFrom((Class<?>)o)) {
                this.services.put((Class)o, service);
                genericService = false;
            }
        }
        for (final Object o : ClassUtils.getAllSuperclasses((Class)service.getClass())) {
            if (o != ServiceContainer.class && ServiceContainer.class.isAssignableFrom((Class<?>)o)) {
                this.services.put((Class)o, service);
                genericService = false;
            }
        }
        if (genericService) {
            this.services.put(ServiceContainer.class, service);
        }
        this.serviceByName.put(service.getServiceName(), service);
        this.services.put(service.getClass(), service);
    }
    
    public void activate(final Load.State state) {
        final List<ServiceContainer> services = this.registeredServices.get((Object)state);
        for (final ServiceContainer service : services) {
            if (service.onEnable()) {
                this.registerService(service);
            }
        }
        this.registeredServices.removeAll((Object)state);
    }
    
    public void disableServices() {
        for (final ServiceContainer service : this.serviceByName.values()) {
            service.onDisable();
        }
    }
    
    public <T extends ServiceContainer> List<T> getServices(final Class<? extends T> serviceClass) {
        final List<T> list = new ArrayList<T>();
        for (final ServiceContainer service : this.services.values()) {
            if (service.getClass().isAssignableFrom(serviceClass) && !list.contains(service)) {
                list.add((T)service);
            }
            if (serviceClass.isAssignableFrom(service.getClass()) && !list.contains(service)) {
                list.add((T)service);
            }
        }
        return list;
    }
    
    public boolean hasServices(final Class<? extends ServiceContainer> serviceClass) {
        return this.services.containsKey(serviceClass);
    }
    
    public <T extends ServiceContainer> Optional<T> getService(final Class<? extends T> serviceClass) {
        return Optional.ofNullable(this.services.get(serviceClass));
    }
    
    public Optional<ServiceContainer> getService(final String name) {
        return Optional.ofNullable(this.serviceByName.get(name));
    }
    
    public boolean isServiceActive(final String name) {
        return this.serviceByName.containsKey(name);
    }
    
    public boolean isServiceActive(final Class<? extends ServiceContainer> serviceClass) {
        return this.services.containsKey(serviceClass);
    }
}
