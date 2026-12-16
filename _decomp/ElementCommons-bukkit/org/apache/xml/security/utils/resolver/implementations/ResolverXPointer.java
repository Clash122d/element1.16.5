// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver.implementations;

import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.slf4j.Logger;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;

public class ResolverXPointer extends ResourceResolverSpi
{
    private static final Logger LOG;
    private static final String XP = "#xpointer(id(";
    private static final int XP_LENGTH;
    
    @Override
    public XMLSignatureInput engineResolveURI(final ResourceResolverContext context) throws ResourceResolverException {
        Node resultNode = null;
        final Document doc = context.attr.getOwnerElement().getOwnerDocument();
        if (isXPointerSlash(context.uriToResolve)) {
            resultNode = doc;
        }
        else if (isXPointerId(context.uriToResolve)) {
            final String id = getXPointerId(context.uriToResolve);
            resultNode = doc.getElementById(id);
            if (context.secureValidation) {
                final Element start = context.attr.getOwnerDocument().getDocumentElement();
                if (!XMLUtils.protectAgainstWrappingAttack(start, id)) {
                    final Object[] exArgs = { id };
                    throw new ResourceResolverException("signature.Verification.MultipleIDs", exArgs, context.uriToResolve, context.baseUri);
                }
            }
            if (resultNode == null) {
                final Object[] exArgs2 = { id };
                throw new ResourceResolverException("signature.Verification.MissingID", exArgs2, context.uriToResolve, context.baseUri);
            }
        }
        final XMLSignatureInput result = new XMLSignatureInput(resultNode);
        result.setSecureValidation(context.secureValidation);
        result.setMIMEType("text/xml");
        if (context.baseUri != null && context.baseUri.length() > 0) {
            result.setSourceURI(context.baseUri.concat(context.uriToResolve));
        }
        else {
            result.setSourceURI(context.uriToResolve);
        }
        return result;
    }
    
    @Override
    public boolean engineCanResolveURI(final ResourceResolverContext context) {
        return isXPointerSlash(context.uriToResolve) || isXPointerId(context.uriToResolve);
    }
    
    private static boolean isXPointerSlash(final String uri) {
        return "#xpointer(/)".equals(uri);
    }
    
    private static boolean isXPointerId(final String uri) {
        if (uri != null && uri.startsWith("#xpointer(id(") && uri.endsWith("))")) {
            final String idPlusDelim = uri.substring(ResolverXPointer.XP_LENGTH, uri.length() - 2);
            final int idLen = idPlusDelim.length() - 1;
            if ((idPlusDelim.charAt(0) == '\"' && idPlusDelim.charAt(idLen) == '\"') || (idPlusDelim.charAt(0) == '\'' && idPlusDelim.charAt(idLen) == '\'')) {
                ResolverXPointer.LOG.debug("Id = {}", (Object)idPlusDelim.substring(1, idLen));
                return true;
            }
        }
        return false;
    }
    
    private static String getXPointerId(final String uri) {
        if (uri.startsWith("#xpointer(id(") && uri.endsWith("))")) {
            final String idPlusDelim = uri.substring(ResolverXPointer.XP_LENGTH, uri.length() - 2);
            final int idLen = idPlusDelim.length() - 1;
            if ((idPlusDelim.charAt(0) == '\"' && idPlusDelim.charAt(idLen) == '\"') || (idPlusDelim.charAt(0) == '\'' && idPlusDelim.charAt(idLen) == '\'')) {
                return idPlusDelim.substring(1, idLen);
            }
        }
        return null;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ResolverXPointer.class);
        XP_LENGTH = "#xpointer(id(".length();
    }
}
