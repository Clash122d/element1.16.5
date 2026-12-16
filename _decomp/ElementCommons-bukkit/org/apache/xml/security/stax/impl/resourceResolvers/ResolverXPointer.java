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
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.xml.security.stax.ext.ResourceResolverLookup;
import org.apache.xml.security.stax.ext.ResourceResolver;

public class ResolverXPointer implements ResourceResolver, ResourceResolverLookup
{
    private Pattern pattern;
    private String id;
    private boolean rootNodeOccured;
    
    public ResolverXPointer() {
        this.pattern = Pattern.compile("^#xpointer\\((/)|(id\\([\"']([^\"']*)[\"']\\))\\)");
        this.rootNodeOccured = false;
    }
    
    public ResolverXPointer(final String uri) {
        this.pattern = Pattern.compile("^#xpointer\\((/)|(id\\([\"']([^\"']*)[\"']\\))\\)");
        this.rootNodeOccured = false;
        final Matcher matcher = this.pattern.matcher(uri);
        if (matcher.find() && matcher.groupCount() == 3) {
            final String slash = matcher.group(1);
            if (slash != null) {
                this.id = null;
                return;
            }
            final String id = matcher.group(3);
            if (id != null) {
                this.id = id;
            }
        }
    }
    
    public String getId() {
        return this.id;
    }
    
    public boolean isRootNodeOccured() {
        return this.rootNodeOccured;
    }
    
    public void setRootNodeOccured(final boolean rootNodeOccured) {
        this.rootNodeOccured = rootNodeOccured;
    }
    
    @Override
    public ResourceResolverLookup canResolve(final String uri, final String baseURI) {
        if (uri != null && this.pattern.matcher(uri).find()) {
            return this;
        }
        return null;
    }
    
    @Override
    public ResourceResolver newInstance(final String uri, final String baseURI) {
        return new ResolverXPointer(uri);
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
        if (this.id == null) {
            return !this.rootNodeOccured && (this.rootNodeOccured = true);
        }
        final Attribute attribute = xmlSecStartElement.getAttributeByName(idAttributeNS);
        return attribute != null && attribute.getValue().equals(this.id);
    }
    
    @Override
    public InputStream getInputStreamFromExternalReference() throws XMLSecurityException {
        return null;
    }
}
