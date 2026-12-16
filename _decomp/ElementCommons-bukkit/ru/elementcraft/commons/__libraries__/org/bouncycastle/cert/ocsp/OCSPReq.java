// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentVerifierProvider;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Certificate;
import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extension;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1ObjectIdentifier;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Request;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Exception;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.CertIOException;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1InputStream;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.OCSPRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;

public class OCSPReq
{
    private static final X509CertificateHolder[] EMPTY_CERTS;
    private OCSPRequest req;
    private Extensions extensions;
    
    public OCSPReq(final OCSPRequest req) {
        this.req = req;
        this.extensions = req.getTbsRequest().getRequestExtensions();
    }
    
    public OCSPReq(final byte[] array) throws IOException {
        this(new ASN1InputStream(array));
    }
    
    private OCSPReq(final ASN1InputStream asn1InputStream) throws IOException {
        try {
            this.req = OCSPRequest.getInstance(asn1InputStream.readObject());
            if (this.req == null) {
                throw new CertIOException("malformed request: no request data found");
            }
            this.extensions = this.req.getTbsRequest().getRequestExtensions();
        }
        catch (final IllegalArgumentException ex) {
            throw new CertIOException("malformed request: " + ex.getMessage(), ex);
        }
        catch (final ClassCastException ex2) {
            throw new CertIOException("malformed request: " + ex2.getMessage(), ex2);
        }
        catch (final ASN1Exception ex3) {
            throw new CertIOException("malformed request: " + ex3.getMessage(), ex3);
        }
    }
    
    public int getVersionNumber() {
        return this.req.getTbsRequest().getVersion().intValueExact() + 1;
    }
    
    public GeneralName getRequestorName() {
        return GeneralName.getInstance(this.req.getTbsRequest().getRequestorName());
    }
    
    public Req[] getRequestList() {
        final ASN1Sequence requestList = this.req.getTbsRequest().getRequestList();
        final Req[] array = new Req[requestList.size()];
        for (int i = 0; i != array.length; ++i) {
            array[i] = new Req(Request.getInstance(requestList.getObjectAt(i)));
        }
        return array;
    }
    
    public boolean hasExtensions() {
        return this.extensions != null;
    }
    
    public Extension getExtension(final ASN1ObjectIdentifier asn1ObjectIdentifier) {
        if (this.extensions != null) {
            return this.extensions.getExtension(asn1ObjectIdentifier);
        }
        return null;
    }
    
    public List getExtensionOIDs() {
        return OCSPUtils.getExtensionOIDs(this.extensions);
    }
    
    public Set getCriticalExtensionOIDs() {
        return OCSPUtils.getCriticalExtensionOIDs(this.extensions);
    }
    
    public Set getNonCriticalExtensionOIDs() {
        return OCSPUtils.getNonCriticalExtensionOIDs(this.extensions);
    }
    
    public ASN1ObjectIdentifier getSignatureAlgOID() {
        if (!this.isSigned()) {
            return null;
        }
        return this.req.getOptionalSignature().getSignatureAlgorithm().getAlgorithm();
    }
    
    public byte[] getSignature() {
        if (!this.isSigned()) {
            return null;
        }
        return this.req.getOptionalSignature().getSignature().getOctets();
    }
    
    public X509CertificateHolder[] getCerts() {
        if (this.req.getOptionalSignature() == null) {
            return OCSPReq.EMPTY_CERTS;
        }
        final ASN1Sequence certs = this.req.getOptionalSignature().getCerts();
        if (certs != null) {
            final X509CertificateHolder[] array = new X509CertificateHolder[certs.size()];
            for (int i = 0; i != array.length; ++i) {
                array[i] = new X509CertificateHolder(Certificate.getInstance(certs.getObjectAt(i)));
            }
            return array;
        }
        return OCSPReq.EMPTY_CERTS;
    }
    
    public boolean isSigned() {
        return this.req.getOptionalSignature() != null;
    }
    
    public boolean isSignatureValid(final ContentVerifierProvider contentVerifierProvider) throws OCSPException {
        if (!this.isSigned()) {
            throw new OCSPException("attempt to verify signature on unsigned object");
        }
        try {
            final ContentVerifier value = contentVerifierProvider.get(this.req.getOptionalSignature().getSignatureAlgorithm());
            value.getOutputStream().write(this.req.getTbsRequest().getEncoded("DER"));
            return value.verify(this.getSignature());
        }
        catch (final Exception obj) {
            throw new OCSPException("exception processing signature: " + obj, obj);
        }
    }
    
    public byte[] getEncoded() throws IOException {
        return this.req.getEncoded();
    }
    
    static {
        EMPTY_CERTS = new X509CertificateHolder[0];
    }
}
