// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services;

import java.util.Comparator;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.annotation.Order;
import java.util.function.Predicate;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.services.type.Service;
import xyz.jpenilla.announcerplus.lib.io.leangen.geantyref.TypeToken;

public final class ServiceRepository<Context, Response>
{
    private final Object lock;
    private final TypeToken<? extends Service<Context, Response>> serviceType;
    private final List<ServiceWrapper<? extends Service<Context, Response>>> implementations;
    private int registrationOrder;
    
    ServiceRepository(final TypeToken<? extends Service<Context, Response>> serviceType) {
        this.lock = new Object();
        this.registrationOrder = 0;
        this.serviceType = serviceType;
        this.implementations = new LinkedList<ServiceWrapper<? extends Service<Context, Response>>>();
    }
    
     <T extends Service<Context, Response>> void registerImplementation(final T service, final Collection<Predicate<Context>> filters) {
        synchronized (this.lock) {
            this.implementations.add(new ServiceWrapper<Service<Context, Response>>((Service)service, (Collection)filters));
        }
    }
    
    LinkedList<ServiceWrapper<? extends Service<Context, Response>>> queue() {
        synchronized (this.lock) {
            return new LinkedList<ServiceWrapper<? extends Service<Context, Response>>>(this.implementations);
        }
    }
    
    final class ServiceWrapper<T extends Service<Context, Response>> implements Comparable<ServiceWrapper<T>>
    {
        private final boolean defaultImplementation;
        private final T implementation;
        private final Collection<Predicate<Context>> filters;
        private final int registrationOrder;
        private final ExecutionOrder executionOrder;
        
        private ServiceWrapper(final T implementation, final Collection<Predicate<Context>> filters) {
            this.registrationOrder = ServiceRepository.this.registrationOrder++;
            this.defaultImplementation = ServiceRepository.this.implementations.isEmpty();
            this.implementation = implementation;
            this.filters = filters;
            ExecutionOrder executionOrder = implementation.order();
            if (executionOrder == null) {
                final Order order = implementation.getClass().getAnnotation(Order.class);
                if (order != null) {
                    executionOrder = order.value();
                }
                else {
                    executionOrder = ExecutionOrder.SOON;
                }
            }
            this.executionOrder = executionOrder;
        }
        
        T implementation() {
            return this.implementation;
        }
        
        Collection<Predicate<Context>> filters() {
            return Collections.unmodifiableCollection((Collection<? extends Predicate<Context>>)this.filters);
        }
        
        boolean isDefaultImplementation() {
            return this.defaultImplementation;
        }
        
        @Override
        public String toString() {
            return String.format("ServiceWrapper{type=%s,implementation=%s}", ServiceRepository.this.serviceType.getType().getTypeName(), TypeToken.get(this.implementation.getClass()).getType().getTypeName());
        }
        
        @Override
        public int compareTo(final ServiceWrapper<T> other) {
            return Comparator.comparingInt(wrapper -> wrapper.isDefaultImplementation() ? Integer.MIN_VALUE : Integer.MAX_VALUE).thenComparingInt(wrapper -> wrapper.executionOrder.ordinal()).thenComparingInt(wrapper -> wrapper.registrationOrder).compare(this, other);
        }
    }
}
