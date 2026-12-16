// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.internal;

import kotlin.jvm.JvmField;
import kotlin.random.FallbackThreadLocalRandom;
import kotlin.random.Random;
import org.jetbrains.annotations.Nullable;
import kotlin.text.MatchGroup;
import java.util.regex.MatchResult;
import java.util.List;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0013B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\n2\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016¨\u0006\u0014" }, d2 = { "Lkotlin/internal/PlatformImplementations;", "", "<init>", "()V", "addSuppressed", "", "cause", "", "exception", "getSuppressed", "", "getMatchResultNamedGroup", "Lkotlin/text/MatchGroup;", "matchResult", "Ljava/util/regex/MatchResult;", "name", "", "defaultPlatformRandom", "Lkotlin/random/Random;", "ReflectThrowable", "kotlin-stdlib" })
@SourceDebugExtension({ "SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n" })
public class PlatformImplementations
{
    public void addSuppressed(@NotNull final Throwable cause, @NotNull final Throwable exception) {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        final Method addSuppressed = ReflectThrowable.addSuppressed;
        if (addSuppressed != null) {
            addSuppressed.invoke(cause, exception);
        }
    }
    
    @NotNull
    public List<Throwable> getSuppressed(@NotNull final Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        final Method getSuppressed = ReflectThrowable.getSuppressed;
        if (getSuppressed != null) {
            final Object invoke = getSuppressed.invoke(exception, new Object[0]);
            if (invoke != null) {
                final Object it = invoke;
                final int n = 0;
                final List<Throwable> list;
                if ((list = ArraysKt___ArraysJvmKt.asList((Throwable[])it)) != null) {
                    return list;
                }
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
    
    @Nullable
    public MatchGroup getMatchResultNamedGroup(@NotNull final MatchResult matchResult, @NotNull final String name) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        Intrinsics.checkNotNullParameter(name, "name");
        throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
    }
    
    @NotNull
    public Random defaultPlatformRandom() {
        return new FallbackThreadLocalRandom();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007" }, d2 = { "Lkotlin/internal/PlatformImplementations$ReflectThrowable;", "", "<init>", "()V", "addSuppressed", "Ljava/lang/reflect/Method;", "getSuppressed", "kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nPlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformImplementations.kt\nkotlin/internal/PlatformImplementations$ReflectThrowable\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,79:1\n1#2:80\n*E\n" })
    private static final class ReflectThrowable
    {
        @NotNull
        public static final ReflectThrowable INSTANCE;
        @JvmField
        @Nullable
        public static final Method addSuppressed;
        @JvmField
        @Nullable
        public static final Method getSuppressed;
        
        static {
            INSTANCE = new ReflectThrowable();
            final Class throwableClass = Throwable.class;
            final Method[] throwableMethods = throwableClass.getMethods();
            Intrinsics.checkNotNull(throwableMethods);
            final Method[] array = throwableMethods;
            while (true) {
                for (int i = 0; i < array.length; ++i) {
                    Method it;
                    final Method method = it = array[i];
                    final int n = 0;
                    boolean b = false;
                    Label_0091: {
                        if (Intrinsics.areEqual(it.getName(), "addSuppressed")) {
                            final Class<?>[] parameterTypes = it.getParameterTypes();
                            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                            if (Intrinsics.areEqual(ArraysKt___ArraysKt.singleOrNull((Object[])parameterTypes), throwableClass)) {
                                b = true;
                                break Label_0091;
                            }
                        }
                        b = false;
                    }
                    if (b) {
                        final Method addSuppressed2 = method;
                        addSuppressed = addSuppressed2;
                        final Method[] array2 = throwableMethods;
                        while (true) {
                            for (int j = 0; j < array2.length; ++j) {
                                it = array2[j];
                                final int n2 = 0;
                                if (Intrinsics.areEqual(it.getName(), "getSuppressed")) {
                                    final Method getSuppressed2 = it;
                                    getSuppressed = getSuppressed2;
                                    return;
                                }
                            }
                            final Method getSuppressed2 = null;
                            continue;
                        }
                    }
                }
                final Method addSuppressed2 = null;
                continue;
            }
        }
    }
}
