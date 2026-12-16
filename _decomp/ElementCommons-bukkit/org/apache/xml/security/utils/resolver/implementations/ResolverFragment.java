// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils.resolver.implementations;

import org.slf4j.LoggerFactory;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.utils.resolver.ResourceResolverException;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.utils.resolver.ResourceResolverContext;
import org.slf4j.Logger;
import org.apache.xml.security.utils.resolver.ResourceResolverSpi;

public class ResolverFragment extends ResourceResolverSpi
{
    private static final Logger LOG;
    
    @Override
    public XMLSignatureInput engineResolveURI(final ResourceResolverContext context) throws ResourceResolverException {
        final Document doc = context.attr.getOwnerElement().getOwnerDocument();
        Node selectedElem = null;
        if (context.uriToResolve.isEmpty()) {
            ResolverFragment.LOG.debug("ResolverFragment with empty URI (means complete document)");
            selectedElem = doc;
        }
        else {
            final String id = context.uriToResolve.substring(1);
            selectedElem = doc.getElementById(id);
            if (selectedElem == null) {
                final Object[] exArgs = { id };
                throw new ResourceResolverException("signature.Verification.MissingID", exArgs, context.uriToResolve, context.baseUri);
            }
            if (context.secureValidation) {
                final Element start = context.attr.getOwnerDocument().getDocumentElement();
                if (!XMLUtils.protectAgainstWrappingAttack(start, id)) {
                    final Object[] exArgs2 = { id };
                    throw new ResourceResolverException("signature.Verification.MultipleIDs", exArgs2, context.uriToResolve, context.baseUri);
                }
            }
            ResolverFragment.LOG.debug("Try to catch an Element with ID {} and Element was {}", (Object)id, (Object)selectedElem);
        }
        final XMLSignatureInput result = new XMLSignatureInput(selectedElem);
        result.setSecureValidation(context.secureValidation);
        result.setExcludeComments(true);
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
        if (context.uriToResolve == null) {
            ResolverFragment.LOG.debug("Quick fail for null uri");
            return false;
        }
        if (context.uriToResolve.isEmpty() || (context.uriToResolve.charAt(0) == '#' && !context.uriToResolve.startsWith("#xpointer("))) {
            ResolverFragment.LOG.debug("State I can resolve reference: \"{}\"", (Object)context.uriToResolve);
            return true;
        }
        ResolverFragment.LOG.debug("Do not seem to be able to resolve reference: \"{}\"", (Object)context.uriToResolve);
        return false;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)ResolverFragment.class);
    }
}
