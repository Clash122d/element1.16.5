// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.ocsp;

import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Request;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.AlgorithmIdentifier;
import java.io.OutputStream;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.OCSPRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.Signature;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERBitString;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Sequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ocsp.TBSRequest;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.DERSequence;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1EncodableVector;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.cert.X509CertificateHolder;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.operator.ContentSigner;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.ASN1Encodable;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x500.X500Name;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.Extensions;
import ru.elementcraft.commons.__libraries__.org.bouncycastle.asn1.x509.GeneralName;
import java.util.List;

public class OCSPReqBuilder
{
    private List list;
    private GeneralName requestorName;
    private Extensions requestExtensions;
    
    public OCSPReqBuilder() {
        this.list = new ArrayList();
        this.requestorName = null;
        this.requestExtensions = null;
    }
    
    public OCSPReqBuilder addRequest(final CertificateID certificateID) {
        this.list.add(new RequestObject(certificateID, null));
        return this;
    }
    
    public OCSPReqBuilder addRequest(final CertificateID certificateID, final Extensions extensions) {
        this.list.add(new RequestObject(certificateID, extensions));
        return this;
    }
    
    public OCSPReqBuilder setRequestorName(final X500Name x500Name) {
        this.requestorName = new GeneralName(4, x500Name);
        return this;
    }
    
    public OCSPReqBuilder setRequestorName(final GeneralName requestorName) {
        this.requestorName = requestorName;
        return this;
    }
    
    public OCSPReqBuilder setRequestExtensions(final Extensions requestExtensions) {
        this.requestExtensions = requestExtensions;
        return this;
    }
    
    private OCSPReq generateRequest(final ContentSigner contentSigner, final X509CertificateHolder[] array) throws OCSPException {
        final Iterator iterator = this.list.iterator();
        final ASN1EncodableVector asn1EncodableVector = new ASN1EncodableVector();
        while (iterator.hasNext()) {
            try {
                asn1EncodableVector.add(((RequestObject)iterator.next()).toRequest());
                continue;
            }
            catch (final Exception ex) {
                throw new OCSPException("exception creating Request", ex);
            }
            break;
        }
        final TBSRequest tbsRequest = new TBSRequest(this.requestorName, new DERSequence(asn1EncodableVector), this.requestExtensions);
        Signature signature = null;
        if (contentSigner != null) {
            if (this.requestorName == null) {
                throw new OCSPException("requestorName must be specified if request is signed.");
            }
            try {
                final OutputStream outputStream = contentSigner.getOutputStream();
                outputStream.write(tbsRequest.getEncoded("DER"));
                outputStream.close();
            }
            catch (final Exception obj) {
                throw new OCSPException("exception processing TBSRequest: " + obj, obj);
            }
            final DERBitString derBitString = new DERBitString(contentSigner.getSignature());
            final AlgorithmIdentifier algorithmIdentifier = contentSigner.getAlgorithmIdentifier();
            if (array != null && array.length > 0) {
                final ASN1EncodableVector asn1EncodableVector2 = new ASN1EncodableVector();
                for (int i = 0; i != array.length; ++i) {
                    asn1EncodableVector2.add(array[i].toASN1Structure());
                }
                signature = new Signature(algorithmIdentifier, derBitString, new DERSequence(asn1EncodableVector2));
            }
            else {
                signature = new Signature(algorithmIdentifier, derBitString);
            }
        }
        return new OCSPReq(new OCSPRequest(tbsRequest, signature));
    }
    
    public OCSPReq build() throws OCSPException {
        return this.generateRequest(null, null);
    }
    
    public OCSPReq build(final ContentSigner contentSigner, final X509CertificateHolder[] array) throws OCSPException, IllegalArgumentException {
        if (contentSigner == null) {
            throw new IllegalArgumentException("no signer specified");
        }
        return this.generateRequest(contentSigner, array);
    }
    
    private class RequestObject
    {
        CertificateID certId;
        Extensions extensions;
        
        public RequestObject(final CertificateID certId, final Extensions extensions) {
            this.certId = certId;
            this.extensions = extensions;
        }
        
        public Request toRequest() throws Exception {
            return new Request(this.certId.toASN1Primitive(), this.extensions);
        }
    }
}
