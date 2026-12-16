// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.jcache;

import javax.management.Notification;
import javax.management.ListenerNotFoundException;
import javax.management.NotificationFilter;
import javax.management.NotificationListener;
import javax.management.MBeanNotificationInfo;
import javax.management.MBeanServerDelegate;
import javax.management.MBeanServer;
import javax.management.MBeanServerBuilder;

public final class JCacheMBeanServerBuilder extends MBeanServerBuilder
{
    @Override
    public MBeanServer newMBeanServer(final String defaultDomain, final MBeanServer outer, final MBeanServerDelegate delegate) {
        final MBeanServerDelegate wrappedDelegate = new JCacheMBeanServerDelegate(delegate);
        final MBeanServerBuilder builder = new MBeanServerBuilder();
        return builder.newMBeanServer(defaultDomain, outer, wrappedDelegate);
    }
    
    public final class JCacheMBeanServerDelegate extends MBeanServerDelegate
    {
        private final MBeanServerDelegate delegate;
        
        public JCacheMBeanServerDelegate(final MBeanServerDelegate delegate) {
            this.delegate = delegate;
        }
        
        @Override
        public MBeanNotificationInfo[] getNotificationInfo() {
            return this.delegate.getNotificationInfo();
        }
        
        @Override
        public String getSpecificationName() {
            return this.delegate.getSpecificationName();
        }
        
        @Override
        public String getSpecificationVersion() {
            return this.delegate.getSpecificationVersion();
        }
        
        @Override
        public String getSpecificationVendor() {
            return this.delegate.getSpecificationVendor();
        }
        
        @Override
        public String getImplementationName() {
            return this.delegate.getImplementationName();
        }
        
        @Override
        public String getImplementationVersion() {
            return this.delegate.getImplementationVersion();
        }
        
        @Override
        public String getImplementationVendor() {
            return this.delegate.getImplementationVendor();
        }
        
        @Override
        public synchronized void addNotificationListener(final NotificationListener listener, final NotificationFilter filter, final Object handback) throws IllegalArgumentException {
            this.delegate.addNotificationListener(listener, filter, handback);
        }
        
        @Override
        public synchronized void removeNotificationListener(final NotificationListener listener, final NotificationFilter filter, final Object handback) throws ListenerNotFoundException {
            this.delegate.removeNotificationListener(listener, filter, handback);
        }
        
        @Override
        public synchronized void removeNotificationListener(final NotificationListener listener) throws ListenerNotFoundException {
            this.delegate.removeNotificationListener(listener);
        }
        
        @Override
        public void sendNotification(final Notification notification) {
            this.delegate.sendNotification(notification);
        }
        
        @Override
        public synchronized String getMBeanServerId() {
            return System.getProperty("org.jsr107.tck.management.agentId");
        }
    }
}
