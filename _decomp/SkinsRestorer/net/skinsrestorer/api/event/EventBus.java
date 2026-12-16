// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.event;

import java.util.function.Consumer;

public interface EventBus
{
     <E extends SkinsRestorerEvent> void subscribe(final Object plugin, final Class<E> eventClass, final Consumer<E> listener);
}
