// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.net.kyori.adventure.audience;

import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.resource.ResourcePackStatus;
import java.util.UUID;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.resource.ResourcePackCallback;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import java.util.stream.Collector;

public final class Audiences
{
    static final Collector<? super Audience, ?, ForwardingAudience> COLLECTOR;
    
    private Audiences() {
    }
    
    @NotNull
    public static Consumer<? super Audience> sendingMessage(@NotNull final ComponentLike message) {
        return audience -> audience.sendMessage(message);
    }
    
    @NotNull
    static ResourcePackCallback unwrapCallback(final Audience forwarding, final Audience dest, @NotNull final ResourcePackCallback cb) {
        if (cb == ResourcePackCallback.noOp()) {
            return cb;
        }
        return (uuid, status, audience) -> cb.packEventReceived(uuid, status, (audience == dest) ? forwarding : audience);
    }
    
    static {
        COLLECTOR = Collectors.collectingAndThen((Collector<? super Audience, ?, ArrayList>)Collectors.toCollection((Supplier<R>)ArrayList::new), audiences -> Audience.audience((Iterable<? extends Audience>)Collections.unmodifiableCollection((Collection<?>)audiences)));
    }
}
