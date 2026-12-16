// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig.facets;

import javax.xml.crypto.dsig.DigestMethod;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import org.apache.poi.poifs.crypt.dsig.SignatureConfig;
import javax.xml.crypto.dsig.spec.DigestMethodParameterSpec;
import javax.xml.crypto.dsig.Reference;
import java.util.List;
import java.security.GeneralSecurityException;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.spec.TransformParameterSpec;
import javax.xml.crypto.dsig.Transform;
import org.apache.poi.poifs.crypt.dsig.SignatureInfo;
import org.apache.poi.util.Internal;

@Internal
final class SignatureFacetHelper
{
    private SignatureFacetHelper() {
    }
    
    static Transform newTransform(final SignatureInfo signatureInfo, final String canonicalizationMethod) throws XMLSignatureException {
        return newTransform(signatureInfo, canonicalizationMethod, null);
    }
    
    static Transform newTransform(final SignatureInfo signatureInfo, final String canonicalizationMethod, final TransformParameterSpec paramSpec) throws XMLSignatureException {
        try {
            return signatureInfo.getSignatureFactory().newTransform(canonicalizationMethod, paramSpec);
        }
        catch (final GeneralSecurityException e) {
            throw new XMLSignatureException("unknown canonicalization method: " + canonicalizationMethod, e);
        }
    }
    
    static Reference newReference(final SignatureInfo signatureInfo, final String uri, final List<Transform> transforms, final String type, final String id, final byte[] digestValue) throws XMLSignatureException {
        final SignatureConfig signatureConfig = signatureInfo.getSignatureConfig();
        final String digestMethodUri = signatureConfig.getDigestMethodUri();
        final XMLSignatureFactory sigFac = signatureInfo.getSignatureFactory();
        DigestMethod digestMethod;
        try {
            digestMethod = sigFac.newDigestMethod(digestMethodUri, null);
        }
        catch (final GeneralSecurityException e) {
            throw new XMLSignatureException("unknown digest method uri: " + digestMethodUri, e);
        }
        return (digestValue == null) ? sigFac.newReference(uri, digestMethod, transforms, type, id) : sigFac.newReference(uri, digestMethod, transforms, type, id, digestValue);
    }
}
