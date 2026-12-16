// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.api.event;

import net.skinsrestorer.shadow.javax.inject.Inject;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.Iterator;
import java.lang.ref.WeakReference;
import net.skinsrestorer.api.event.SkinsRestorerEvent;
import java.util.function.Consumer;
import net.skinsrestorer.shared.log.SRLogger;
import net.skinsrestorer.shared.plugin.SRPlatformAdapter;
import java.util.Queue;
import net.skinsrestorer.api.event.EventBus;

public class EventBusImpl implements EventBus
{
    private final Queue<EventSubscription<?>> subscriptions;
    private final SRPlatformAdapter<Object, ?> platformAdapter;
    private final SRLogger logger;
    
    @Override
    public <E extends SkinsRestorerEvent> void subscribe(final Object plugin, final Class<E> eventClass, final Consumer<E> listener) {
        this.platformAdapter.extendLifeTime(plugin, listener);
        this.subscriptions.add(new EventSubscription<Object>(new WeakReference<Object>(plugin), (Class<Object>)eventClass, new WeakReference<Consumer<Object>>((Consumer<Object>)listener)));
    }
    
    public void callEvent(final SkinsRestorerEvent event) {
        EventSubscription<?> subscription = null;
        this.subscriptions.removeIf(subscription -> subscription.plugin().get() == null || subscription.listener().get() == null);
        final Iterator<Object> iterator = this.subscriptions.iterator();
        while (iterator.hasNext()) {
            subscription = iterator.next();
            try {
                subscription.callEvent(event);
            }
            catch (final Throwable t) {
                this.logger.severe("Error while calling event " + (Object)event.getClass().getSimpleName(), t);
            }
        }
    }
    
    @Inject
    public EventBusImpl(final SRPlatformAdapter<Object, ?> platformAdapter, final SRLogger logger) {
        this.subscriptions = new ConcurrentLinkedQueue<EventSubscription<?>>();
        this.platformAdapter = platformAdapter;
        this.logger = logger;
    }
}
