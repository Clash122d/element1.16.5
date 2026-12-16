// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.dsig.facets;

import javax.xml.crypto.MarshalException;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.XMLObject;
import javax.xml.crypto.dsig.Reference;
import java.util.List;
import org.w3c.dom.Document;
import org.apache.poi.poifs.crypt.dsig.SignatureInfo;
import org.apache.poi.util.Internal;

@Internal
public interface SignatureFacet
{
    public static final String XML_NS = "http://www.w3.org/2000/xmlns/";
    public static final String XML_DIGSIG_NS = "http://www.w3.org/2000/09/xmldsig#";
    public static final String OO_DIGSIG_NS = "http://schemas.openxmlformats.org/package/2006/digital-signature";
    public static final String MS_DIGSIG_NS = "http://schemas.microsoft.com/office/2006/digsig";
    public static final String XADES_132_NS = "http://uri.etsi.org/01903/v1.3.2#";
    public static final String XADES_141_NS = "http://uri.etsi.org/01903/v1.4.1#";
    
    default void preSign(final SignatureInfo signatureInfo, final Document document, final List<Reference> references, final List<XMLObject> objects) throws XMLSignatureException {
    }
    
    default void postSign(final SignatureInfo signatureInfo, final Document document) throws MarshalException {
    }
}
