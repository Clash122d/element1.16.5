// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;

@SourceDebugExtension({ "SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,101:1\n5343#2,7:102\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion\n*L\n73#1:102,7\n*E\n" })
public abstract class BinaryVersion
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final int[] numbers;
    private final int major;
    private final int minor;
    private final int patch;
    @NotNull
    private final List<Integer> rest;
    
    public BinaryVersion(@NotNull final int... numbers) {
        Intrinsics.checkNotNullParameter(numbers, "numbers");
        this.numbers = numbers;
        final Integer orNull = ArraysKt___ArraysKt.getOrNull(this.numbers, 0);
        this.major = ((orNull != null) ? orNull : -1);
        final Integer orNull2 = ArraysKt___ArraysKt.getOrNull(this.numbers, 1);
        this.minor = ((orNull2 != null) ? orNull2 : -1);
        final Integer orNull3 = ArraysKt___ArraysKt.getOrNull(this.numbers, 2);
        this.patch = ((orNull3 != null) ? orNull3 : -1);
        List<Integer> rest;
        if (this.numbers.length > 3) {
            if (this.numbers.length > 1024) {
                throw new IllegalArgumentException("BinaryVersion with length more than 1024 are not supported. Provided length " + this.numbers.length + '.');
            }
            rest = CollectionsKt___CollectionsKt.toList((Iterable<? extends Integer>)ArraysKt___ArraysJvmKt.asList(this.numbers).subList(3, this.numbers.length));
        }
        else {
            rest = CollectionsKt__CollectionsKt.emptyList();
        }
        this.rest = rest;
    }
    
    public final int getMajor() {
        return this.major;
    }
    
    public final int getMinor() {
        return this.minor;
    }
    
    @NotNull
    public final int[] toArray() {
        return this.numbers;
    }
    
    protected final boolean isCompatibleTo(@NotNull final BinaryVersion ourVersion) {
        Intrinsics.checkNotNullParameter(ourVersion, "ourVersion");
        return (this.major == 0) ? (ourVersion.major == 0 && this.minor == ourVersion.minor) : (this.major == ourVersion.major && this.minor <= ourVersion.minor);
    }
    
    public final boolean isAtLeast(@NotNull final BinaryVersion version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return this.isAtLeast(version.major, version.minor, version.patch);
    }
    
    public final boolean isAtLeast(final int major, final int minor, final int patch) {
        return this.major > major || (this.major >= major && (this.minor > minor || (this.minor >= minor && this.patch >= patch)));
    }
    
    public final boolean isAtMost(final int major, final int minor, final int patch) {
        return this.major < major || (this.major <= major && (this.minor < minor || (this.minor <= minor && this.patch <= patch)));
    }
    
    @NotNull
    @Override
    public String toString() {
        final int[] $this$takeWhile$iv = this.toArray();
        final int $i$f$takeWhile = 0;
        final ArrayList list$iv = new ArrayList();
        for (int i = 0; i < $this$takeWhile$iv.length; ++i) {
            final int it;
            final int item$iv = it = $this$takeWhile$iv[i];
            final int n = 0;
            if (it == -1) {
                break;
            }
            list$iv.add(item$iv);
        }
        final List versions = list$iv;
        return versions.isEmpty() ? "unknown" : CollectionsKt___CollectionsKt.joinToString$default(versions, ".", null, null, 0, null, null, 62, null);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other != null && Intrinsics.areEqual(this.getClass(), other.getClass()) && this.major == ((BinaryVersion)other).major && this.minor == ((BinaryVersion)other).minor && this.patch == ((BinaryVersion)other).patch && Intrinsics.areEqual(this.rest, ((BinaryVersion)other).rest);
    }
    
    @Override
    public int hashCode() {
        int result = this.major;
        result += 31 * result + this.minor;
        result += 31 * result + this.patch;
        result += 31 * result + this.rest.hashCode();
        return result;
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @SourceDebugExtension({ "SMAP\nBinaryVersion.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,101:1\n1557#2:102\n1628#2,3:103\n37#3,2:106\n*S KotlinDebug\n*F\n+ 1 BinaryVersion.kt\norg/jetbrains/kotlin/metadata/deserialization/BinaryVersion$Companion\n*L\n97#1:102\n97#1:103,3\n98#1:106,2\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
