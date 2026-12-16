// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.tls;

import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import java.security.GeneralSecurityException;
import java.util.Iterator;
import javax.net.ssl.SSLPeerUnverifiedException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Deque;
import java.security.cert.Certificate;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\nH\u0016J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/BasicCertificateChainCleaner;", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/CertificateChainCleaner;", "trustRootIndex", "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/TrustRootIndex;", "(Lokhttp3/internal/tls/TrustRootIndex;)V", "clean", "", "Ljava/security/cert/Certificate;", "chain", "hostname", "", "equals", "", "other", "", "hashCode", "", "verifySignature", "toVerify", "Ljava/security/cert/X509Certificate;", "signingCert", "Companion", "okhttp" })
public final class BasicCertificateChainCleaner extends CertificateChainCleaner
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final TrustRootIndex trustRootIndex;
    private static final int MAX_SIGNERS = 9;
    
    public BasicCertificateChainCleaner(@NotNull final TrustRootIndex trustRootIndex) {
        Intrinsics.checkNotNullParameter(trustRootIndex, "trustRootIndex");
        this.trustRootIndex = trustRootIndex;
    }
    
    @NotNull
    @Override
    public List<Certificate> clean(@NotNull final List<? extends Certificate> chain, @NotNull final String hostname) throws SSLPeerUnverifiedException {
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        final Deque queue = new ArrayDeque(chain);
        final List list;
        final List result = list = new ArrayList();
        final Object removeFirst = queue.removeFirst();
        Intrinsics.checkNotNullExpressionValue(removeFirst, "queue.removeFirst()");
        list.add(removeFirst);
        boolean foundTrustedCertificate = false;
    Label_0277:
        for (int c = 0; c < 9; ++c) {
            final X509Certificate value = result.get(result.size() - 1);
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type java.security.cert.X509Certificate");
            final X509Certificate toVerify = value;
            final X509Certificate trustedCert = this.trustRootIndex.findByIssuerAndSignature(toVerify);
            if (trustedCert != null) {
                if (result.size() > 1 || !Intrinsics.areEqual(toVerify, trustedCert)) {
                    result.add(trustedCert);
                }
                if (this.verifySignature(trustedCert, trustedCert)) {
                    return result;
                }
                foundTrustedCertificate = true;
            }
            else {
                final Iterator iterator = queue.iterator();
                Intrinsics.checkNotNullExpressionValue(iterator, "queue.iterator()");
                final Iterator i = iterator;
                while (i.hasNext()) {
                    final X509Certificate next = i.next();
                    Intrinsics.checkNotNull(next, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                    final X509Certificate signingCert = next;
                    if (this.verifySignature(toVerify, signingCert)) {
                        i.remove();
                        result.add(signingCert);
                        continue Label_0277;
                    }
                }
                if (foundTrustedCertificate) {
                    return result;
                }
                throw new SSLPeerUnverifiedException("Failed to find a trusted cert that signed " + toVerify);
            }
        }
        throw new SSLPeerUnverifiedException("Certificate chain too long: " + result);
    }
    
    private final boolean verifySignature(final X509Certificate toVerify, final X509Certificate signingCert) {
        if (!Intrinsics.areEqual(toVerify.getIssuerDN(), signingCert.getSubjectDN())) {
            return false;
        }
        boolean b;
        try {
            toVerify.verify(signingCert.getPublicKey());
            b = true;
        }
        catch (final GeneralSecurityException verifyFailed) {
            b = false;
        }
        return b;
    }
    
    @Override
    public int hashCode() {
        return this.trustRootIndex.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return other == this || (other instanceof BasicCertificateChainCleaner && Intrinsics.areEqual(((BasicCertificateChainCleaner)other).trustRootIndex, this.trustRootIndex));
    }
    
    static {
        Companion = new Companion(null);
    }
    
    @Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0005" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/BasicCertificateChainCleaner$Companion;", "", "()V", "MAX_SIGNERS", "", "okhttp" })
    public static final class Companion
    {
        private Companion() {
        }
    }
}
