// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.uuid;

import kotlin.text.HexFormat;
import kotlin.text.HexExtensionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import kotlin.ULong;
import kotlin.internal.InlineOnly;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function2;
import kotlin.PublishedApi;
import java.util.Comparator;
import org.jetbrains.annotations.NotNull;
import kotlin.SinceKotlin;
import kotlin.Metadata;
import java.io.Serializable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u0000 #2\u00060\u0001j\u0002`\u0002:\u0001#B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\\\u0010\u000e\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f26\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u0002H\u000f0\u0011H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0014J\\\u0010\u0015\u001a\u0002H\u000f\"\u0004\b\u0000\u0010\u000f26\u0010\u0010\u001a2\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u0016¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0005\u0012\u0004\u0012\u0002H\u000f0\u0011H\u0087\b\u00f8\u0001\u0000\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u0014J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u0006\u0010\u0019\u001a\u00020\u0018J\u0006\u0010\u001a\u001a\u00020\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0096\u0002J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u001fH\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001c\u0010\u0005\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000b\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006$" }, d2 = { "Lkotlin/uuid/Uuid;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "mostSignificantBits", "", "leastSignificantBits", "<init>", "(JJ)V", "getMostSignificantBits$annotations", "()V", "getMostSignificantBits", "()J", "getLeastSignificantBits$annotations", "getLeastSignificantBits", "toLongs", "T", "action", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "toULongs", "Lkotlin/ULong;", "toString", "", "toHexString", "toByteArray", "", "equals", "", "other", "", "hashCode", "", "writeReplace", "Companion", "kotlin-stdlib" })
@SinceKotlin(version = "2.0")
@ExperimentalUuidApi
public final class Uuid implements Serializable
{
    @NotNull
    public static final Companion Companion;
    private final long mostSignificantBits;
    private final long leastSignificantBits;
    @NotNull
    private static final Uuid NIL;
    public static final int SIZE_BYTES = 16;
    public static final int SIZE_BITS = 128;
    @NotNull
    private static final Comparator<Uuid> LEXICAL_ORDER;
    
    public Uuid(final long mostSignificantBits, final long leastSignificantBits) {
        this.mostSignificantBits = mostSignificantBits;
        this.leastSignificantBits = leastSignificantBits;
    }
    
    public final long getMostSignificantBits() {
        return this.mostSignificantBits;
    }
    
    public final long getLeastSignificantBits() {
        return this.leastSignificantBits;
    }
    
    @InlineOnly
    private final <T> T toLongs(final Function2<? super Long, ? super Long, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T)action.invoke(this.getMostSignificantBits(), this.getLeastSignificantBits());
    }
    
    @InlineOnly
    private final <T> T toULongs(final Function2<? super ULong, ? super ULong, ? extends T> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return (T)action.invoke(ULong.box-impl(ULong.constructor-impl(this.getMostSignificantBits())), ULong.box-impl(ULong.constructor-impl(this.getLeastSignificantBits())));
    }
    
    @NotNull
    @Override
    public String toString() {
        final byte[] bytes = new byte[36];
        UuidKt__UuidKt.access$formatBytesInto(this.leastSignificantBits, bytes, 24, 6);
        bytes[23] = 45;
        UuidKt__UuidKt.access$formatBytesInto(this.leastSignificantBits >>> 48, bytes, 19, 2);
        bytes[18] = 45;
        UuidKt__UuidKt.access$formatBytesInto(this.mostSignificantBits, bytes, 14, 2);
        bytes[13] = 45;
        UuidKt__UuidKt.access$formatBytesInto(this.mostSignificantBits >>> 16, bytes, 9, 2);
        bytes[8] = 45;
        UuidKt__UuidKt.access$formatBytesInto(this.mostSignificantBits >>> 32, bytes, 0, 4);
        return StringsKt__StringsJVMKt.decodeToString(bytes);
    }
    
    @NotNull
    public final String toHexString() {
        final byte[] bytes = new byte[32];
        UuidKt__UuidKt.access$formatBytesInto(this.leastSignificantBits, bytes, 16, 8);
        UuidKt__UuidKt.access$formatBytesInto(this.mostSignificantBits, bytes, 0, 8);
        return StringsKt__StringsJVMKt.decodeToString(bytes);
    }
    
    @NotNull
    public final byte[] toByteArray() {
        final byte[] bytes = new byte[16];
        UuidKt__UuidKt.access$toByteArray(this.mostSignificantBits, bytes, 0);
        UuidKt__UuidKt.access$toByteArray(this.leastSignificantBits, bytes, 8);
        return bytes;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof Uuid && this.mostSignificantBits == ((Uuid)other).mostSignificantBits && this.leastSignificantBits == ((Uuid)other).leastSignificantBits);
    }
    
    @Override
    public int hashCode() {
        final long x = this.mostSignificantBits ^ this.leastSignificantBits;
        return (int)(x >> 32) ^ (int)x;
    }
    
    private final Object writeReplace() {
        return UuidKt__UuidJVMKt.serializedUuid(this);
    }
    
    private static final int LEXICAL_ORDER$lambda$0(final Uuid a, final Uuid b) {
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        return (a.mostSignificantBits != b.mostSignificantBits) ? Long.compareUnsigned(ULong.constructor-impl(a.mostSignificantBits), ULong.constructor-impl(b.mostSignificantBits)) : Long.compareUnsigned(ULong.constructor-impl(a.leastSignificantBits), ULong.constructor-impl(b.leastSignificantBits));
    }
    
    public static final /* synthetic */ Uuid access$getNIL$cp() {
        return Uuid.NIL;
    }
    
    public static final /* synthetic */ Comparator access$getLEXICAL_ORDER$cp() {
        return Uuid.LEXICAL_ORDER;
    }
    
    static {
        Companion = new Companion(null);
        NIL = new Uuid(0L, 0L);
        LEXICAL_ORDER = Uuid::LEXICAL_ORDER$lambda$0;
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rJ\u001d\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0018J\u000e\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0018J\u0006\u0010\u001b\u001a\u00020\u0005R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R#\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u001dj\b\u0012\u0004\u0012\u00020\u0005`\u001e¢\u0006\n\n\u0002\u0010!\u001a\u0004\b\u001f\u0010 ¨\u0006\"" }, d2 = { "Lkotlin/uuid/Uuid$Companion;", "", "<init>", "()V", "NIL", "Lkotlin/uuid/Uuid;", "getNIL", "()Lkotlin/uuid/Uuid;", "SIZE_BYTES", "", "SIZE_BITS", "fromLongs", "mostSignificantBits", "", "leastSignificantBits", "fromULongs", "Lkotlin/ULong;", "fromULongs-eb3DHEI", "(JJ)Lkotlin/uuid/Uuid;", "fromByteArray", "byteArray", "", "parse", "uuidString", "", "parseHex", "hexString", "random", "LEXICAL_ORDER", "Ljava/util/Comparator;", "Lkotlin/Comparator;", "getLEXICAL_ORDER", "()Ljava/util/Comparator;", "Ljava/util/Comparator;", "kotlin-stdlib" })
    @SourceDebugExtension({ "SMAP\nUuid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Uuid.kt\nkotlin/uuid/Uuid$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,452:1\n1#2:453\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final Uuid getNIL() {
            return Uuid.access$getNIL$cp();
        }
        
        @NotNull
        public final Uuid fromLongs(final long mostSignificantBits, final long leastSignificantBits) {
            return (mostSignificantBits == 0L && leastSignificantBits == 0L) ? this.getNIL() : new Uuid(mostSignificantBits, leastSignificantBits);
        }
        
        @NotNull
        public final Uuid fromULongs-eb3DHEI(final long mostSignificantBits, final long leastSignificantBits) {
            return this.fromLongs(mostSignificantBits, leastSignificantBits);
        }
        
        @NotNull
        public final Uuid fromByteArray(@NotNull final byte[] byteArray) {
            Intrinsics.checkNotNullParameter(byteArray, "byteArray");
            if (byteArray.length != 16) {
                final int n = 0;
                throw new IllegalArgumentException("Expected exactly 16 bytes".toString());
            }
            return this.fromLongs(UuidKt__UuidKt.access$toLong(byteArray, 0), UuidKt__UuidKt.access$toLong(byteArray, 8));
        }
        
        @NotNull
        public final Uuid parse(@NotNull final String uuidString) {
            Intrinsics.checkNotNullParameter(uuidString, "uuidString");
            if (uuidString.length() != 36) {
                final int n = 0;
                throw new IllegalArgumentException("Expected a 36-char string in the standard uuid format.".toString());
            }
            final long part1 = HexExtensionsKt.hexToLong$default(uuidString, 0, 8, null, 4, null);
            UuidKt__UuidKt.access$checkHyphenAt(uuidString, 8);
            final long part2 = HexExtensionsKt.hexToLong$default(uuidString, 9, 13, null, 4, null);
            UuidKt__UuidKt.access$checkHyphenAt(uuidString, 13);
            final long part3 = HexExtensionsKt.hexToLong$default(uuidString, 14, 18, null, 4, null);
            UuidKt__UuidKt.access$checkHyphenAt(uuidString, 18);
            final long part4 = HexExtensionsKt.hexToLong$default(uuidString, 19, 23, null, 4, null);
            UuidKt__UuidKt.access$checkHyphenAt(uuidString, 23);
            final long part5 = HexExtensionsKt.hexToLong$default(uuidString, 24, 36, null, 4, null);
            final long msb = part1 << 32 | part2 << 16 | part3;
            final long lsb = part4 << 48 | part5;
            return this.fromLongs(msb, lsb);
        }
        
        @NotNull
        public final Uuid parseHex(@NotNull final String hexString) {
            Intrinsics.checkNotNullParameter(hexString, "hexString");
            if (hexString.length() != 32) {
                final int n = 0;
                throw new IllegalArgumentException("Expected a 32-char hexadecimal string.".toString());
            }
            final long msb = HexExtensionsKt.hexToLong$default(hexString, 0, 16, null, 4, null);
            final long lsb = HexExtensionsKt.hexToLong$default(hexString, 16, 32, null, 4, null);
            return this.fromLongs(msb, lsb);
        }
        
        @NotNull
        public final Uuid random() {
            return UuidKt__UuidJVMKt.secureRandomUuid();
        }
        
        @NotNull
        public final Comparator<Uuid> getLEXICAL_ORDER() {
            return Uuid.access$getLEXICAL_ORDER$cp();
        }
    }
}
