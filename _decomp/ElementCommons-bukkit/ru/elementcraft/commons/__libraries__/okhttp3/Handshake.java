// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.util.Arrays;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.JvmStatic;
import java.io.IOException;
import javax.net.ssl.SSLSession;
import org.jetbrains.annotations.Nullable;
import java.security.cert.X509Certificate;
import java.security.Principal;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.functions.Function0;
import kotlin.Lazy;
import java.security.cert.Certificate;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 &2\u00020\u0001:\u0001&B9\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\n¢\u0006\u0002\u0010\u000bJ\r\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0002\b\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\b J\u000f\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\b!J\u0013\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0007¢\u0006\u0002\b\"J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0002\b#J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b$J\b\u0010%\u001a\u00020\u0017H\u0016R\u0013\u0010\u0004\u001a\u00020\u00058\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\fR\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\rR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f8G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u00078GX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0011\u0010\rR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u000f8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0015R\u0018\u0010\u0016\u001a\u00020\u0017*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006'" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "", "tlsVersion", "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "cipherSuite", "Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "localCertificates", "", "Ljava/security/cert/Certificate;", "peerCertificatesFn", "Lkotlin/Function0;", "(Lokhttp3/TlsVersion;Lokhttp3/CipherSuite;Ljava/util/List;Lkotlin/jvm/functions/Function0;)V", "()Lokhttp3/CipherSuite;", "()Ljava/util/List;", "localPrincipal", "Ljava/security/Principal;", "()Ljava/security/Principal;", "peerCertificates", "peerCertificates$delegate", "Lkotlin/Lazy;", "peerPrincipal", "()Lokhttp3/TlsVersion;", "name", "", "getName", "(Ljava/security/cert/Certificate;)Ljava/lang/String;", "-deprecated_cipherSuite", "equals", "", "other", "hashCode", "", "-deprecated_localCertificates", "-deprecated_localPrincipal", "-deprecated_peerCertificates", "-deprecated_peerPrincipal", "-deprecated_tlsVersion", "toString", "Companion", "okhttp" })
@SourceDebugExtension({ "SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n1549#2:201\n1620#2,3:202\n1549#2:205\n1620#2,3:206\n*S KotlinDebug\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake\n*L\n129#1:201\n129#1:202,3\n134#1:205\n134#1:206,3\n*E\n" })
public final class Handshake
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final TlsVersion tlsVersion;
    @NotNull
    private final CipherSuite cipherSuite;
    @NotNull
    private final List<Certificate> localCertificates;
    @NotNull
    private final Lazy peerCertificates$delegate;
    
    public Handshake(@NotNull final TlsVersion tlsVersion, @NotNull final CipherSuite cipherSuite, @NotNull final List<? extends Certificate> localCertificates, @NotNull final Function0<? extends List<? extends Certificate>> peerCertificatesFn) {
        Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
        Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
        Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
        Intrinsics.checkNotNullParameter(peerCertificatesFn, "peerCertificatesFn");
        this.tlsVersion = tlsVersion;
        this.cipherSuite = cipherSuite;
        this.localCertificates = (List<Certificate>)localCertificates;
        this.peerCertificates$delegate = LazyKt__LazyJVMKt.lazy((Function0<?>)new Handshake$peerCertificates.Handshake$peerCertificates$2((Function0)peerCertificatesFn));
    }
    
    @JvmName(name = "tlsVersion")
    @NotNull
    public final TlsVersion tlsVersion() {
        return this.tlsVersion;
    }
    
    @JvmName(name = "cipherSuite")
    @NotNull
    public final CipherSuite cipherSuite() {
        return this.cipherSuite;
    }
    
    @JvmName(name = "localCertificates")
    @NotNull
    public final List<Certificate> localCertificates() {
        return this.localCertificates;
    }
    
    @JvmName(name = "peerCertificates")
    @NotNull
    public final List<Certificate> peerCertificates() {
        return this.peerCertificates$delegate.getValue();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "tlsVersion", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_tlsVersion")
    @NotNull
    @java.lang.Deprecated
    public final TlsVersion -deprecated_tlsVersion() {
        return this.tlsVersion;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "cipherSuite", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_cipherSuite")
    @NotNull
    @java.lang.Deprecated
    public final CipherSuite -deprecated_cipherSuite() {
        return this.cipherSuite;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "peerCertificates", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_peerCertificates")
    @NotNull
    @java.lang.Deprecated
    public final List<Certificate> -deprecated_peerCertificates() {
        return this.peerCertificates();
    }
    
    @JvmName(name = "peerPrincipal")
    @Nullable
    public final Principal peerPrincipal() {
        final X509Certificate firstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends X509Certificate>)this.peerCertificates());
        final X509Certificate x509Certificate = (firstOrNull instanceof X509Certificate) ? firstOrNull : null;
        return (x509Certificate != null) ? x509Certificate.getSubjectX500Principal() : null;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "peerPrincipal", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_peerPrincipal")
    @Nullable
    @java.lang.Deprecated
    public final Principal -deprecated_peerPrincipal() {
        return this.peerPrincipal();
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "localCertificates", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_localCertificates")
    @NotNull
    @java.lang.Deprecated
    public final List<Certificate> -deprecated_localCertificates() {
        return this.localCertificates;
    }
    
    @JvmName(name = "localPrincipal")
    @Nullable
    public final Principal localPrincipal() {
        final X509Certificate firstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends X509Certificate>)this.localCertificates);
        final X509Certificate x509Certificate = (firstOrNull instanceof X509Certificate) ? firstOrNull : null;
        return (x509Certificate != null) ? x509Certificate.getSubjectX500Principal() : null;
    }
    
    @Deprecated(message = "moved to val", replaceWith = @ReplaceWith(expression = "localPrincipal", imports = {}), level = DeprecationLevel.ERROR)
    @JvmName(name = "-deprecated_localPrincipal")
    @Nullable
    @java.lang.Deprecated
    public final Principal -deprecated_localPrincipal() {
        return this.localPrincipal();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof Handshake && ((Handshake)other).tlsVersion == this.tlsVersion && Intrinsics.areEqual(((Handshake)other).cipherSuite, this.cipherSuite) && Intrinsics.areEqual(((Handshake)other).peerCertificates(), this.peerCertificates()) && Intrinsics.areEqual(((Handshake)other).localCertificates, this.localCertificates);
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.tlsVersion.hashCode();
        result = 31 * result + this.cipherSuite.hashCode();
        result = 31 * result + this.peerCertificates().hashCode();
        result = 31 * result + this.localCertificates.hashCode();
        return result;
    }
    
    @NotNull
    @Override
    public String toString() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/elementcraft/commons/__libraries__/okhttp3/Handshake.peerCertificates:()Ljava/util/List;
        //     4: checkcast       Ljava/lang/Iterable;
        //     7: astore_2        /* $this$map$iv */
        //     8: iconst_0       
        //     9: istore_3        /* $i$f$map */
        //    10: aload_2         /* $this$map$iv */
        //    11: astore          4
        //    13: new             Ljava/util/ArrayList;
        //    16: dup            
        //    17: aload_2         /* $this$map$iv */
        //    18: bipush          10
        //    20: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //    23: invokespecial   java/util/ArrayList.<init>:(I)V
        //    26: checkcast       Ljava/util/Collection;
        //    29: astore          destination$iv$iv
        //    31: iconst_0       
        //    32: istore          $i$f$mapTo
        //    34: aload           $this$mapTo$iv$iv
        //    36: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //    41: astore          7
        //    43: aload           7
        //    45: invokeinterface java/util/Iterator.hasNext:()Z
        //    50: ifeq            94
        //    53: aload           7
        //    55: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //    60: astore          item$iv$iv
        //    62: aload           destination$iv$iv
        //    64: aload           item$iv$iv
        //    66: checkcast       Ljava/security/cert/Certificate;
        //    69: astore          9
        //    71: astore          11
        //    73: iconst_0       
        //    74: istore          $i$a$-map-Handshake$toString$peerCertificatesString$1
        //    76: aload_0         /* this */
        //    77: aload           it
        //    79: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/Handshake.getName:(Ljava/security/cert/Certificate;)Ljava/lang/String;
        //    82: aload           11
        //    84: swap           
        //    85: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //    90: pop            
        //    91: goto            43
        //    94: aload           destination$iv$iv
        //    96: checkcast       Ljava/util/List;
        //    99: nop            
        //   100: invokevirtual   java/lang/Object.toString:()Ljava/lang/String;
        //   103: astore_1        /* peerCertificatesString */
        //   104: new             Ljava/lang/StringBuilder;
        //   107: dup            
        //   108: invokespecial   java/lang/StringBuilder.<init>:()V
        //   111: ldc             "Handshake{tlsVersion="
        //   113: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   116: aload_0         /* this */
        //   117: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Handshake.tlsVersion:Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;
        //   120: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   123: ldc             " cipherSuite="
        //   125: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   128: aload_0         /* this */
        //   129: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Handshake.cipherSuite:Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;
        //   132: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   135: ldc             " peerCertificates="
        //   137: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   140: aload_1         /* peerCertificatesString */
        //   141: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   144: ldc             " localCertificates="
        //   146: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   149: aload_0         /* this */
        //   150: getfield        ru/elementcraft/commons/__libraries__/okhttp3/Handshake.localCertificates:Ljava/util/List;
        //   153: checkcast       Ljava/lang/Iterable;
        //   156: astore_2       
        //   157: astore          11
        //   159: iconst_0       
        //   160: istore_3        /* $i$f$map */
        //   161: aload_2         /* $this$map$iv */
        //   162: astore          4
        //   164: new             Ljava/util/ArrayList;
        //   167: dup            
        //   168: aload_2         /* $this$map$iv */
        //   169: bipush          10
        //   171: invokestatic    kotlin/collections/CollectionsKt.collectionSizeOrDefault:(Ljava/lang/Iterable;I)I
        //   174: invokespecial   java/util/ArrayList.<init>:(I)V
        //   177: checkcast       Ljava/util/Collection;
        //   180: astore          destination$iv$iv
        //   182: iconst_0       
        //   183: istore          $i$f$mapTo
        //   185: aload           $this$mapTo$iv$iv
        //   187: invokeinterface java/lang/Iterable.iterator:()Ljava/util/Iterator;
        //   192: astore          7
        //   194: aload           7
        //   196: invokeinterface java/util/Iterator.hasNext:()Z
        //   201: ifeq            245
        //   204: aload           7
        //   206: invokeinterface java/util/Iterator.next:()Ljava/lang/Object;
        //   211: astore          item$iv$iv
        //   213: aload           destination$iv$iv
        //   215: aload           item$iv$iv
        //   217: checkcast       Ljava/security/cert/Certificate;
        //   220: astore          9
        //   222: astore          12
        //   224: iconst_0       
        //   225: istore          $i$a$-map-Handshake$toString$1
        //   227: aload_0         /* this */
        //   228: aload           it
        //   230: invokespecial   ru/elementcraft/commons/__libraries__/okhttp3/Handshake.getName:(Ljava/security/cert/Certificate;)Ljava/lang/String;
        //   233: aload           12
        //   235: swap           
        //   236: invokeinterface java/util/Collection.add:(Ljava/lang/Object;)Z
        //   241: pop            
        //   242: goto            194
        //   245: aload           destination$iv$iv
        //   247: checkcast       Ljava/util/List;
        //   250: nop            
        //   251: aload           11
        //   253: swap           
        //   254: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   257: bipush          125
        //   259: invokevirtual   java/lang/StringBuilder.append:(C)Ljava/lang/StringBuilder;
        //   262: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   265: areturn        
        //    StackMapTable: 00 04 FF 00 2B 00 08 07 00 02 00 07 00 A5 01 07 00 A5 07 00 B0 01 07 00 B6 00 00 32 FF 00 63 00 0C 07 00 02 07 00 DA 07 00 A5 01 07 00 A5 07 00 B0 01 07 00 B6 00 00 00 07 00 C8 00 00 32
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private final String getName(final Certificate $this$name) {
        String s;
        if ($this$name instanceof X509Certificate) {
            s = ((X509Certificate)$this$name).getSubjectDN().toString();
        }
        else {
            Intrinsics.checkNotNullExpressionValue(s = $this$name.getType(), "type");
        }
        return s;
    }
    
    @JvmStatic
    @JvmName(name = "get")
    @NotNull
    public static final Handshake get(@NotNull final SSLSession $this$get) throws IOException {
        return Handshake.Companion.get($this$get);
    }
    
    @JvmStatic
    @NotNull
    public static final Handshake get(@NotNull final TlsVersion tlsVersion, @NotNull final CipherSuite cipherSuite, @NotNull final List<? extends Certificate> peerCertificates, @NotNull final List<? extends Certificate> localCertificates) {
        return Handshake.Companion.get(tlsVersion, cipherSuite, peerCertificates, localCertificates);
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\b\u0007J4\u0010\u0003\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0007J\u0011\u0010\u0010\u001a\u00020\u0004*\u00020\u0006H\u0007¢\u0006\u0002\b\u0003J!\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\r*\f\u0012\u0006\b\u0001\u0012\u00020\u000e\u0018\u00010\u0012H\u0002¢\u0006\u0002\u0010\u0013¨\u0006\u0014" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake$Companion;", "", "()V", "get", "Lru/elementcraft/commons/__libraries__/okhttp3/Handshake;", "sslSession", "Ljavax/net/ssl/SSLSession;", "-deprecated_get", "tlsVersion", "Lru/elementcraft/commons/__libraries__/okhttp3/TlsVersion;", "cipherSuite", "Lru/elementcraft/commons/__libraries__/okhttp3/CipherSuite;", "peerCertificates", "", "Ljava/security/cert/Certificate;", "localCertificates", "handshake", "toImmutableList", "", "([Ljava/security/cert/Certificate;)Ljava/util/List;", "okhttp" })
    @SourceDebugExtension({ "SMAP\nHandshake.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Handshake.kt\nokhttp3/Handshake$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,200:1\n1#2:201\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @JvmName(name = "get")
        @NotNull
        public final Handshake get(@NotNull final SSLSession $this$handshake) throws IOException {
            Intrinsics.checkNotNullParameter($this$handshake, "<this>");
            final String cipherSuite2 = $this$handshake.getCipherSuite();
            if (cipherSuite2 == null) {
                final int n = 0;
                throw new IllegalStateException("cipherSuite == null".toString());
            }
            final String s;
            final String cipherSuiteString = s = cipherSuite2;
            if (Intrinsics.areEqual(s, "TLS_NULL_WITH_NULL_NULL") || Intrinsics.areEqual(s, "SSL_NULL_WITH_NULL_NULL")) {
                throw new IOException("cipherSuite == " + cipherSuiteString);
            }
            final CipherSuite cipherSuite = CipherSuite.Companion.forJavaName(cipherSuiteString);
            final String protocol = $this$handshake.getProtocol();
            if (protocol == null) {
                final int n2 = 0;
                throw new IllegalStateException("tlsVersion == null".toString());
            }
            final String tlsVersionString = protocol;
            if (Intrinsics.areEqual("NONE", tlsVersionString)) {
                throw new IOException("tlsVersion == NONE");
            }
            final TlsVersion tlsVersion = TlsVersion.Companion.forJavaName(tlsVersionString);
            Object o;
            try {
                o = this.toImmutableList($this$handshake.getPeerCertificates());
            }
            catch (final SSLPeerUnverifiedException _) {
                o = CollectionsKt__CollectionsKt.emptyList();
            }
            final List peerCertificatesCopy = (List)o;
            return new Handshake(tlsVersion, cipherSuite, this.toImmutableList($this$handshake.getLocalCertificates()), (Function0<? extends List<? extends Certificate>>)new Handshake$Companion$handshake.Handshake$Companion$handshake$1(peerCertificatesCopy));
        }
        
        private final List<Certificate> toImmutableList(final Certificate[] $this$toImmutableList) {
            return ($this$toImmutableList != null) ? Util.immutableListOf((Certificate[])Arrays.copyOf((T[])$this$toImmutableList, $this$toImmutableList.length)) : CollectionsKt__CollectionsKt.emptyList();
        }
        
        @Deprecated(message = "moved to extension function", replaceWith = @ReplaceWith(expression = "sslSession.handshake()", imports = {}), level = DeprecationLevel.ERROR)
        @JvmName(name = "-deprecated_get")
        @NotNull
        @java.lang.Deprecated
        public final Handshake -deprecated_get(@NotNull final SSLSession sslSession) throws IOException {
            Intrinsics.checkNotNullParameter(sslSession, "sslSession");
            return this.get(sslSession);
        }
        
        @JvmStatic
        @NotNull
        public final Handshake get(@NotNull final TlsVersion tlsVersion, @NotNull final CipherSuite cipherSuite, @NotNull final List<? extends Certificate> peerCertificates, @NotNull final List<? extends Certificate> localCertificates) {
            Intrinsics.checkNotNullParameter(tlsVersion, "tlsVersion");
            Intrinsics.checkNotNullParameter(cipherSuite, "cipherSuite");
            Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
            Intrinsics.checkNotNullParameter(localCertificates, "localCertificates");
            final List peerCertificatesCopy = Util.toImmutableList((List<?>)peerCertificates);
            return new Handshake(tlsVersion, cipherSuite, Util.toImmutableList(localCertificates), (Function0<? extends List<? extends Certificate>>)new Handshake$Companion$get.Handshake$Companion$get$1(peerCertificatesCopy));
        }
    }
}
