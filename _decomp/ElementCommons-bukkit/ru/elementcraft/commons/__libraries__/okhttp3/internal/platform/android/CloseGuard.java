// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.platform.android;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.lang.reflect.Method;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\rB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard;", "", "getMethod", "Ljava/lang/reflect/Method;", "openMethod", "warnIfOpenMethod", "(Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;Ljava/lang/reflect/Method;)V", "createAndOpen", "closer", "", "warnIfOpen", "", "closeGuardInstance", "Companion", "okhttp" })
public final class CloseGuard
{
    @NotNull
    public static final Companion Companion;
    @Nullable
    private final Method getMethod;
    @Nullable
    private final Method openMethod;
    @Nullable
    private final Method warnIfOpenMethod;
    
    public CloseGuard(@Nullable final Method getMethod, @Nullable final Method openMethod, @Nullable final Method warnIfOpenMethod) {
        this.getMethod = getMethod;
        this.openMethod = openMethod;
        this.warnIfOpenMethod = warnIfOpenMethod;
    }
    
    @Nullable
    public final Object createAndOpen(@NotNull final String closer) {
        Intrinsics.checkNotNullParameter(closer, "closer");
        if (this.getMethod != null) {
            try {
                final Object closeGuardInstance = this.getMethod.invoke(null, new Object[0]);
                final Method openMethod = this.openMethod;
                Intrinsics.checkNotNull(openMethod);
                openMethod.invoke(closeGuardInstance, closer);
                return closeGuardInstance;
            }
            catch (final Exception ex) {}
        }
        return null;
    }
    
    public final boolean warnIfOpen(@Nullable final Object closeGuardInstance) {
        boolean reported = false;
        if (closeGuardInstance != null) {
            try {
                final Method warnIfOpenMethod = this.warnIfOpenMethod;
                Intrinsics.checkNotNull(warnIfOpenMethod);
                warnIfOpenMethod.invoke(closeGuardInstance, new Object[0]);
                reported = true;
            }
            catch (final Exception ex) {}
        }
        return reported;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard$Companion;", "", "()V", "get", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/platform/android/CloseGuard;", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final CloseGuard get() {
            Method getMethod = null;
            Method openMethod = null;
            Method warnIfOpenMethod = null;
            try {
                final Class closeGuardClass = Class.forName("dalvik.system.CloseGuard");
                getMethod = closeGuardClass.getMethod("get", (Class[])new Class[0]);
                openMethod = closeGuardClass.getMethod("open", String.class);
                warnIfOpenMethod = closeGuardClass.getMethod("warnIfOpen", (Class[])new Class[0]);
            }
            catch (final Exception _) {
                getMethod = null;
                openMethod = null;
                warnIfOpenMethod = null;
            }
            return new CloseGuard(getMethod, openMethod, warnIfOpenMethod);
        }
    }
}
