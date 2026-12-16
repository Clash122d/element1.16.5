// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels;

import xyz.jpenilla.announcerplus.lib.kotlin.DeprecationLevel;
import xyz.jpenilla.announcerplus.lib.kotlin.Deprecated;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.internal.SystemPropsKt;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 \u0004*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u0004¨\u0006\u0005" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel;", "E", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/SendChannel;", "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/ReceiveChannel;", "Factory", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
public interface Channel<E> extends SendChannel<E>, ReceiveChannel<E>
{
    public static final Factory Factory = Channel.Factory.$$INSTANCE;
    public static final int UNLIMITED = Integer.MAX_VALUE;
    public static final int RENDEZVOUS = 0;
    public static final int CONFLATED = -1;
    public static final int BUFFERED = -2;
    public static final int OPTIONAL_CHANNEL = -3;
    @NotNull
    public static final String DEFAULT_BUFFER_PROPERTY_NAME = "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.defaultBuffer";
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\u00020\u0004X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0080T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/channels/Channel$Factory;", "", "()V", "BUFFERED", "", "CHANNEL_DEFAULT_CAPACITY", "getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core", "()I", "CONFLATED", "DEFAULT_BUFFER_PROPERTY_NAME", "", "OPTIONAL_CHANNEL", "RENDEZVOUS", "UNLIMITED", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class Factory
    {
        public static final int UNLIMITED = Integer.MAX_VALUE;
        public static final int RENDEZVOUS = 0;
        public static final int CONFLATED = -1;
        public static final int BUFFERED = -2;
        public static final int OPTIONAL_CHANNEL = -3;
        @NotNull
        public static final String DEFAULT_BUFFER_PROPERTY_NAME = "xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.defaultBuffer";
        private static final int CHANNEL_DEFAULT_CAPACITY;
        static final /* synthetic */ Factory $$INSTANCE;
        
        public final int getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core() {
            return Factory.CHANNEL_DEFAULT_CAPACITY;
        }
        
        private Factory() {
        }
        
        static {
            $$INSTANCE = new Factory();
            CHANNEL_DEFAULT_CAPACITY = SystemPropsKt.systemProp("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.channels.defaultBuffer", 64, 1, 2147483646);
        }
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 3)
    public static final class DefaultImpls
    {
    }
}
