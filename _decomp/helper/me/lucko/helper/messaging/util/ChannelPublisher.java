// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.util;

import me.lucko.helper.Schedulers;
import java.util.Objects;
import me.lucko.helper.promise.ThreadContext;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nonnull;
import me.lucko.helper.scheduler.Task;
import java.util.function.Supplier;
import me.lucko.helper.messaging.Channel;
import me.lucko.helper.terminable.Terminable;

public final class ChannelPublisher<T> implements Terminable
{
    private final Channel<T> channel;
    private final Supplier<? extends T> supplier;
    private final Task task;
    
    @Nonnull
    public static <T> ChannelPublisher<T> create(@Nonnull final Channel<T> channel, final long duration, @Nonnull final TimeUnit unit, @Nonnull final ThreadContext threadContext, @Nonnull final Supplier<? extends T> supplier) {
        Objects.requireNonNull(channel, "channel");
        Objects.requireNonNull(unit, "unit");
        Objects.requireNonNull(threadContext, "threadContext");
        Objects.requireNonNull(supplier, "supplier");
        return new ChannelPublisher<T>(channel, supplier, duration, unit, threadContext);
    }
    
    @Nonnull
    public static <T> ChannelPublisher<T> create(@Nonnull final Channel<T> channel, final long duration, @Nonnull final TimeUnit unit, @Nonnull final Supplier<? extends T> supplier) {
        return create(channel, duration, unit, ThreadContext.ASYNC, supplier);
    }
    
    private ChannelPublisher(final Channel<T> channel, final Supplier<? extends T> supplier, final long duration, final TimeUnit unit, final ThreadContext threadContext) {
        this.channel = channel;
        this.supplier = supplier;
        this.task = Schedulers.builder().on(threadContext).afterAndEvery(duration, unit).run(this::submit);
    }
    
    public Channel<T> getChannel() {
        return this.channel;
    }
    
    private void submit() {
        this.channel.sendMessage((T)this.supplier.get());
    }
    
    @Override
    public void close() {
        this.task.close();
    }
}
