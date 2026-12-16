// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.processor;

import org.apache.xalan.templates.ElemTemplateElement;
import javax.xml.transform.TransformerException;
import org.xml.sax.SAXException;
import javax.xml.transform.SourceLocator;
import org.apache.xalan.templates.ElemAttributeSet;
import org.xml.sax.Attributes;

class ProcessorAttributeSet extends XSLTElementProcessor
{
    static final long serialVersionUID = -6473739251316787552L;
    
    public void startElement(final StylesheetHandler handler, final String uri, final String localName, final String rawName, final Attributes attributes) throws SAXException {
        final ElemAttributeSet eat = new ElemAttributeSet();
        eat.setLocaterInfo(handler.getLocator());
        try {
            eat.setPrefixes(handler.getNamespaceSupport());
        }
        catch (final TransformerException te) {
            throw new SAXException(te);
        }
        eat.setDOMBackPointer(handler.getOriginatingNode());
        this.setPropertiesFromAttributes(handler, rawName, attributes, eat);
        handler.getStylesheet().setAttributeSet(eat);
        final ElemTemplateElement parent = handler.getElemTemplateElement();
        parent.appendChild(eat);
        handler.pushElemTemplateElement(eat);
    }
    
    public void endElement(final StylesheetHandler handler, final String uri, final String localName, final String rawName) throws SAXException {
        handler.popElemTemplateElement();
    }
}
