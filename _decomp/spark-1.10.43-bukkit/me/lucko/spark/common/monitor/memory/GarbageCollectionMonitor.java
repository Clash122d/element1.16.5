// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.common.monitor.memory;

import javax.management.ListenerNotFoundException;
import com.sun.management.GarbageCollectionNotificationInfo;
import javax.management.openmbean.CompositeData;
import javax.management.Notification;
import java.util.Iterator;
import javax.management.NotificationFilter;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.util.ArrayList;
import javax.management.NotificationEmitter;
import java.util.List;
import javax.management.NotificationListener;

public class GarbageCollectionMonitor implements NotificationListener, AutoCloseable
{
    private final List<Listener> listeners;
    private final List<NotificationEmitter> emitters;
    
    public GarbageCollectionMonitor() {
        this.listeners = new ArrayList<Listener>();
        this.emitters = new ArrayList<NotificationEmitter>();
        for (final GarbageCollectorMXBean bean : ManagementFactory.getGarbageCollectorMXBeans()) {
            if (bean instanceof NotificationEmitter) {
                final NotificationEmitter notificationEmitter = (NotificationEmitter)bean;
                notificationEmitter.addNotificationListener(this, null, null);
                this.emitters.add(notificationEmitter);
            }
        }
    }
    
    public void addListener(final Listener listener) {
        this.listeners.add(listener);
    }
    
    public void removeListener(final Listener listener) {
        this.listeners.remove(listener);
    }
    
    @Override
    public void handleNotification(final Notification notification, final Object handback) {
        if (!notification.getType().equals("com.sun.management.gc.notification")) {
            return;
        }
        final GarbageCollectionNotificationInfo data = GarbageCollectionNotificationInfo.from((CompositeData)notification.getUserData());
        for (final Listener listener : this.listeners) {
            listener.onGc(data);
        }
    }
    
    @Override
    public void close() {
        for (final NotificationEmitter e : this.emitters) {
            try {
                e.removeNotificationListener(this);
            }
            catch (final ListenerNotFoundException ex) {
                ex.printStackTrace();
            }
        }
        this.emitters.clear();
        this.listeners.clear();
    }
    
    public static String getGcType(final GarbageCollectionNotificationInfo info) {
        if (info.getGcAction().equals("end of minor GC")) {
            return "Young Gen";
        }
        if (info.getGcAction().equals("end of major GC")) {
            return "Old Gen";
        }
        return info.getGcAction();
    }
    
    public interface Listener
    {
        void onGc(final GarbageCollectionNotificationInfo p0);
    }
}
