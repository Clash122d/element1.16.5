// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import kotlin.jvm.internal.DefaultConstructorMarker;
import java.util.Objects;
import java.util.Arrays;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLSocket;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import java.util.List;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 $2\u00020\u0001:\u0002#$B7\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\tJ\u001d\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0000¢\u0006\u0002\b\u0017J\u0015\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH\u0007¢\u0006\u0002\b\u0018J\u0013\u0010\u0019\u001a\u00020\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\u000e\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0015J\u0018\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0003H\u0002J\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b J\u0015\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000bH\u0007¢\u0006\u0002\b!J\b\u0010\"\u001a\u00020\u0007H\u0016R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\rR\u0018\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000eR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\u0018\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000e¨\u0006%" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "", "isTls", "", "supportsTlsExtensions", "cipherSuitesAsString", "", "", "tlsVersionsAsString", "(ZZ[Ljava/lang/String;[Ljava/lang/String;)V", "cipherSuites", "", "Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "()Ljava/util/List;", "[Ljava/lang/String;", "()Z", "tlsVersions", "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "apply", "", "sslSocket", "Ljavax/net/ssl/SSLSocket;", "isFallback", "apply$okhttp", "-deprecated_cipherSuites", "equals", "other", "hashCode", "", "isCompatible", "socket", "supportedSpec", "-deprecated_supportsTlsExtensions", "-deprecated_tlsVersions", "toString", "Builder", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nConnectionSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,350:1\n11065#2:351\n11400#2,3:352\n11065#2:355\n11400#2,3:356\n*S KotlinDebug\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec\n*L\n59#1:351\n59#1:352,3\n75#1:355\n75#1:356,3\n*E\n" })
public final class ConnectionSpec
{
    @NotNull
    public static final Companion Companion;
    private final boolean isTls;
    private final boolean supportsTlsExtensions;
    @Nullable
    private final String[] cipherSuitesAsString;
    @Nullable
    private final String[] tlsVersionsAsString;
    @NotNull
    private static final CipherSuite[] RESTRICTED_CIPHER_SUITES;
    @NotNull
    private static final CipherSuite[] APPROVED_CIPHER_SUITES;
    @JvmField
    @NotNull
    public static final ConnectionSpec RESTRICTED_TLS;
    @JvmField
    @NotNull
    public static final ConnectionSpec MODERN_TLS;
    @JvmField
    @NotNull
    public static final ConnectionSpec COMPATIBLE_TLS;
    @JvmField
    @NotNull
    public static final ConnectionSpec CLEARTEXT;
    
    public ConnectionSpec(final boolean isTls, final boolean supportsTlsExtensions, @Nullable final String[] cipherSuitesAsString, @Nullable final String[] tlsVersionsAsString) {
        this.isTls = isTls;
        this.supportsTlsExtensions = supportsTlsExtensions;
        this.cipherSuitesAsString = cipherSuitesAsString;
        this.tlsVersionsAsString = tlsVersionsAsString;
    }
    
    @JvmName(name = "isTls")
    public final boolean isTls() {
        return this.isTls;
    }
    
    @JvmName(name = "supportsTlsExtensions")
    public final boolean supportsTlsExtensions() {
        return this.supportsTlsExtensions;
    }
    
    @JvmName(name = "cipherSuites")
    @Nullable
    public final List<CipherSuite> cipherSuites() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec.cipherSuitesAsString:[Ljava/lang/String;
        //     4: dup            
        //     5: ifnull          99
        //     8: astore_1        /* $this$map$iv */
        //     9: iconst_0       
        //    10: istore_2        /* $i$f$map */
        //    11: aload_1         /* $this$map$iv */
        //    12: astore_3       
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_1         /* $this$map$iv */
        //    18: arraylength    
        //    19: invokespecial   java/util/ArrayList.<init>:(I)V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$mapTo
        //    30: iconst_0       
        //    31: istore          6
        //    33: aload_3         /* $this$mapTo$iv$iv */
        //    34: arraylength    
        //    35: istore          7
        //    37: iload           6
        //    39: iload           7
        //    41: if_icmpge       84
        //    44: aload_3         /* $this$mapTo$iv$iv */
        //    45: iload           6
        //    47: aaload         
        //    48: astore          item$iv$iv
        //    50: aload           destination$iv$iv
        //    52: aload           item$iv$iv
        //    54: astore          9
        //    56: astore          11
        //    58: iconst_0       
        //    59: istore          $i$a$-map-ConnectionSpec$cipherSuites$1
        //    61: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/CipherSuite.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite$Companion;
        //    64: aload           it
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/CipherSuite$Companion.forJavaName:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;
        //    69: aload           11
        //    71: swap           
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: iinc            6, 1
        //    81: goto            37
        //    84: aload           destination$iv$iv
        //    86: checkcast       Ljava/util/List;
        //    89: nop            
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    96: goto            101
        //    99: pop            
        //   100: aconst_null    
        //   101: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;>;
        //    StackMapTable: 00 04 FF 00 25 00 08 07 00 02 07 00 63 01 07 00 63 07 00 62 01 01 01 00 00 2E FF 00 0E 00 01 07 00 02 00 01 07 00 63 41 07 00 70
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cipherSuites", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cipherSuites")
    @Nullable
    @java.lang.Deprecated
    public final List<CipherSuite> -deprecated_cipherSuites() {
        return this.cipherSuites();
    }
    
    @JvmName(name = "tlsVersions")
    @Nullable
    public final List<TlsVersion> tlsVersions() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec.tlsVersionsAsString:[Ljava/lang/String;
        //     4: dup            
        //     5: ifnull          99
        //     8: astore_1        /* $this$map$iv */
        //     9: iconst_0       
        //    10: istore_2        /* $i$f$map */
        //    11: aload_1         /* $this$map$iv */
        //    12: astore_3       
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_1         /* $this$map$iv */
        //    18: arraylength    
        //    19: invokespecial   java/util/ArrayList.<init>:(I)V
        //    22: checkcast       Ljava/util/Collection;
        //    25: astore          destination$iv$iv
        //    27: iconst_0       
        //    28: istore          $i$f$mapTo
        //    30: iconst_0       
        //    31: istore          6
        //    33: aload_3         /* $this$mapTo$iv$iv */
        //    34: arraylength    
        //    35: istore          7
        //    37: iload           6
        //    39: iload           7
        //    41: if_icmpge       84
        //    44: aload_3         /* $this$mapTo$iv$iv */
        //    45: iload           6
        //    47: aaload         
        //    48: astore          item$iv$iv
        //    50: aload           destination$iv$iv
        //    52: aload           item$iv$iv
        //    54: astore          9
        //    56: astore          11
        //    58: iconst_0       
        //    59: istore          $i$a$-map-ConnectionSpec$tlsVersions$1
        //    61: getstatic       ru/elementcraft/commons/__libraries__/okhttp3/TlsVersion.Companion:Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion$Companion;
        //    64: aload           it
        //    66: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/TlsVersion$Companion.forJavaName:(Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;
        //    69: aload           11
        //    71: swap           
        //    72: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    77: pop            
        //    78: iinc            6, 1
        //    81: goto            37
        //    84: aload           destination$iv$iv
        //    86: checkcast       Ljava/util/List;
        //    89: nop            
        //    90: checkcast       Ljava/lang/Iterable;
        //    93: invokestatic    kotlin/collections/CollectionsKt.toList:(Ljava/lang/Iterable;)Ljava/util/List;
        //    96: goto            101
        //    99: pop            
        //   100: aconst_null    
        //   101: areturn        
        //    Signature:
        //  ()Ljava/util/List<Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;>;
        //    StackMapTable: 00 04 FF 00 25 00 08 07 00 02 07 00 63 01 07 00 63 07 00 62 01 01 01 00 00 2E FF 00 0E 00 01 07 00 02 00 01 07 00 63 41 07 00 70
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "tlsVersions", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_tlsVersions")
    @Nullable
    @java.lang.Deprecated
    public final List<TlsVersion> -deprecated_tlsVersions() {
        return this.tlsVersions();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "supportsTlsExtensions", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_supportsTlsExtensions")
    @java.lang.Deprecated
    public final boolean -deprecated_supportsTlsExtensions() {
        return this.supportsTlsExtensions;
    }
    
    public final void apply$okhttp(@NotNull final SSLSocket sslSocket, final boolean isFallback) {
        Intrinsics.checkNotNullParameter(sslSocket, "sslSocket");
        final ConnectionSpec specToApply = this.supportedSpec(sslSocket, isFallback);
        if (specToApply.tlsVersions() != null) {
            sslSocket.setEnabledProtocols(specToApply.tlsVersionsAsString);
        }
        if (specToApply.cipherSuites() != null) {
            sslSocket.setEnabledCipherSuites(specToApply.cipherSuitesAsString);
        }
    }
    
    private final ConnectionSpec supportedSpec(final SSLSocket sslSocket, final boolean isFallback) {
        String[] array;
        if (this.cipherSuitesAsString != null) {
            final String[] enabledCipherSuites = sslSocket.getEnabledCipherSuites();
            Intrinsics.checkNotNullExpressionValue(enabledCipherSuites, "sslSocket.enabledCipherSuites");
            array = Util.intersect(enabledCipherSuites, this.cipherSuitesAsString, CipherSuite.Companion.getORDER_BY_NAME$okhttp());
        }
        else {
            array = sslSocket.getEnabledCipherSuites();
        }
        String[] cipherSuitesIntersection = array;
        String[] array2;
        if (this.tlsVersionsAsString != null) {
            final String[] enabledProtocols = sslSocket.getEnabledProtocols();
            Intrinsics.checkNotNullExpressionValue(enabledProtocols, "sslSocket.enabledProtocols");
            array2 = Util.intersect(enabledProtocols, this.tlsVersionsAsString, ComparisonsKt__ComparisonsKt.naturalOrder());
        }
        else {
            array2 = sslSocket.getEnabledProtocols();
        }
        final String[] tlsVersionsIntersection = array2;
        final String[] supportedCipherSuites = sslSocket.getSupportedCipherSuites();
        Intrinsics.checkNotNullExpressionValue(supportedCipherSuites, "supportedCipherSuites");
        final int indexOfFallbackScsv = Util.indexOf(supportedCipherSuites, "TLS_FALLBACK_SCSV", CipherSuite.Companion.getORDER_BY_NAME$okhttp());
        if (isFallback && indexOfFallbackScsv != -1) {
            final String[] array3 = cipherSuitesIntersection;
            Intrinsics.checkNotNullExpressionValue(array3, "cipherSuitesIntersection");
            final String s = supportedCipherSuites[indexOfFallbackScsv];
            Intrinsics.checkNotNullExpressionValue(s, "supportedCipherSuites[indexOfFallbackScsv]");
            cipherSuitesIntersection = Util.concat(array3, s);
        }
        final Builder builder = new Builder(this);
        final String[] value = cipherSuitesIntersection;
        Intrinsics.checkNotNullExpressionValue(value, "cipherSuitesIntersection");
        final String[] original = value;
        final Builder cipherSuites = builder.cipherSuites((String[])Arrays.copyOf(original, original.length));
        Intrinsics.checkNotNullExpressionValue(tlsVersionsIntersection, "tlsVersionsIntersection");
        final String[] original2 = tlsVersionsIntersection;
        return cipherSuites.tlsVersions((String[])Arrays.copyOf(original2, original2.length)).build();
    }
    
    public final boolean isCompatible(@NotNull final SSLSocket socket) {
        Intrinsics.checkNotNullParameter(socket, "socket");
        return this.isTls && (this.tlsVersionsAsString == null || Util.hasIntersection(this.tlsVersionsAsString, socket.getEnabledProtocols(), ComparisonsKt__ComparisonsKt.naturalOrder())) && (this.cipherSuitesAsString == null || Util.hasIntersection(this.cipherSuitesAsString, socket.getEnabledCipherSuites(), CipherSuite.Companion.getORDER_BY_NAME$okhttp()));
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (!(other instanceof ConnectionSpec)) {
            return false;
        }
        if (other == this) {
            return true;
        }
        if (this.isTls != ((ConnectionSpec)other).isTls) {
            return false;
        }
        if (this.isTls) {
            if (!Arrays.equals(this.cipherSuitesAsString, ((ConnectionSpec)other).cipherSuitesAsString)) {
                return false;
            }
            if (!Arrays.equals(this.tlsVersionsAsString, ((ConnectionSpec)other).tlsVersionsAsString)) {
                return false;
            }
            if (this.supportsTlsExtensions != ((ConnectionSpec)other).supportsTlsExtensions) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        if (this.isTls) {
            final int n = 31 * result;
            final String[] cipherSuitesAsString = this.cipherSuitesAsString;
            result = n + ((cipherSuitesAsString != null) ? Arrays.hashCode(cipherSuitesAsString) : 0);
            final int n2 = 31 * result;
            final String[] tlsVersionsAsString = this.tlsVersionsAsString;
            result = n2 + ((tlsVersionsAsString != null) ? Arrays.hashCode(tlsVersionsAsString) : 0);
            result = 31 * result + (this.supportsTlsExtensions ? 0 : 1);
        }
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        if (!this.isTls) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + Objects.toString(this.cipherSuites(), "[all enabled]") + ", tlsVersions=" + Objects.toString(this.tlsVersions(), "[all enabled]") + ", supportsTlsExtensions=" + this.supportsTlsExtensions + ')';
    }
    
    public static final /* synthetic */ String[] access$getCipherSuitesAsString$p(final ConnectionSpec $this) {
        return $this.cipherSuitesAsString;
    }
    
    public static final /* synthetic */ String[] access$getTlsVersionsAsString$p(final ConnectionSpec $this) {
        return $this.tlsVersionsAsString;
    }
    
    static {
        Companion = new Companion(null);
        RESTRICTED_CIPHER_SUITES = new CipherSuite[] { CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256 };
        APPROVED_CIPHER_SUITES = new CipherSuite[] { CipherSuite.TLS_AES_128_GCM_SHA256, CipherSuite.TLS_AES_256_GCM_SHA384, CipherSuite.TLS_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_RSA_WITH_AES_128_CBC_SHA, CipherSuite.TLS_RSA_WITH_AES_256_CBC_SHA, CipherSuite.TLS_RSA_WITH_3DES_EDE_CBC_SHA };
        final Builder builder = new Builder(true);
        final CipherSuite[] restricted_CIPHER_SUITES = ConnectionSpec.RESTRICTED_CIPHER_SUITES;
        RESTRICTED_TLS = builder.cipherSuites((CipherSuite[])Arrays.copyOf(restricted_CIPHER_SUITES, restricted_CIPHER_SUITES.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).supportsTlsExtensions(true).build();
        final Builder builder2 = new Builder(true);
        final CipherSuite[] approved_CIPHER_SUITES = ConnectionSpec.APPROVED_CIPHER_SUITES;
        MODERN_TLS = builder2.cipherSuites((CipherSuite[])Arrays.copyOf(approved_CIPHER_SUITES, approved_CIPHER_SUITES.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2).supportsTlsExtensions(true).build();
        final Builder builder3 = new Builder(true);
        final CipherSuite[] approved_CIPHER_SUITES2 = ConnectionSpec.APPROVED_CIPHER_SUITES;
        COMPATIBLE_TLS = builder3.cipherSuites((CipherSuite[])Arrays.copyOf(approved_CIPHER_SUITES2, approved_CIPHER_SUITES2.length)).tlsVersions(TlsVersion.TLS_1_3, TlsVersion.TLS_1_2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0).supportsTlsExtensions(true).build();
        CLEARTEXT = new Builder(false).build();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0006\u0010\u0019\u001a\u00020\u0000J\u0006\u0010\u001a\u001a\u00020\u0000J\u0006\u0010\u001b\u001a\u00020\u0006J\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0002\u0010\u001cJ\u001f\u0010\b\u001a\u00020\u00002\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\t\"\u00020\u001d¢\u0006\u0002\u0010\u001eJ\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u0003H\u0007J\u001f\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\t\"\u00020\n¢\u0006\u0002\u0010\u001cJ\u001f\u0010\u0016\u001a\u00020\u00002\u0012\u0010\u0016\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001f0\t\"\u00020\u001f¢\u0006\u0002\u0010 R$\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0012\"\u0004\b\u0015\u0010\u0004R$\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tX\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0017\u0010\f\"\u0004\b\u0018\u0010\u000e¨\u0006!" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder;", "", "tls", "", "(Z)V", "connectionSpec", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "(Lokhttp3/ConnectionSpec;)V", "cipherSuites", "", "", "getCipherSuites$okhttp", "()[Ljava/lang/String;", "setCipherSuites$okhttp", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "supportsTlsExtensions", "getSupportsTlsExtensions$okhttp", "()Z", "setSupportsTlsExtensions$okhttp", "getTls$okhttp", "setTls$okhttp", "tlsVersions", "getTlsVersions$okhttp", "setTlsVersions$okhttp", "allEnabledCipherSuites", "allEnabledTlsVersions", "build", "([Ljava/lang/String;)Lokhttp3/ConnectionSpec$Builder;", "Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "([Lokhttp3/CipherSuite;)Lokhttp3/ConnectionSpec$Builder;", "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "([Lokhttp3/TlsVersion;)Lokhttp3/ConnectionSpec$Builder;", "okhttp" })
    @SourceDebugExtension({ "SMAP\nConnectionSpec.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,350:1\n1#2:351\n11065#3:352\n11400#3,3:353\n11065#3:358\n11400#3,3:359\n37#4,2:356\n37#4,2:362\n*S KotlinDebug\n*F\n+ 1 ConnectionSpec.kt\nokhttp3/ConnectionSpec$Builder\n*L\n225#1:352\n225#1:353,3\n244#1:358\n244#1:359,3\n225#1:356,2\n244#1:362,2\n*E\n" })
    public static final class Builder
    {
        private boolean tls;
        @Nullable
        private String[] cipherSuites;
        @Nullable
        private String[] tlsVersions;
        private boolean supportsTlsExtensions;
        
        public final boolean getTls$okhttp() {
            return this.tls;
        }
        
        public final void setTls$okhttp(final boolean <set-?>) {
            this.tls = <set-?>;
        }
        
        @Nullable
        public final String[] getCipherSuites$okhttp() {
            return this.cipherSuites;
        }
        
        public final void setCipherSuites$okhttp(@Nullable final String[] <set-?>) {
            this.cipherSuites = <set-?>;
        }
        
        @Nullable
        public final String[] getTlsVersions$okhttp() {
            return this.tlsVersions;
        }
        
        public final void setTlsVersions$okhttp(@Nullable final String[] <set-?>) {
            this.tlsVersions = <set-?>;
        }
        
        public final boolean getSupportsTlsExtensions$okhttp() {
            return this.supportsTlsExtensions;
        }
        
        public final void setSupportsTlsExtensions$okhttp(final boolean <set-?>) {
            this.supportsTlsExtensions = <set-?>;
        }
        
        public Builder(final boolean tls) {
            this.tls = tls;
        }
        
        public Builder(@NotNull final ConnectionSpec connectionSpec) {
            Intrinsics.checkNotNullParameter(connectionSpec, "connectionSpec");
            this.tls = connectionSpec.isTls();
            this.cipherSuites = ConnectionSpec.access$getCipherSuitesAsString$p(connectionSpec);
            this.tlsVersions = ConnectionSpec.access$getTlsVersionsAsString$p(connectionSpec);
            this.supportsTlsExtensions = connectionSpec.supportsTlsExtensions();
        }
        
        @NotNull
        public final Builder allEnabledCipherSuites() {
            final Builder $this$allEnabledCipherSuites_u24lambda_u241 = this;
            final int n = 0;
            if (!$this$allEnabledCipherSuites_u24lambda_u241.tls) {
                final int n2 = 0;
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            $this$allEnabledCipherSuites_u24lambda_u241.cipherSuites = null;
            return this;
        }
        
        @NotNull
        public final Builder cipherSuites(@NotNull final CipherSuite... cipherSuites) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "cipherSuites"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder;
            //    10: astore_2        /* $this$cipherSuites_u24lambda_u244 */
            //    11: iconst_0       
            //    12: istore_3        /* $i$a$-apply-ConnectionSpec$Builder$cipherSuites$1 */
            //    13: aload_2         /* $this$cipherSuites_u24lambda_u244 */
            //    14: getfield        ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder.tls:Z
            //    17: ifne            40
            //    20: iconst_0       
            //    21: istore          $i$a$-require-ConnectionSpec$Builder$cipherSuites$1$1
            //    23: ldc             "no cipher suites for cleartext connections"
            //    25: astore          null
            //    27: new             Ljava/lang/IllegalArgumentException;
            //    30: dup            
            //    31: aload           4
            //    33: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    36: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //    39: athrow         
            //    40: aload_1         /* cipherSuites */
            //    41: astore          $this$map$iv
            //    43: iconst_0       
            //    44: istore          $i$f$map
            //    46: aload           $this$map$iv
            //    48: astore          6
            //    50: new             Ljava/util/ArrayList;
            //    53: dup            
            //    54: aload           $this$map$iv
            //    56: arraylength    
            //    57: invokespecial   java/util/ArrayList.<init>:(I)V
            //    60: checkcast       Ljava/util/Collection;
            //    63: astore          destination$iv$iv
            //    65: iconst_0       
            //    66: istore          $i$f$mapTo
            //    68: iconst_0       
            //    69: istore          9
            //    71: aload           $this$mapTo$iv$iv
            //    73: arraylength    
            //    74: istore          10
            //    76: iload           9
            //    78: iload           10
            //    80: if_icmpge       121
            //    83: aload           $this$mapTo$iv$iv
            //    85: iload           9
            //    87: aaload         
            //    88: astore          item$iv$iv
            //    90: aload           destination$iv$iv
            //    92: aload           item$iv$iv
            //    94: astore          12
            //    96: astore          13
            //    98: iconst_0       
            //    99: istore          $i$a$-map-ConnectionSpec$Builder$cipherSuites$1$strings$1
            //   101: aload           it
            //   103: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/CipherSuite.javaName:()Ljava/lang/String;
            //   106: aload           13
            //   108: swap           
            //   109: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   114: pop            
            //   115: iinc            9, 1
            //   118: goto            76
            //   121: aload           destination$iv$iv
            //   123: checkcast       Ljava/util/List;
            //   126: nop            
            //   127: checkcast       Ljava/util/Collection;
            //   130: astore          4
            //   132: nop            
            //   133: iconst_0       
            //   134: istore          $i$f$toTypedArray
            //   136: aload           $this$toTypedArray$iv
            //   138: astore          thisCollection$iv
            //   140: aload           thisCollection$iv
            //   142: iconst_0       
            //   143: anewarray       Ljava/lang/String;
            //   146: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //   151: checkcast       [Ljava/lang/String;
            //   154: astore          strings
            //   156: aload_2         /* $this$cipherSuites_u24lambda_u244 */
            //   157: aload           strings
            //   159: aload           strings
            //   161: arraylength    
            //   162: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   165: checkcast       [Ljava/lang/String;
            //   168: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder.cipherSuites:([Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder;
            //   171: areturn        
            //    StackMapTable: 00 03 FD 00 28 07 00 02 01 FF 00 23 00 0B 07 00 02 07 00 75 07 00 02 01 07 00 75 01 07 00 75 07 00 73 01 01 01 00 00 2C
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        public final Builder cipherSuites(@NotNull final String... cipherSuites) {
            Intrinsics.checkNotNullParameter(cipherSuites, "cipherSuites");
            final Builder $this$cipherSuites_u24lambda_u247 = this;
            final int n = 0;
            if (!$this$cipherSuites_u24lambda_u247.tls) {
                final int n2 = 0;
                throw new IllegalArgumentException("no cipher suites for cleartext connections".toString());
            }
            if (cipherSuites.length == 0) {
                final int n3 = 0;
                throw new IllegalArgumentException("At least one cipher suite is required".toString());
            }
            $this$cipherSuites_u24lambda_u247.cipherSuites = cipherSuites.clone();
            return this;
        }
        
        @NotNull
        public final Builder allEnabledTlsVersions() {
            final Builder $this$allEnabledTlsVersions_u24lambda_u249 = this;
            final int n = 0;
            if (!$this$allEnabledTlsVersions_u24lambda_u249.tls) {
                final int n2 = 0;
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            $this$allEnabledTlsVersions_u24lambda_u249.tlsVersions = null;
            return this;
        }
        
        @NotNull
        public final Builder tlsVersions(@NotNull final TlsVersion... tlsVersions) {
            // 
            // This method could not be decompiled.
            // 
            // Original Bytecode:
            // 
            //     1: ldc             "tlsVersions"
            //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
            //     6: aload_0         /* this */
            //     7: checkcast       Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder;
            //    10: astore_2        /* $this$tlsVersions_u24lambda_u2412 */
            //    11: iconst_0       
            //    12: istore_3        /* $i$a$-apply-ConnectionSpec$Builder$tlsVersions$1 */
            //    13: aload_2         /* $this$tlsVersions_u24lambda_u2412 */
            //    14: getfield        ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder.tls:Z
            //    17: ifne            40
            //    20: iconst_0       
            //    21: istore          $i$a$-require-ConnectionSpec$Builder$tlsVersions$1$1
            //    23: ldc             "no TLS versions for cleartext connections"
            //    25: astore          null
            //    27: new             Ljava/lang/IllegalArgumentException;
            //    30: dup            
            //    31: aload           4
            //    33: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
            //    36: invokespecial   java/lang/IllegalArgumentException.<init>:(Ljava/lang/String;)V
            //    39: athrow         
            //    40: aload_1         /* tlsVersions */
            //    41: astore          $this$map$iv
            //    43: iconst_0       
            //    44: istore          $i$f$map
            //    46: aload           $this$map$iv
            //    48: astore          6
            //    50: new             Ljava/util/ArrayList;
            //    53: dup            
            //    54: aload           $this$map$iv
            //    56: arraylength    
            //    57: invokespecial   java/util/ArrayList.<init>:(I)V
            //    60: checkcast       Ljava/util/Collection;
            //    63: astore          destination$iv$iv
            //    65: iconst_0       
            //    66: istore          $i$f$mapTo
            //    68: iconst_0       
            //    69: istore          9
            //    71: aload           $this$mapTo$iv$iv
            //    73: arraylength    
            //    74: istore          10
            //    76: iload           9
            //    78: iload           10
            //    80: if_icmpge       121
            //    83: aload           $this$mapTo$iv$iv
            //    85: iload           9
            //    87: aaload         
            //    88: astore          item$iv$iv
            //    90: aload           destination$iv$iv
            //    92: aload           item$iv$iv
            //    94: astore          12
            //    96: astore          13
            //    98: iconst_0       
            //    99: istore          $i$a$-map-ConnectionSpec$Builder$tlsVersions$1$strings$1
            //   101: aload           it
            //   103: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/TlsVersion.javaName:()Ljava/lang/String;
            //   106: aload           13
            //   108: swap           
            //   109: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
            //   114: pop            
            //   115: iinc            9, 1
            //   118: goto            76
            //   121: aload           destination$iv$iv
            //   123: checkcast       Ljava/util/List;
            //   126: nop            
            //   127: checkcast       Ljava/util/Collection;
            //   130: astore          4
            //   132: nop            
            //   133: iconst_0       
            //   134: istore          $i$f$toTypedArray
            //   136: aload           $this$toTypedArray$iv
            //   138: astore          thisCollection$iv
            //   140: aload           thisCollection$iv
            //   142: iconst_0       
            //   143: anewarray       Ljava/lang/String;
            //   146: invokeinterface java/util/Collection.toArray:([Ljava/lang/Object;)[Ljava/lang/Object;
            //   151: checkcast       [Ljava/lang/String;
            //   154: astore          strings
            //   156: aload_2         /* $this$tlsVersions_u24lambda_u2412 */
            //   157: aload           strings
            //   159: aload           strings
            //   161: arraylength    
            //   162: invokestatic    java/util/Arrays.copyOf:([Ljava/lang/Object;I)[Ljava/lang/Object;
            //   165: checkcast       [Ljava/lang/String;
            //   168: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder.tlsVersions:([Ljava/lang/String;)Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Builder;
            //   171: areturn        
            //    StackMapTable: 00 03 FD 00 28 07 00 02 01 FF 00 23 00 0B 07 00 02 07 00 B5 07 00 02 01 07 00 B5 01 07 00 B5 07 00 73 01 01 01 00 00 2C
            // 
            // The error that occurred was:
            // 
            // java.lang.NullPointerException
            // 
            throw new IllegalStateException("An error occurred while decompiling this method.");
        }
        
        @NotNull
        public final Builder tlsVersions(@NotNull final String... tlsVersions) {
            Intrinsics.checkNotNullParameter(tlsVersions, "tlsVersions");
            final Builder $this$tlsVersions_u24lambda_u2415 = this;
            final int n = 0;
            if (!$this$tlsVersions_u24lambda_u2415.tls) {
                final int n2 = 0;
                throw new IllegalArgumentException("no TLS versions for cleartext connections".toString());
            }
            if (tlsVersions.length == 0) {
                final int n3 = 0;
                throw new IllegalArgumentException("At least one TLS version is required".toString());
            }
            $this$tlsVersions_u24lambda_u2415.tlsVersions = tlsVersions.clone();
            return this;
        }
        
        @Deprecated(message = "since OkHttp 3.13 all TLS-connections are expected to support TLS extensions.\nIn a future release setting this to true will be unnecessary and setting it to false\nwill have no effect.")
        @NotNull
        @java.lang.Deprecated
        public final Builder supportsTlsExtensions(final boolean supportsTlsExtensions) {
            final Builder $this$supportsTlsExtensions_u24lambda_u2417 = this;
            final int n = 0;
            if (!$this$supportsTlsExtensions_u24lambda_u2417.tls) {
                final int n2 = 0;
                throw new IllegalArgumentException("no TLS extensions for cleartext connections".toString());
            }
            $this$supportsTlsExtensions_u24lambda_u2417.supportsTlsExtensions = supportsTlsExtensions;
            return this;
        }
        
        @NotNull
        public final ConnectionSpec build() {
            return new ConnectionSpec(this.tls, this.supportsTlsExtensions, this.cipherSuites, this.tlsVersions);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0006R\u0010\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec$Companion;", "", "()V", "APPROVED_CIPHER_SUITES", "", "Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "[Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "CLEARTEXT", "Lru/elementcraft/commons/__libraries__/okhttp3/ConnectionSpec;", "COMPATIBLE_TLS", "MODERN_TLS", "RESTRICTED_CIPHER_SUITES", "RESTRICTED_TLS", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
