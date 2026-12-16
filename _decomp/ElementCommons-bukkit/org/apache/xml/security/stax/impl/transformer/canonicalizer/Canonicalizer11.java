// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.transformer.canonicalizer;

import javax.xml.namespace.QName;
import java.util.ArrayList;
import java.util.Collections;
import org.apache.xml.security.stax.ext.stax.XMLSecAttribute;
import java.util.List;
import org.apache.xml.security.stax.ext.stax.XMLSecEvent;
import org.apache.xml.security.stax.ext.stax.XMLSecStartElement;

public class Canonicalizer11 extends CanonicalizerBase
{
    public Canonicalizer11(final boolean includeComments) {
        super(includeComments);
    }
    
    @Override
    protected List<XMLSecAttribute> getInitialUtilizedAttributes(final XMLSecStartElement xmlSecStartElement, final C14NStack<XMLSecEvent> outputStack) {
        List<XMLSecAttribute> utilizedAttributes = Collections.emptyList();
        final List<XMLSecAttribute> visibleAttributes = new ArrayList<XMLSecAttribute>();
        xmlSecStartElement.getAttributesFromCurrentScope(visibleAttributes);
        for (int i = 0; i < visibleAttributes.size(); ++i) {
            final XMLSecAttribute comparableAttribute = visibleAttributes.get(i);
            final QName comparableAttributeName = comparableAttribute.getName();
            if ("xml".equals(comparableAttributeName.getPrefix())) {
                if (!"id".equals(comparableAttributeName.getLocalPart())) {
                    if (!"base".equals(comparableAttributeName.getLocalPart())) {
                        if (outputStack.containsOnStack(comparableAttribute) == null) {
                            if (utilizedAttributes == Collections.emptyList()) {
                                utilizedAttributes = new ArrayList<XMLSecAttribute>(2);
                            }
                            utilizedAttributes.add(comparableAttribute);
                            outputStack.peek().add(comparableAttribute);
                        }
                    }
                }
            }
        }
        final List<XMLSecAttribute> elementAttributes = xmlSecStartElement.getOnElementDeclaredAttributes();
        for (int j = 0; j < elementAttributes.size(); ++j) {
            final XMLSecAttribute comparableAttribute2 = elementAttributes.get(j);
            final QName attributeName = comparableAttribute2.getName();
            if (!"xml".equals(attributeName.getPrefix())) {
                if (utilizedAttributes == Collections.emptyList()) {
                    utilizedAttributes = new ArrayList<XMLSecAttribute>(2);
                }
                utilizedAttributes.add(comparableAttribute2);
            }
        }
        return utilizedAttributes;
    }
}
