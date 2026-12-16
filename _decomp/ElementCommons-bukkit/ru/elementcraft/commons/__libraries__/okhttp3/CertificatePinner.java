// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3;

import ru.elementcraft.commons.__libraries__.okhttp3.internal.HostnamesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.TypeIntrinsics;
import java.util.ArrayList;
import kotlin.ReplaceWith;
import kotlin.Deprecated;
import ru.elementcraft.commons.__libraries__.okio.ByteString;
import java.util.Iterator;
import javax.net.ssl.SSLPeerUnverifiedException;
import java.security.cert.X509Certificate;
import kotlin.jvm.functions.Function0;
import java.security.cert.Certificate;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.tls.CertificateChainCleaner;
import java.util.Set;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 \"2\u00020\u0001:\u0003!\"#B!\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011H\u0000¢\u0006\u0002\b\u0014J)\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0012\u0010\u0015\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00170\u0016\"\u00020\u0017H\u0007¢\u0006\u0002\u0010\u0018J\u001c\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0012J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00040\u00122\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u001d\u001a\u00020\u001eH\u0016J\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H\u0000¢\u0006\u0002\b R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006$" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner;", "", "pins", "", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner$Pin;", "certificateChainCleaner", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "(Ljava/util/Set;Lokhttp3/internal/tls/CertificateChainCleaner;)V", "getCertificateChainCleaner$okhttp", "()Lokhttp3/internal/tls/CertificateChainCleaner;", "getPins", "()Ljava/util/Set;", "check", "", "hostname", "", "cleanedPeerCertificatesFn", "Lkotlin/Function0;", "", "Ljava/security/cert/X509Certificate;", "check$okhttp", "peerCertificates", "", "Ljava/security/cert/Certificate;", "(Ljava/lang/String;[Ljava/security/cert/Certificate;)V", "equals", "", "other", "findMatchingPins", "hashCode", "", "withCertificateChainCleaner", "withCertificateChainCleaner$okhttp", "Builder", "Companion", "Pin", "okhttp" })
@SourceDebugExtension({ "SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n+ 2 Util.kt\nokhttp3/internal/Util\n*L\n1#1,370:1\n625#2,8:371\n*S KotlinDebug\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner\n*L\n216#1:371,8\n*E\n" })
public final class CertificatePinner
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final Set<Pin> pins;
    @Nullable
    private final CertificateChainCleaner certificateChainCleaner;
    @JvmField
    @NotNull
    public static final CertificatePinner DEFAULT;
    
    public CertificatePinner(@NotNull final Set<Pin> pins, @Nullable final CertificateChainCleaner certificateChainCleaner) {
        Intrinsics.checkNotNullParameter(pins, "pins");
        this.pins = pins;
        this.certificateChainCleaner = certificateChainCleaner;
    }
    
    @NotNull
    public final Set<Pin> getPins() {
        return this.pins;
    }
    
    @Nullable
    public final CertificateChainCleaner getCertificateChainCleaner$okhttp() {
        return this.certificateChainCleaner;
    }
    
    public final void check(@NotNull final String hostname, @NotNull final List<? extends Certificate> peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        this.check$okhttp(hostname, (Function0<? extends List<? extends X509Certificate>>)new CertificatePinner$check.CertificatePinner$check$1(this, (List)peerCertificates, hostname));
    }
    
    public final void check$okhttp(@NotNull final String hostname, @NotNull final Function0<? extends List<? extends X509Certificate>> cleanedPeerCertificatesFn) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(cleanedPeerCertificatesFn, "cleanedPeerCertificatesFn");
        final List pins = this.findMatchingPins(hostname);
        if (pins.isEmpty()) {
            return;
        }
        final List peerCertificates = (List)cleanedPeerCertificatesFn.invoke();
        for (final X509Certificate peerCertificate : peerCertificates) {
            ByteString sha1 = null;
            ByteString sha2 = null;
            for (final Pin pin : pins) {
                final String hashAlgorithm = pin.getHashAlgorithm();
                if (Intrinsics.areEqual(hashAlgorithm, "sha256")) {
                    if (sha2 == null) {
                        sha2 = CertificatePinner.Companion.sha256Hash(peerCertificate);
                    }
                    if (Intrinsics.areEqual(pin.getHash(), sha2)) {
                        return;
                    }
                    continue;
                }
                else {
                    if (!Intrinsics.areEqual(hashAlgorithm, "sha1")) {
                        throw new AssertionError((Object)("unsupported hashAlgorithm: " + pin.getHashAlgorithm()));
                    }
                    if (sha1 == null) {
                        sha1 = CertificatePinner.Companion.sha1Hash(peerCertificate);
                    }
                    if (Intrinsics.areEqual(pin.getHash(), sha1)) {
                        return;
                    }
                    continue;
                }
            }
        }
        final StringBuilder $this$check_u24lambda_u240;
        final StringBuilder sb = $this$check_u24lambda_u240 = new StringBuilder();
        final int n = 0;
        $this$check_u24lambda_u240.append("Certificate pinning failure!");
        $this$check_u24lambda_u240.append("\n  Peer certificate chain:");
        for (final X509Certificate element : peerCertificates) {
            $this$check_u24lambda_u240.append("\n    ");
            $this$check_u24lambda_u240.append(CertificatePinner.Companion.pin(element));
            $this$check_u24lambda_u240.append(": ");
            $this$check_u24lambda_u240.append(element.getSubjectDN().getName());
        }
        $this$check_u24lambda_u240.append("\n  Pinned certificates for ");
        $this$check_u24lambda_u240.append(hostname);
        $this$check_u24lambda_u240.append(":");
        for (final Pin pin : pins) {
            $this$check_u24lambda_u240.append("\n    ");
            $this$check_u24lambda_u240.append(pin);
        }
        final String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        final String message = string;
        throw new SSLPeerUnverifiedException(message);
    }
    
    @Deprecated(message = "replaced with {@link #check(String, List)}.", replaceWith = @ReplaceWith(expression = "check(hostname, peerCertificates.toList())", imports = {}))
    @java.lang.Deprecated
    public final void check(@NotNull final String hostname, @NotNull final Certificate... peerCertificates) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        Intrinsics.checkNotNullParameter(peerCertificates, "peerCertificates");
        this.check(hostname, ArraysKt___ArraysKt.toList(peerCertificates));
    }
    
    @NotNull
    public final List<Pin> findMatchingPins(@NotNull final String hostname) {
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        final Iterable $this$filterList$iv = this.pins;
        final int $i$f$filterList = 0;
        List result$iv = CollectionsKt__CollectionsKt.emptyList();
        for (final Object i$iv : $this$filterList$iv) {
            final Pin $this$findMatchingPins_u24lambda_u241 = (Pin)i$iv;
            final int n = 0;
            if ($this$findMatchingPins_u24lambda_u241.matchesHostname(hostname)) {
                if (result$iv.isEmpty()) {
                    result$iv = new ArrayList();
                }
                final List list = result$iv;
                Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.MutableList<T of okhttp3.internal.Util.filterList>");
                TypeIntrinsics.asMutableList(list).add(i$iv);
            }
        }
        return result$iv;
    }
    
    @NotNull
    public final CertificatePinner withCertificateChainCleaner$okhttp(@NotNull final CertificateChainCleaner certificateChainCleaner) {
        Intrinsics.checkNotNullParameter(certificateChainCleaner, "certificateChainCleaner");
        return Intrinsics.areEqual(this.certificateChainCleaner, certificateChainCleaner) ? this : new CertificatePinner(this.pins, certificateChainCleaner);
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other instanceof CertificatePinner && Intrinsics.areEqual(((CertificatePinner)other).pins, this.pins) && Intrinsics.areEqual(((CertificatePinner)other).certificateChainCleaner, this.certificateChainCleaner);
    }
    
    @Override
    public int hashCode() {
        int result = 37;
        result = 41 * result + this.pins.hashCode();
        final int n = 41 * result;
        final CertificateChainCleaner certificateChainCleaner = this.certificateChainCleaner;
        result = n + ((certificateChainCleaner != null) ? certificateChainCleaner.hashCode() : 0);
        return result;
    }
    
    @JvmStatic
    @NotNull
    public static final ByteString sha1Hash(@NotNull final X509Certificate $this$sha1Hash) {
        return CertificatePinner.Companion.sha1Hash($this$sha1Hash);
    }
    
    @JvmStatic
    @NotNull
    public static final ByteString sha256Hash(@NotNull final X509Certificate $this$sha256Hash) {
        return CertificatePinner.Companion.sha256Hash($this$sha256Hash);
    }
    
    @JvmStatic
    @NotNull
    public static final String pin(@NotNull final Certificate certificate) {
        return CertificatePinner.Companion.pin(certificate);
    }
    
    static {
        Companion = new Companion(null);
        DEFAULT = new Builder().build();
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\u000e\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u0003J\b\u0010\u0018\u001a\u00020\u0003H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner$Pin;", "", "pattern", "", "pin", "(Ljava/lang/String;Ljava/lang/String;)V", "hash", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "getHash", "()Lokio/ByteString;", "hashAlgorithm", "getHashAlgorithm", "()Ljava/lang/String;", "getPattern", "equals", "", "other", "hashCode", "", "matchesCertificate", "certificate", "Ljava/security/cert/X509Certificate;", "matchesHostname", "hostname", "toString", "okhttp" })
    public static final class Pin
    {
        @NotNull
        private final String pattern;
        @NotNull
        private final String hashAlgorithm;
        @NotNull
        private final ByteString hash;
        
        public Pin(@NotNull final String pattern, @NotNull final String pin) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(pin, "pin");
            if ((!StringsKt__StringsJVMKt.startsWith$default(pattern, "*.", false, 2, null) || StringsKt__StringsKt.indexOf$default(pattern, "*", 1, false, 4, null) != -1) && (!StringsKt__StringsJVMKt.startsWith$default(pattern, "**.", false, 2, null) || StringsKt__StringsKt.indexOf$default(pattern, "*", 2, false, 4, null) != -1) && StringsKt__StringsKt.indexOf$default(pattern, "*", 0, false, 6, null) != -1) {
                final int n = 0;
                throw new IllegalArgumentException(("Unexpected pattern: " + pattern).toString());
            }
            final String canonicalHost = HostnamesKt.toCanonicalHost(pattern);
            if (canonicalHost == null) {
                throw new IllegalArgumentException("Invalid pattern: " + pattern);
            }
            this.pattern = canonicalHost;
            if (StringsKt__StringsJVMKt.startsWith$default(pin, "sha1/", false, 2, null)) {
                this.hashAlgorithm = "sha1";
                final ByteString.Companion companion = ByteString.Companion;
                final String substring = pin.substring(5);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                final ByteString decodeBase64 = companion.decodeBase64(substring);
                if (decodeBase64 == null) {
                    throw new IllegalArgumentException("Invalid pin hash: " + pin);
                }
                this.hash = decodeBase64;
            }
            else {
                if (!StringsKt__StringsJVMKt.startsWith$default(pin, "sha256/", false, 2, null)) {
                    throw new IllegalArgumentException("pins must start with 'sha256/' or 'sha1/': " + pin);
                }
                this.hashAlgorithm = "sha256";
                final ByteString.Companion companion2 = ByteString.Companion;
                final String substring2 = pin.substring(7);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                final ByteString decodeBase65 = companion2.decodeBase64(substring2);
                if (decodeBase65 == null) {
                    throw new IllegalArgumentException("Invalid pin hash: " + pin);
                }
                this.hash = decodeBase65;
            }
        }
        
        @NotNull
        public final String getPattern() {
            return this.pattern;
        }
        
        @NotNull
        public final String getHashAlgorithm() {
            return this.hashAlgorithm;
        }
        
        @NotNull
        public final ByteString getHash() {
            return this.hash;
        }
        
        public final boolean matchesHostname(@NotNull final String hostname) {
            Intrinsics.checkNotNullParameter(hostname, "hostname");
            boolean equal;
            if (StringsKt__StringsJVMKt.startsWith$default(this.pattern, "**.", false, 2, null)) {
                final int suffixLength = this.pattern.length() - 3;
                final int prefixLength = hostname.length() - suffixLength;
                equal = (StringsKt__StringsJVMKt.regionMatches$default(hostname, hostname.length() - suffixLength, this.pattern, 3, suffixLength, false, 16, null) && (prefixLength == 0 || hostname.charAt(prefixLength - 1) == '.'));
            }
            else if (StringsKt__StringsJVMKt.startsWith$default(this.pattern, "*.", false, 2, null)) {
                final int suffixLength = this.pattern.length() - 1;
                final int prefixLength = hostname.length() - suffixLength;
                equal = (StringsKt__StringsJVMKt.regionMatches$default(hostname, hostname.length() - suffixLength, this.pattern, 1, suffixLength, false, 16, null) && StringsKt__StringsKt.lastIndexOf$default(hostname, '.', prefixLength - 1, false, 4, null) == -1);
            }
            else {
                equal = Intrinsics.areEqual(hostname, this.pattern);
            }
            return equal;
        }
        
        public final boolean matchesCertificate(@NotNull final X509Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            final String hashAlgorithm = this.hashAlgorithm;
            return Intrinsics.areEqual(hashAlgorithm, "sha256") ? Intrinsics.areEqual(this.hash, CertificatePinner.Companion.sha256Hash(certificate)) : (Intrinsics.areEqual(hashAlgorithm, "sha1") && Intrinsics.areEqual(this.hash, CertificatePinner.Companion.sha1Hash(certificate)));
        }
        
        @NotNull
        @Override
        public String toString() {
            return this.hashAlgorithm + '/' + this.hash.base64();
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            return this == other || (other instanceof Pin && Intrinsics.areEqual(this.pattern, ((Pin)other).pattern) && Intrinsics.areEqual(this.hashAlgorithm, ((Pin)other).hashAlgorithm) && Intrinsics.areEqual(this.hash, ((Pin)other).hash));
        }
        
        @Override
        public int hashCode() {
            int result = this.pattern.hashCode();
            result = 31 * result + this.hashAlgorithm.hashCode();
            result = 31 * result + this.hash.hashCode();
            return result;
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J'\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\u000b\"\u00020\n¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u000eR\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u000f" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner$Builder;", "", "()V", "pins", "", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner$Pin;", "getPins", "()Ljava/util/List;", "add", "pattern", "", "", "(Ljava/lang/String;[Ljava/lang/String;)Lokhttp3/CertificatePinner$Builder;", "build", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner;", "okhttp" })
    public static final class Builder
    {
        @NotNull
        private final List<Pin> pins;
        
        public Builder() {
            this.pins = new ArrayList<Pin>();
        }
        
        @NotNull
        public final List<Pin> getPins() {
            return this.pins;
        }
        
        @NotNull
        public final Builder add(@NotNull final String pattern, @NotNull final String... pins) {
            Intrinsics.checkNotNullParameter(pattern, "pattern");
            Intrinsics.checkNotNullParameter(pins, "pins");
            final Builder $this$add_u24lambda_u240 = this;
            final int n = 0;
            for (int i = 0; i < pins.length; ++i) {
                final String pin = pins[i];
                $this$add_u24lambda_u240.pins.add(new Pin(pattern, pin));
            }
            return this;
        }
        
        @NotNull
        public final CertificatePinner build() {
            return new CertificatePinner(CollectionsKt___CollectionsKt.toSet((Iterable<?>)this.pins), null, 2, null);
        }
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0007J\f\u0010\f\u001a\u00020\n*\u00020\u000bH\u0007R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner$Companion;", "", "()V", "DEFAULT", "Lru/elementcraft/commons/__libraries__/okhttp3/CertificatePinner;", "pin", "", "certificate", "Ljava/security/cert/Certificate;", "sha1Hash", "Lru/elementcraft/commons/__libraries__/okio/ByteString;", "Ljava/security/cert/X509Certificate;", "sha256Hash", "okhttp" })
    @SourceDebugExtension({ "SMAP\nCertificatePinner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CertificatePinner.kt\nokhttp3/CertificatePinner$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,370:1\n1#2:371\n*E\n" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final ByteString sha1Hash(@NotNull final X509Certificate $this$sha1Hash) {
            Intrinsics.checkNotNullParameter($this$sha1Hash, "<this>");
            final ByteString.Companion companion = ByteString.Companion;
            final byte[] encoded = $this$sha1Hash.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha1();
        }
        
        @JvmStatic
        @NotNull
        public final ByteString sha256Hash(@NotNull final X509Certificate $this$sha256Hash) {
            Intrinsics.checkNotNullParameter($this$sha256Hash, "<this>");
            final ByteString.Companion companion = ByteString.Companion;
            final byte[] encoded = $this$sha256Hash.getPublicKey().getEncoded();
            Intrinsics.checkNotNullExpressionValue(encoded, "publicKey.encoded");
            return ByteString.Companion.of$default(companion, encoded, 0, 0, 3, null).sha256();
        }
        
        @JvmStatic
        @NotNull
        public final String pin(@NotNull final Certificate certificate) {
            Intrinsics.checkNotNullParameter(certificate, "certificate");
            if (!(certificate instanceof X509Certificate)) {
                final int n = 0;
                throw new IllegalArgumentException("Certificate pinning requires X509 certificates".toString());
            }
            return "sha256/" + this.sha256Hash((X509Certificate)certificate).base64();
        }
    }
}
