// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.libs.adventure.adventure.audience;

import java.util.function.Supplier;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.Collections;
import java.util.ArrayList;
import java.util.function.Consumer;
import org.jetbrains.annotations.NotNull;
import com.extendedclip.deluxemenus.libs.adventure.adventure.text.ComponentLike;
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
    
    static {
        COLLECTOR = Collectors.collectingAndThen((Collector<? super Audience, ?, ArrayList>)Collectors.toCollection((Supplier<R>)ArrayList::new), audiences -> Audience.audience((Iterable<? extends Audience>)Collections.unmodifiableCollection((Collection<?>)audiences)));
    }
}
