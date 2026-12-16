// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.internal;

import xyz.jpenilla.announcerplus.lib.kotlin.internal.jdk8.JDK8PlatformImplementations;
import xyz.jpenilla.announcerplus.lib.kotlin.SinceKotlin;
import xyz.jpenilla.announcerplus.lib.kotlin.PublishedApi;
import xyz.jpenilla.announcerplus.lib.kotlin.KotlinVersion;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmField;
import xyz.jpenilla.announcerplus.lib.kotlin.Metadata;

@Metadata(mv = { 1, 9, 0 }, k = 2, xi = 48, d1 = { "\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\u001a \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005H\u0001\u001a\"\u0010\b\u001a\u0002H\t\"\n\b\u0000\u0010\t\u0018\u0001*\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0083\b¢\u0006\u0002\u0010\f\"\u0010\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "IMPLEMENTATIONS", "Lxyz/jpenilla/announcerplus/lib/kotlin/internal/PlatformImplementations;", "apiVersionIsAtLeast", "", "major", "", "minor", "patch", "castToBaseType", "T", "", "instance", "(Ljava/lang/Object;)Ljava/lang/Object;", "xyz.jpenilla.announcerplus.lib.kotlin-stdlib" })
public final class PlatformImplementationsKt
{
    @JvmField
    @NotNull
    public static final PlatformImplementations IMPLEMENTATIONS;
    
    @PublishedApi
    @SinceKotlin(version = "1.2")
    public static final boolean apiVersionIsAtLeast(final int major, final int minor, final int patch) {
        return KotlinVersion.CURRENT.isAtLeast(major, minor, patch);
    }
    
    static {
        final JDK8PlatformImplementations jdk8PlatformImplementations = new JDK8PlatformImplementations();
        PlatformImplementations implementations;
        try {
            implementations = jdk8PlatformImplementations;
        }
        catch (final ClassCastException ex) {
            final ClassLoader classLoader = jdk8PlatformImplementations.getClass().getClassLoader();
            final ClassLoader classLoader2 = PlatformImplementations.class.getClassLoader();
            if (!Intrinsics.areEqual(classLoader, classLoader2)) {
                throw new ClassNotFoundException("Instance class was loaded from a different classloader: " + classLoader + ", base type classloader: " + classLoader2, ex);
            }
            throw ex;
        }
        IMPLEMENTATIONS = implementations;
    }
}
