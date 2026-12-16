// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.tls;

import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import java.security.cert.X509Certificate;
import java.util.Set;
import javax.security.auth.x500.X500Principal;
import java.util.Map;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0096\u0002J\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R \u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/BasicTrustRootIndex;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/TrustRootIndex;", "caCerts", "", "Ljava/security/cert/X509Certificate;", "([Ljava/security/cert/X509Certificate;)V", "subjectToCaCerts", "", "Ljavax/security/auth/x500/X500Principal;", "", "equals", "", "other", "", "findByIssuerAndSignature", "cert", "hashCode", "", "okhttp" })
@SourceDebugExtension({ "SMAP\nBasicTrustRootIndex.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTrustRootIndex.kt\nokhttp3/internal/tls/BasicTrustRootIndex\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,56:1\n372#2,7:57\n288#3,2:64\n*S KotlinDebug\n*F\n+ 1 BasicTrustRootIndex.kt\nokhttp3/internal/tls/BasicTrustRootIndex\n*L\n28#1:57,7\n37#1:64,2\n*E\n" })
public final class BasicTrustRootIndex implements TrustRootIndex
{
    @NotNull
    private final Map<X500Principal, Set<X509Certificate>> subjectToCaCerts;
    
    public BasicTrustRootIndex(@NotNull final X509Certificate... caCerts) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ldc             "caCerts"
        //     3: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullParameter:(Ljava/lang/Object;Ljava/lang/String;)V
        //     6: aload_0         /* this */
        //     7: invokespecial   java/lang/Object.<init>:()V
        //    10: nop            
        //    11: new             Ljava/util/LinkedHashMap;
        //    14: dup            
        //    15: invokespecial   java/util/LinkedHashMap.<init>:()V
        //    18: checkcast       Ljava/util/Map;
        //    21: astore_2        /* map */
        //    22: iconst_0       
        //    23: istore_3       
        //    24: aload_1         /* caCerts */
        //    25: arraylength    
        //    26: istore          4
        //    28: iload_3        
        //    29: iload           4
        //    31: if_icmpge       127
        //    34: aload_1         /* caCerts */
        //    35: iload_3        
        //    36: aaload         
        //    37: astore          caCert
        //    39: aload_2         /* map */
        //    40: astore          6
        //    42: aload           caCert
        //    44: invokevirtual   java/security/cert/X509Certificate.getSubjectX500Principal:()Ljavax/security/auth/x500/X500Principal;
        //    47: dup            
        //    48: ldc             "caCert.subjectX500Principal"
        //    50: invokestatic    kotlin/jvm/internal/Intrinsics.checkNotNullExpressionValue:(Ljava/lang/Object;Ljava/lang/String;)V
        //    53: astore          key$iv
        //    55: iconst_0       
        //    56: istore          $i$f$getOrPut
        //    58: aload           $this$getOrPut$iv
        //    60: aload           key$iv
        //    62: invokeinterface java/util/Map.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    67: astore          value$iv
        //    69: aload           value$iv
        //    71: ifnonnull       107
        //    74: iconst_0       
        //    75: istore          $i$a$-getOrPut-BasicTrustRootIndex$1
        //    77: new             Ljava/util/LinkedHashSet;
        //    80: dup            
        //    81: invokespecial   java/util/LinkedHashSet.<init>:()V
        //    84: checkcast       Ljava/util/Set;
        //    87: nop            
        //    88: astore          answer$iv
        //    90: aload           $this$getOrPut$iv
        //    92: aload           key$iv
        //    94: aload           answer$iv
        //    96: invokeinterface java/util/Map.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   101: pop            
        //   102: aload           answer$iv
        //   104: goto            109
        //   107: aload           value$iv
        //   109: nop            
        //   110: checkcast       Ljava/util/Set;
        //   113: aload           caCert
        //   115: invokeinterface java/util/Set.add:(Ljava/lang/Object;)Z
        //   120: pop            
        //   121: iinc            3, 1
        //   124: goto            28
        //   127: aload_0         /* this */
        //   128: aload_2         /* map */
        //   129: putfield        ru/elementcraft/commons/__libraries__/okhttp3/internal/tls/BasicTrustRootIndex.subjectToCaCerts:Ljava/util/Map;
        //   132: nop            
        //   133: return         
        //    StackMapTable: 00 04 FF 00 1C 00 05 07 00 02 07 00 38 07 00 36 01 01 00 00 FF 00 4E 00 0A 07 00 02 07 00 38 07 00 36 01 01 07 00 3A 07 00 36 07 00 52 01 07 00 04 00 00 41 07 00 04 FF 00 11 00 05 07 00 02 07 00 38 07 00 36 01 01 00 00
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Nullable
    @Override
    public X509Certificate findByIssuerAndSignature(@NotNull final X509Certificate cert) {
        Intrinsics.checkNotNullParameter(cert, "cert");
        final X500Principal issuer = cert.getIssuerX500Principal();
        final Set set = this.subjectToCaCerts.get(issuer);
        if (set == null) {
            return null;
        }
        final Set subjectCaCerts = set;
        final Iterable $this$firstOrNull$iv = subjectCaCerts;
        final int $i$f$firstOrNull = 0;
        for (final Object element$iv : $this$firstOrNull$iv) {
            final X509Certificate it = (X509Certificate)element$iv;
            final int n = 0;
            boolean b;
            try {
                cert.verify(it.getPublicKey());
                b = true;
            }
            catch (final Exception _) {
                b = false;
            }
            if (b) {
                final Object o = element$iv;
                return (X509Certificate)o;
            }
        }
        final Object o = null;
        return (X509Certificate)o;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other == this || (other instanceof BasicTrustRootIndex && Intrinsics.areEqual(((BasicTrustRootIndex)other).subjectToCaCerts, this.subjectToCaCerts));
    }
    
    @Override
    public int hashCode() {
        return this.subjectToCaCerts.hashCode();
    }
}
