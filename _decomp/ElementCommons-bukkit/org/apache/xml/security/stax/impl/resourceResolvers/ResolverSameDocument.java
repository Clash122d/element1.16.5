// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.resourceResolvers;

import org.apache.xml.security.exceptions.XMLSecurityException;
import java.io.InputStream;
import javax.xml.stream.events.Attribute;
import javax.xml.namespace.QName;
import org.apache.xml.security.stax.ext.XMLSecurityConstants;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import org.apache.xml.security.stax.ext.XMLSecurityUtils;
import org.apache.xml.security.stax.ext.ResourceResolverLookup;
import org.apache.xml.security.stax.ext.ResourceResolver;

public class ResolverSameDocument implements ResourceResolver, ResourceResolverLookup
{
    private String id;
    private boolean firstElementOccured;
    
    public ResolverSameDocument() {
        this.firstElementOccured = false;
    }
    
    public ResolverSameDocument(final String uri) {
        this.firstElementOccured = false;
        this.id = XMLSecurityUtils.dropReferenceMarker(uri);
    }
    
    public String getId() {
        return this.id;
    }
    
    @Override
    public ResourceResolverLookup canResolve(final String uri, final String baseURI) {
        if (uri == null || (!uri.isEmpty() && uri.charAt(0) != '#')) {
            return null;
        }
        if (uri.startsWith("#xpointer")) {
            return null;
        }
        return this;
    }
    
    @Override
    public ResourceResolver newInstance(final String uri, final String baseURI) {
        return new ResolverSameDocument(uri);
    }
    
    @Override
    public boolean isSameDocumentReference() {
        return true;
    }
    
    @Override
    public boolean matches(final XMLSecStartElement xmlSecStartElement) {
        return this.matches(xmlSecStartElement, XMLSecurityConstants.ATT_NULL_Id);
    }
    
    public boolean matches(final XMLSecStartElement xmlSecStartElement, final QName idAttributeNS) {
        if (this.id.isEmpty()) {
            return !this.firstElementOccured && (this.firstElementOccured = true);
        }
        final Attribute attribute = xmlSecStartElement.getAttributeByName(idAttributeNS);
        return attribute != null && attribute.getValue().equals(this.id);
    }
    
    @Override
    public InputStream getInputStreamFromExternalReference() throws XMLSecurityException {
        return null;
    }
}
