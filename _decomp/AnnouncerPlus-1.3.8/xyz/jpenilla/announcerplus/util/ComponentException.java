// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.util;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.plain.PlainTextComponentSerializer;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.ComponentLike;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.util.ComponentMessageThrowable;

@Metadata(mv = { 2, 0, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00060\u0002j\u0002`\u00012\u00020\u0003B\u0013\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u0015\u0010\b\u001a\t\u0018\u00010\t¢\u0006\u0002\b\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/util/ComponentException;", "Lxyz/jpenilla/announcerplus/lib/kotlin/RuntimeException;", "Ljava/lang/RuntimeException;", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/util/ComponentMessageThrowable;", "message", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/ComponentLike;", "<init>", "(Lnet/kyori/adventure/text/ComponentLike;)V", "componentMessage", "Lxyz/jpenilla/announcerplus/lib/net/kyori/adventure/text/Component;", "Lorg/jetbrains/annotations/NotNull;", "", "getMessage", "()Ljava/lang/String;", "AnnouncerPlus" })
public final class ComponentException extends RuntimeException implements ComponentMessageThrowable
{
    @Nullable
    private final Component componentMessage;
    
    public ComponentException(@Nullable final ComponentLike message) {
        this.componentMessage = ((message != null) ? message.asComponent() : null);
    }
    
    @Nullable
    @Override
    public Component componentMessage() {
        return this.componentMessage;
    }
    
    @Nullable
    @Override
    public String getMessage() {
        return ((ComponentSerializer<Component, O, String>)PlainTextComponentSerializer.plainText()).serializeOrNull(this.componentMessage);
    }
    
    public ComponentException() {
        this(null, 1, null);
    }
}
