// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.internal.jdk7;

import org.jetbrains.annotations.Nullable;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import kotlin.internal.PlatformImplementations;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010\f\u001a\u00020\u000bH\u0016¨\u0006\u0010" }, d2 = { "Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "Lkotlin/internal/PlatformImplementations;", "<init>", "()V", "sdkIsNullOrAtLeast", "", "version", "", "addSuppressed", "", "cause", "", "exception", "getSuppressed", "", "ReflectSdkVersion", "kotlin-stdlib-jdk7" })
public class JDK7PlatformImplementations extends PlatformImplementations
{
    private final boolean sdkIsNullOrAtLeast(final int version) {
        return ReflectSdkVersion.sdkVersion == null || ReflectSdkVersion.sdkVersion >= version;
    }
    
    @Override
    public void addSuppressed(@NotNull final Throwable cause, @NotNull final Throwable exception) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (this.sdkIsNullOrAtLeast(19)) {
            cause.addSuppressed(exception);
        }
        else {
            super.addSuppressed(cause, exception);
        }
    }
    
    @NotNull
    @Override
    public List<Throwable> getSuppressed(@NotNull final Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        List<Throwable> list;
        if (this.sdkIsNullOrAtLeast(19)) {
            final Throwable[] suppressed = exception.getSuppressed();
            Intrinsics.checkNotNullExpressionValue(suppressed, "getSuppressed(...)");
            list = ArraysKt___ArraysJvmKt.asList(suppressed);
        }
        else {
            list = super.getSuppressed(exception);
        }
        return list;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion;", "", "<init>", "()V", "sdkVersion", "", "Ljava/lang/Integer;", "kotlin-stdlib-jdk7" })
    @SourceDebugExtension({ "SMAP\nJDK7PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK7PlatformImplementations.kt\nkotlin/internal/jdk7/JDK7PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,38:1\n1#2:39\n*E\n" })
    private static final class ReflectSdkVersion
    {
        @NotNull
        public static final ReflectSdkVersion INSTANCE;
        @JvmField
        @Nullable
        public static final Integer sdkVersion;
        
        static {
            INSTANCE = new ReflectSdkVersion();
            Integer n;
            try {
                final Object value = Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null);
                n = ((value instanceof Integer) ? ((Integer)value) : null);
            }
            catch (final Throwable e) {
                n = null;
            }
            final Integer n2 = n;
            Integer sdkVersion2;
            if (n2 != null) {
                final Integer n3 = n2;
                final int it = n3.intValue();
                final int n4 = 0;
                sdkVersion2 = ((it > 0) ? n3 : null);
            }
            else {
                sdkVersion2 = null;
            }
            sdkVersion = sdkVersion2;
        }
    }
}
