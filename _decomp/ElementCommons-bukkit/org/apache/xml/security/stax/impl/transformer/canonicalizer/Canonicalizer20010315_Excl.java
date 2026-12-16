// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.transformer.canonicalizer;

import org.apache.xml.security.stax.ext.stax.XMLSecEventFactory;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.Collections;
import org.apache.xml.security.stax.ext.stax.XMLSecNamespace;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;
import java.util.ArrayList;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.util.Map;
import java.util.List;

public abstract class Canonicalizer20010315_Excl extends CanonicalizerBase
{
    public static final String INCLUSIVE_NAMESPACES_PREFIX_LIST = "inclusiveNamespacePrefixList";
    public static final String PROPAGATE_DEFAULT_NAMESPACE = "propagateDefaultNamespace";
    protected List<String> inclusiveNamespaces;
    protected boolean propagateDefaultNamespace;
    
    public Canonicalizer20010315_Excl(final boolean includeComments) {
        super(includeComments);
        this.propagateDefaultNamespace = false;
    }
    
    @Override
    public void setProperties(final Map<String, Object> properties) throws XMLSecurityException {
        this.inclusiveNamespaces = getPrefixList(properties.get("inclusiveNamespacePrefixList"));
        final Boolean propagateDfltNs = properties.get("propagateDefaultNamespace");
        if (propagateDfltNs != null) {
            this.propagateDefaultNamespace = propagateDfltNs;
        }
    }
    
    protected static List<String> getPrefixList(final List<String> inclusiveNamespaces) {
        if (inclusiveNamespaces == null || inclusiveNamespaces.isEmpty()) {
            return null;
        }
        final List<String> prefixes = new ArrayList<String>(inclusiveNamespaces.size());
        for (int i = 0; i < inclusiveNamespaces.size(); ++i) {
            final String s = inclusiveNamespaces.get(i).intern();
            if ("#default".equals(s)) {
                prefixes.add("");
            }
            else {
                prefixes.add(s);
            }
        }
        return prefixes;
    }
    
    @Override
    protected List<XMLSecNamespace> getCurrentUtilizedNamespaces(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        List<XMLSecNamespace> utilizedNamespaces = Collections.emptyList();
        final XMLSecNamespace elementNamespace = xmlSecStartElement.getElementNamespace();
        final XMLSecNamespace found = (XMLSecNamespace)outputStack.containsOnStack(elementNamespace);
        if (found == null || found.getNamespaceURI() == null || !found.getNamespaceURI().equals(elementNamespace.getNamespaceURI())) {
            utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
            utilizedNamespaces.add(elementNamespace);
            outputStack.peek().add(elementNamespace);
        }
        final List<XMLSecAttribute> comparableAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        for (int i = 0; i < comparableAttributes.size(); ++i) {
            final XMLSecAttribute comparableAttribute = comparableAttributes.get(i);
            final XMLSecNamespace attributeNamespace = comparableAttribute.getAttributeNamespace();
            if (!"xml".equals(attributeNamespace.getPrefix())) {
                if (attributeNamespace.getNamespaceURI() != null) {
                    if (!attributeNamespace.getNamespaceURI().isEmpty()) {
                        final XMLSecNamespace resultNamespace = (XMLSecNamespace)outputStack.containsOnStack(attributeNamespace);
                        if (resultNamespace == null || resultNamespace.getNamespaceURI() == null || !resultNamespace.getNamespaceURI().equals(attributeNamespace.getNamespaceURI())) {
                            if (utilizedNamespaces == Collections.emptyList()) {
                                utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
                            }
                            utilizedNamespaces.add(attributeNamespace);
                            outputStack.peek().add(attributeNamespace);
                        }
                    }
                }
            }
        }
        if (this.inclusiveNamespaces != null) {
            for (int i = 0; i < this.inclusiveNamespaces.size(); ++i) {
                final String prefix = this.inclusiveNamespaces.get(i);
                String ns = xmlSecStartElement.getNamespaceURI(prefix);
                if (ns == null && prefix.isEmpty()) {
                    ns = "";
                }
                else if (ns == null) {
                    continue;
                }
                final XMLSecNamespace comparableNamespace = XMLSecEventFactory.createXMLSecNamespace(prefix, ns);
                final XMLSecNamespace resultNamespace2 = (XMLSecNamespace)outputStack.containsOnStack(comparableNamespace);
                if (resultNamespace2 == null || resultNamespace2.getNamespaceURI() == null || !resultNamespace2.getNamespaceURI().equals(comparableNamespace.getNamespaceURI()) || (this.firstCall && this.propagateDefaultNamespace && !utilizedNamespaces.contains(comparableNamespace))) {
                    if (utilizedNamespaces == Collections.emptyList()) {
                        utilizedNamespaces = new ArrayList<XMLSecNamespace>(2);
                    }
                    utilizedNamespaces.add(comparableNamespace);
                    outputStack.peek().add(comparableNamespace);
                }
            }
        }
        return utilizedNamespaces;
    }
    
    @Override
    protected List<XMLSecNamespace> getInitialUtilizedNamespaces(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        return this.getCurrentUtilizedNamespaces(xmlSecStartElement, outputStack);
    }
    
    @Override
    protected List<XMLSecAttribute> getInitialUtilizedAttributes(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        List<XMLSecAttribute> utilizedAttributes = Collections.emptyList();
        final List<XMLSecAttribute> comparableAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        for (int i = 0; i < comparableAttributes.size(); ++i) {
            final XMLSecAttribute comparableAttribute = comparableAttributes.get(i);
            if (utilizedAttributes == Collections.emptyList()) {
                utilizedAttributes = new ArrayList<XMLSecAttribute>(2);
            }
            utilizedAttributes.add(comparableAttribute);
        }
        return utilizedAttributes;
    }
}
