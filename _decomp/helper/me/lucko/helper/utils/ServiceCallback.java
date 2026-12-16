// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.utils;

import java.util.Optional;
import me.lucko.helper.Helper;
import org.bukkit.event.Event;
import me.lucko.helper.Events;
import org.bukkit.event.server.ServiceUnregisterEvent;
import org.bukkit.event.server.ServiceRegisterEvent;
import org.bukkit.event.server.ServiceEvent;
import me.lucko.helper.event.MergedSubscription;
import javax.annotation.Nullable;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.terminable.Terminable;

@NonnullByDefault
public final class ServiceCallback<T> implements Terminable
{
    @Nullable
    private T instance;
    private Class<T> serviceClass;
    private final MergedSubscription<ServiceEvent> listener;
    
    public static <T> ServiceCallback<T> of(final Class<T> serviceClass) {
        return new ServiceCallback<T>(serviceClass);
    }
    
    private ServiceCallback(final Class<T> serviceClass) {
        this.instance = null;
        this.serviceClass = serviceClass;
        this.refresh();
        this.listener = (MergedSubscription<ServiceEvent>)Events.merge((Class<Event>)ServiceEvent.class, ServiceRegisterEvent.class, ServiceUnregisterEvent.class).filter(e -> e.getProvider() != null && e.getProvider().getService().equals(serviceClass)).handler(e -> this.refresh());
    }
    
    public void refresh() {
        this.instance = Helper.serviceNullable(this.serviceClass);
    }
    
    @Nullable
    public T getNullable() {
        return this.instance;
    }
    
    public Optional<T> get() {
        return Optional.ofNullable(this.instance);
    }
    
    @Override
    public void close() {
        this.listener.close();
    }
    
    @Override
    public boolean isClosed() {
        return this.listener.isClosed();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof ServiceCallback)) {
            return false;
        }
        final ServiceCallback other = (ServiceCallback)o;
        return this.serviceClass.equals(other.serviceClass);
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.serviceClass.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return "ServiceCallback(serviceClass=" + this.serviceClass + ")";
    }
}
