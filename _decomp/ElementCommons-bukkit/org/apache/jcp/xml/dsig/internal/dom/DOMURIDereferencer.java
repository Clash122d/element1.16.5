// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import org.apache.xml.security.utils.resolver.ResourceResolver;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.apache.xml.security.signature.XMLSignatureInput;
import javax.xml.crypto.URIReferenceException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Attr;
import javax.xml.crypto.dom.DOMURIReference;
import javax.xml.crypto.Data;
import javax.xml.crypto.XMLCryptoContext;
import javax.xml.crypto.URIReference;
import org.apache.xml.security.Init;
import javax.xml.crypto.URIDereferencer;

public final class DOMURIDereferencer implements URIDereferencer
{
    static final URIDereferencer INSTANCE;
    
    private DOMURIDereferencer() {
        Init.init();
    }
    
    @Override
    public Data dereference(final URIReference uriRef, final XMLCryptoContext context) throws URIReferenceException {
        if (uriRef == null) {
            throw new NullPointerException("uriRef cannot be null");
        }
        if (context == null) {
            throw new NullPointerException("context cannot be null");
        }
        final DOMURIReference domRef = (DOMURIReference)uriRef;
        final Attr uriAttr = (Attr)domRef.getHere();
        final String uri = uriRef.getURI();
        final DOMCryptoContext dcc = (DOMCryptoContext)context;
        final String baseURI = context.getBaseURI();
        final boolean secVal = Utils.secureValidation(context);
        if (uri != null && uri.length() != 0 && uri.charAt(0) == '#') {
            String id = uri.substring(1);
            if (id.startsWith("xpointer(id(")) {
                final int i1 = id.indexOf(39);
                final int i2 = id.indexOf(39, i1 + 1);
                id = id.substring(i1 + 1, i2);
            }
            final Node referencedElem = dcc.getElementById(id);
            if (referencedElem != null) {
                if (secVal) {
                    final Element start = referencedElem.getOwnerDocument().getDocumentElement();
                    if (!XMLUtils.protectAgainstWrappingAttack(start, (Element)referencedElem, id)) {
                        final String error = "Multiple Elements with the same ID " + id + " were detected";
                        throw new URIReferenceException(error);
                    }
                }
                final XMLSignatureInput result = new XMLSignatureInput(referencedElem);
                result.setSecureValidation(secVal);
                if (!uri.substring(1).startsWith("xpointer(id(")) {
                    result.setExcludeComments(true);
                }
                result.setMIMEType("text/xml");
                if (baseURI != null && baseURI.length() > 0) {
                    result.setSourceURI(baseURI.concat(uriAttr.getNodeValue()));
                }
                else {
                    result.setSourceURI(uriAttr.getNodeValue());
                }
                return new ApacheNodeSetData(result);
            }
        }
        try {
            final ResourceResolverContext resContext = new ResourceResolverContext(uriAttr, baseURI, secVal);
            final XMLSignatureInput in = ResourceResolver.resolve(resContext);
            if (in.isOctetStream()) {
                return new ApacheOctetStreamData(in);
            }
            return new ApacheNodeSetData(in);
        }
        catch (final Exception e) {
            throw new URIReferenceException(e);
        }
    }
    
    static {
        INSTANCE = new DOMURIDereferencer();
    }
}
