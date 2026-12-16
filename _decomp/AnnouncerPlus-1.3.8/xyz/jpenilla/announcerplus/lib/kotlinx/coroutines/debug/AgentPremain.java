// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug;

import xyz.jpenilla.announcerplus.lib.kotlin.io.ByteStreamsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.security.ProtectionDomain;
import xyz.jpenilla.announcerplus.lib.kotlin.ResultKt;
import xyz.jpenilla.announcerplus.lib.kotlin.Result;
import sun.misc.SignalHandler;
import sun.misc.Signal;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.internal.DebugProbesImpl;
import java.lang.instrument.ClassFileTransformer;
import org.jetbrains.annotations.NotNull;
import java.lang.instrument.Instrumentation;
import org.jetbrains.annotations.Nullable;
import android.annotation.SuppressLint;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c1\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\t\u001a\u00020\nH\u0002J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0011" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/AgentPremain;", "", "()V", "enableCreationStackTraces", "", "isInstalledStatically", "()Z", "setInstalledStatically", "(Z)V", "installSignalHandler", "", "premain", "args", "", "instrumentation", "Ljava/lang/instrument/Instrumentation;", "DebugProbesTransformer", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
@SuppressLint({ "all" })
public final class AgentPremain
{
    private static boolean isInstalledStatically;
    private static final boolean enableCreationStackTraces;
    public static final AgentPremain INSTANCE;
    
    public final boolean isInstalledStatically() {
        return AgentPremain.isInstalledStatically;
    }
    
    public final void setInstalledStatically(final boolean <set-?>) {
        AgentPremain.isInstalledStatically = <set-?>;
    }
    
    @JvmStatic
    public static final void premain(@Nullable final String args, @NotNull final Instrumentation instrumentation) {
        AgentPremain.isInstalledStatically = true;
        instrumentation.addTransformer(DebugProbesTransformer.INSTANCE);
        DebugProbesImpl.INSTANCE.setEnableCreationStackTraces(AgentPremain.enableCreationStackTraces);
        DebugProbesImpl.INSTANCE.install();
        AgentPremain.INSTANCE.installSignalHandler();
    }
    
    private final void installSignalHandler() {
        try {
            Signal.handle(new Signal("TRAP"), (SignalHandler)AgentPremain$installSignalHandler.AgentPremain$installSignalHandler$1.INSTANCE);
        }
        catch (final Throwable t) {}
    }
    
    private AgentPremain() {
    }
    
    static {
        final AgentPremain agentPremain = INSTANCE = new AgentPremain();
        Object o;
        try {
            final Result.Companion companion = Result.Companion;
            final AgentPremain $this$runCatching = agentPremain;
            final int n = 0;
            final String property = System.getProperty("xyz.jpenilla.announcerplus.lib.kotlinx.coroutines.debug.enable.creation.stack.trace");
            o = Result.constructor-impl((property != null) ? Boolean.valueOf(Boolean.parseBoolean(property)) : null);
        }
        catch (final Throwable exception) {
            final Result.Companion companion2 = Result.Companion;
            o = Result.constructor-impl(ResultKt.createFailure(exception));
        }
        final Object arg0 = o;
        final Boolean b = (Boolean)(Result.isFailure-impl(arg0) ? null : arg0);
        enableCreationStackTraces = ((b != null) ? b : DebugProbesImpl.INSTANCE.getEnableCreationStackTraces());
    }
    
    @Metadata(mv = { 1, 4, 0 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c0\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006\u000e" }, d2 = { "Lxyz/jpenilla/announcerplus/lib/kotlinx/coroutines/debug/AgentPremain$DebugProbesTransformer;", "Ljava/lang/instrument/ClassFileTransformer;", "()V", "transform", "", "loader", "Ljava/lang/ClassLoader;", "className", "", "classBeingRedefined", "Ljava/lang/Class;", "protectionDomain", "Ljava/security/ProtectionDomain;", "classfileBuffer", "xyz.jpenilla.announcerplus.lib.kotlinx-coroutines-core" })
    public static final class DebugProbesTransformer implements ClassFileTransformer
    {
        public static final DebugProbesTransformer INSTANCE;
        
        @Nullable
        @Override
        public byte[] transform(@NotNull final ClassLoader loader, @NotNull final String className, @Nullable final Class<?> classBeingRedefined, @NotNull final ProtectionDomain protectionDomain, @Nullable final byte[] classfileBuffer) {
            if (Intrinsics.areEqual(className, "xyz/jpenilla/announcerplus/lib/kotlin/coroutines/jvm/internal/DebugProbesKt") ^ true) {
                return null;
            }
            AgentPremain.INSTANCE.setInstalledStatically(true);
            return ByteStreamsKt.readBytes(loader.getResourceAsStream("DebugProbesKt.bin"));
        }
        
        private DebugProbesTransformer() {
        }
        
        static {
            INSTANCE = new DebugProbesTransformer();
        }
    }
}
