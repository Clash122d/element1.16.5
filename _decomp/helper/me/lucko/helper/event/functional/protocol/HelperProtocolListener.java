// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.event.functional.protocol;

import java.util.Collections;
import java.util.ArrayList;
import java.util.Collection;
import javax.annotation.Nonnull;
import com.comphenix.protocol.events.PacketListener;
import me.lucko.helper.protocol.Protocol;
import org.bukkit.plugin.Plugin;
import me.lucko.helper.internal.LoaderUtils;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.BiPredicate;
import java.util.function.Predicate;
import com.comphenix.protocol.events.PacketEvent;
import java.util.function.BiConsumer;
import com.comphenix.protocol.PacketType;
import java.util.Set;
import me.lucko.helper.event.ProtocolSubscription;
import com.comphenix.protocol.events.PacketAdapter;

class HelperProtocolListener extends PacketAdapter implements ProtocolSubscription
{
    private final Set<PacketType> types;
    private final BiConsumer<? super PacketEvent, Throwable> exceptionConsumer;
    private final Predicate<PacketEvent>[] filters;
    private final BiPredicate<ProtocolSubscription, PacketEvent>[] preExpiryTests;
    private final BiPredicate<ProtocolSubscription, PacketEvent>[] midExpiryTests;
    private final BiPredicate<ProtocolSubscription, PacketEvent>[] postExpiryTests;
    private final BiConsumer<ProtocolSubscription, ? super PacketEvent>[] handlers;
    private final AtomicLong callCount;
    private final AtomicBoolean active;
    
    HelperProtocolListener(final ProtocolSubscriptionBuilderImpl builder, final List<BiConsumer<ProtocolSubscription, ? super PacketEvent>> handlers) {
        super((Plugin)LoaderUtils.getPlugin(), builder.priority, (Iterable)builder.types);
        this.callCount = new AtomicLong(0L);
        this.active = new AtomicBoolean(true);
        this.types = builder.types;
        this.exceptionConsumer = builder.exceptionConsumer;
        this.filters = builder.filters.toArray(new Predicate[builder.filters.size()]);
        this.preExpiryTests = builder.preExpiryTests.toArray(new BiPredicate[builder.preExpiryTests.size()]);
        this.midExpiryTests = builder.midExpiryTests.toArray(new BiPredicate[builder.midExpiryTests.size()]);
        this.postExpiryTests = builder.postExpiryTests.toArray(new BiPredicate[builder.postExpiryTests.size()]);
        this.handlers = handlers.toArray(new BiConsumer[handlers.size()]);
        Protocol.manager().addPacketListener((PacketListener)this);
    }
    
    public void onPacketReceiving(final PacketEvent event) {
        this.onPacket(event);
    }
    
    public void onPacketSending(final PacketEvent event) {
        this.onPacket(event);
    }
    
    private void onPacket(final PacketEvent event) {
        if (!this.types.contains(event.getPacketType())) {
            return;
        }
        if (!this.active.get()) {
            return;
        }
        for (final BiPredicate<ProtocolSubscription, PacketEvent> test : this.preExpiryTests) {
            if (test.test(this, event)) {
                this.unregister();
                return;
            }
        }
        try {
            for (final Predicate<PacketEvent> filter : this.filters) {
                if (!filter.test(event)) {
                    return;
                }
            }
            for (final BiPredicate<ProtocolSubscription, PacketEvent> test : this.midExpiryTests) {
                if (test.test(this, event)) {
                    this.unregister();
                    return;
                }
            }
            for (final BiConsumer<ProtocolSubscription, ? super PacketEvent> handler : this.handlers) {
                handler.accept(this, event);
            }
            this.callCount.incrementAndGet();
        }
        catch (final Throwable t) {
            this.exceptionConsumer.accept(event, t);
        }
        for (final BiPredicate<ProtocolSubscription, PacketEvent> test : this.postExpiryTests) {
            if (test.test(this, event)) {
                this.unregister();
                return;
            }
        }
    }
    
    @Nonnull
    public Set<PacketType> getPackets() {
        return this.types;
    }
    
    public boolean isActive() {
        return this.active.get();
    }
    
    public boolean isClosed() {
        return !this.active.get();
    }
    
    public long getCallCounter() {
        return this.callCount.get();
    }
    
    public boolean unregister() {
        if (!this.active.getAndSet(false)) {
            return false;
        }
        Protocol.manager().removePacketListener((PacketListener)this);
        return true;
    }
    
    public Collection<Object> getFunctions() {
        final List<Object> functions = new ArrayList<Object>();
        Collections.addAll(functions, this.filters);
        Collections.addAll(functions, this.preExpiryTests);
        Collections.addAll(functions, this.midExpiryTests);
        Collections.addAll(functions, this.postExpiryTests);
        Collections.addAll(functions, this.handlers);
        return functions;
    }
}
