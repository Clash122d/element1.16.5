// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.okhttp3.internal.tls;

import java.security.cert.CertificateParsingException;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.okio.Utf8;
import java.util.Locale;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.HostnamesKt;
import ru.elementcraft.commons.__libraries__.okhttp3.internal.Util;
import java.security.cert.Certificate;
import javax.net.ssl.SSLException;
import java.security.cert.X509Certificate;
import kotlin.jvm.internal.Intrinsics;
import javax.net.ssl.SSLSession;
import org.jetbrains.annotations.NotNull;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import javax.net.ssl.HostnameVerifier;

@Metadata(mv = { 1, 8, 0 }, k = 1, xi = 48, d1 = { "\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0004H\u0002J\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u0018\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0018\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u001c\u0010\u0012\u001a\u00020\u000e2\b\u0010\u0013\u001a\u0004\u0018\u00010\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\bH\u0002J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\f\u0010\u0017\u001a\u00020\b*\u00020\bH\u0002J\f\u0010\u0018\u001a\u00020\u000e*\u00020\bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019" }, d2 = { "Lru/elementcraft/commons/__libraries__/okhttp3/internal/tls/OkHostnameVerifier;", "Ljavax/net/ssl/HostnameVerifier;", "()V", "ALT_DNS_NAME", "", "ALT_IPA_NAME", "allSubjectAltNames", "", "", "certificate", "Ljava/security/cert/X509Certificate;", "getSubjectAltNames", "type", "verify", "", "host", "session", "Ljavax/net/ssl/SSLSession;", "verifyHostname", "hostname", "pattern", "verifyIpAddress", "ipAddress", "asciiToLowercase", "isAscii", "okhttp" })
@SourceDebugExtension({ "SMAP\nOkHostnameVerifier.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OkHostnameVerifier.kt\nokhttp3/internal/tls/OkHostnameVerifier\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,208:1\n1747#2,3:209\n1747#2,3:212\n*S KotlinDebug\n*F\n+ 1 OkHostnameVerifier.kt\nokhttp3/internal/tls/OkHostnameVerifier\n*L\n63#1:209,3\n71#1:212,3\n*E\n" })
public final class OkHostnameVerifier implements HostnameVerifier
{
    @NotNull
    public static final OkHostnameVerifier INSTANCE;
    private static final int ALT_DNS_NAME = 2;
    private static final int ALT_IPA_NAME = 7;
    
    private OkHostnameVerifier() {
    }
    
    @Override
    public boolean verify(@NotNull final String host, @NotNull final SSLSession session) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(session, "session");
        boolean b;
        if (!this.isAscii(host)) {
            b = false;
        }
        else {
            boolean verify;
            try {
                final Certificate object = session.getPeerCertificates()[0];
                Intrinsics.checkNotNull(object, "null cannot be cast to non-null type java.security.cert.X509Certificate");
                verify = this.verify(host, (X509Certificate)object);
            }
            catch (final SSLException _) {
                verify = false;
            }
            b = verify;
        }
        return b;
    }
    
    public final boolean verify(@NotNull final String host, @NotNull final X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        return Util.canParseAsIpAddress(host) ? this.verifyIpAddress(host, certificate) : this.verifyHostname(host, certificate);
    }
    
    private final boolean verifyIpAddress(final String ipAddress, final X509Certificate certificate) {
        final String canonicalIpAddress = HostnamesKt.toCanonicalHost(ipAddress);
        final Iterable $this$any$iv = this.getSubjectAltNames(certificate, 7);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final String it = (String)element$iv;
                final int n = 0;
                if (Intrinsics.areEqual(canonicalIpAddress, HostnamesKt.toCanonicalHost(it))) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final boolean verifyHostname(final String hostname, final X509Certificate certificate) {
        final String hostname2 = this.asciiToLowercase(hostname);
        final Iterable $this$any$iv = this.getSubjectAltNames(certificate, 2);
        final int $i$f$any = 0;
        boolean b;
        if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
            b = false;
        }
        else {
            for (final Object element$iv : $this$any$iv) {
                final String it = (String)element$iv;
                final int n = 0;
                if (OkHostnameVerifier.INSTANCE.verifyHostname(hostname2, it)) {
                    b = true;
                    return b;
                }
            }
            b = false;
        }
        return b;
    }
    
    private final String asciiToLowercase(final String $this$asciiToLowercase) {
        String lowerCase;
        if (this.isAscii($this$asciiToLowercase)) {
            final Locale us = Locale.US;
            Intrinsics.checkNotNullExpressionValue(us, "US");
            Intrinsics.checkNotNullExpressionValue(lowerCase = $this$asciiToLowercase.toLowerCase(us), "this as java.lang.String).toLowerCase(locale)");
        }
        else {
            lowerCase = $this$asciiToLowercase;
        }
        return lowerCase;
    }
    
    private final boolean isAscii(final String $this$isAscii) {
        return $this$isAscii.length() == (int)Utf8.size$default($this$isAscii, 0, 0, 3, null);
    }
    
    private final boolean verifyHostname(final String hostname, final String pattern) {
        String hostname2 = hostname;
        String pattern2 = pattern;
        final CharSequence charSequence = hostname2;
        if (charSequence == null || charSequence.length() == 0 || StringsKt__StringsJVMKt.startsWith$default(hostname2, ".", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(hostname2, "..", false, 2, null)) {
            return false;
        }
        final CharSequence charSequence2 = pattern2;
        if (charSequence2 == null || charSequence2.length() == 0 || StringsKt__StringsJVMKt.startsWith$default(pattern2, ".", false, 2, null) || StringsKt__StringsJVMKt.endsWith$default(pattern2, "..", false, 2, null)) {
            return false;
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(hostname2, ".", false, 2, null)) {
            hostname2 += '.';
        }
        if (!StringsKt__StringsJVMKt.endsWith$default(pattern2, ".", false, 2, null)) {
            pattern2 += '.';
        }
        pattern2 = this.asciiToLowercase(pattern2);
        if (!StringsKt__StringsKt.contains$default(pattern2, "*", false, 2, null)) {
            return Intrinsics.areEqual(hostname2, pattern2);
        }
        if (!StringsKt__StringsJVMKt.startsWith$default(pattern2, "*.", false, 2, null) || StringsKt__StringsKt.indexOf$default(pattern2, '*', 1, false, 4, null) != -1) {
            return false;
        }
        if (hostname2.length() < pattern2.length()) {
            return false;
        }
        if (Intrinsics.areEqual("*.", pattern2)) {
            return false;
        }
        final String substring = pattern2.substring(1);
        Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
        final String suffix = substring;
        if (!StringsKt__StringsJVMKt.endsWith$default(hostname2, suffix, false, 2, null)) {
            return false;
        }
        final int suffixStartIndexInHostname = hostname2.length() - suffix.length();
        return suffixStartIndexInHostname <= 0 || StringsKt__StringsKt.lastIndexOf$default(hostname2, '.', suffixStartIndexInHostname - 1, false, 4, null) == -1;
    }
    
    @NotNull
    public final List<String> allSubjectAltNames(@NotNull final X509Certificate certificate) {
        Intrinsics.checkNotNullParameter(certificate, "certificate");
        final List altIpaNames = this.getSubjectAltNames(certificate, 7);
        final List altDnsNames = this.getSubjectAltNames(certificate, 2);
        return CollectionsKt___CollectionsKt.plus((Collection<? extends String>)altIpaNames, (Iterable<? extends String>)altDnsNames);
    }
    
    private final List<String> getSubjectAltNames(final X509Certificate certificate, final int type) {
        try {
            final Collection<List<?>> subjectAlternativeNames = certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return CollectionsKt__CollectionsKt.emptyList();
            }
            final Collection subjectAltNames = subjectAlternativeNames;
            final List result = new ArrayList();
            for (final List subjectAltName : subjectAltNames) {
                if (subjectAltName != null) {
                    if (subjectAltName.size() < 2) {
                        continue;
                    }
                    if (!Intrinsics.areEqual(subjectAltName.get(0), type)) {
                        continue;
                    }
                    final Object value = subjectAltName.get(1);
                    if (value == null) {
                        continue;
                    }
                    final Object altName = value;
                    result.add(altName);
                }
            }
            return result;
        }
        catch (final CertificateParsingException _) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
    }
    
    static {
        INSTANCE = new OkHostnameVerifier();
    }
}
