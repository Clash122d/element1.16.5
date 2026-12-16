// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.internal.jdk8;

import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.jdk8.PlatformThreadLocalRandom;
import kotlin.random.Random;
import org.jetbrains.annotations.Nullable;
import kotlin.ranges.IntRange;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatchGroup;
import org.jetbrains.annotations.NotNull;
import java.util.regex.MatchResult;
import kotlin.Metadata;
import kotlin.internal.jdk7.JDK7PlatformImplementations;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0002J\u001a\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016¨\u0006\u0011" }, d2 = { "Lkotlin/internal/jdk8/JDK8PlatformImplementations;", "Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "<init>", "()V", "sdkIsNullOrAtLeast", "", "version", "", "getMatchResultNamedGroup", "Lkotlin/text/MatchGroup;", "matchResult", "Ljava/util/regex/MatchResult;", "name", "", "defaultPlatformRandom", "Lkotlin/random/Random;", "ReflectSdkVersion", "kotlin-stdlib-jdk8" })
public class JDK8PlatformImplementations extends JDK7PlatformImplementations
{
    private final boolean sdkIsNullOrAtLeast(final int version) {
        return ReflectSdkVersion.sdkVersion == null || ReflectSdkVersion.sdkVersion >= version;
    }
    
    @Nullable
    @Override
    public MatchGroup getMatchResultNamedGroup(@NotNull final MatchResult matchResult, @NotNull final String name) {
        Intrinsics.checkNotNullParameter(matchResult, "matchResult");
        Intrinsics.checkNotNullParameter(name, "name");
        final Matcher matcher2 = (matchResult instanceof Matcher) ? ((Matcher)matchResult) : null;
        if (matcher2 == null) {
            throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
        }
        final Matcher matcher = matcher2;
        final IntRange range = new IntRange(matcher.start(name), matcher.end(name) - 1);
        MatchGroup matchGroup;
        if (range.getStart() >= 0) {
            final String group;
            matchGroup = new MatchGroup(group, range);
            group = matcher.group(name);
            Intrinsics.checkNotNullExpressionValue(group, "group(...)");
        }
        else {
            matchGroup = null;
        }
        return matchGroup;
    }
    
    @NotNull
    @Override
    public Random defaultPlatformRandom() {
        return this.sdkIsNullOrAtLeast(34) ? new PlatformThreadLocalRandom() : super.defaultPlatformRandom();
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c2\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0004\n\u0002\u0010\u0006¨\u0006\u0007" }, d2 = { "Lkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion;", "", "<init>", "()V", "sdkVersion", "", "Ljava/lang/Integer;", "kotlin-stdlib-jdk8" })
    @SourceDebugExtension({ "SMAP\nJDK8PlatformImplementations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JDK8PlatformImplementations.kt\nkotlin/internal/jdk8/JDK8PlatformImplementations$ReflectSdkVersion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n" })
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
