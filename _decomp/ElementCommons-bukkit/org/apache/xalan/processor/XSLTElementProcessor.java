// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.processor;

import java.util.List;
import org.apache.xalan.res.XSLMessages;
import java.util.ArrayList;
import org.xml.sax.helpers.AttributesImpl;
import org.xml.sax.Attributes;
import org.xml.sax.SAXException;
import org.xml.sax.InputSource;
import org.apache.xml.utils.IntStack;
import org.apache.xalan.templates.ElemTemplateElement;

public class XSLTElementProcessor extends ElemTemplateElement
{
    static final long serialVersionUID = 5597421564955304421L;
    private IntStack m_savedLastOrder;
    private XSLTElementDef m_elemDef;
    
    XSLTElementProcessor() {
    }
    
    XSLTElementDef getElemDef() {
        return this.m_elemDef;
    }
    
    void setElemDef(final XSLTElementDef def) {
        this.m_elemDef = def;
    }
    
    public InputSource resolveEntity(final StylesheetHandler handler, final String publicId, final String systemId) throws SAXException {
        return null;
    }
    
    public void notationDecl(final StylesheetHandler handler, final String name, final String publicId, final String systemId) {
    }
    
    public void unparsedEntityDecl(final StylesheetHandler handler, final String name, final String publicId, final String systemId, final String notationName) {
    }
    
    public void startNonText(final StylesheetHandler handler) throws SAXException {
    }
    
    public void startElement(final StylesheetHandler handler, final String uri, final String localName, final String rawName, final Attributes attributes) throws SAXException {
        if (this.m_savedLastOrder == null) {
            this.m_savedLastOrder = new IntStack();
        }
        this.m_savedLastOrder.push(this.getElemDef().getLastOrder());
        this.getElemDef().setLastOrder(-1);
    }
    
    public void endElement(final StylesheetHandler handler, final String uri, final String localName, final String rawName) throws SAXException {
        if (this.m_savedLastOrder != null && !this.m_savedLastOrder.empty()) {
            this.getElemDef().setLastOrder(this.m_savedLastOrder.pop());
        }
        if (!this.getElemDef().getRequiredFound()) {
            handler.error("ER_REQUIRED_ELEM_NOT_FOUND", new Object[] { this.getElemDef().getRequiredElem() }, null);
        }
    }
    
    public void characters(final StylesheetHandler handler, final char[] ch, final int start, final int length) throws SAXException {
        handler.error("ER_CHARS_NOT_ALLOWED", null, null);
    }
    
    public void ignorableWhitespace(final StylesheetHandler handler, final char[] ch, final int start, final int length) throws SAXException {
    }
    
    public void processingInstruction(final StylesheetHandler handler, final String target, final String data) throws SAXException {
    }
    
    public void skippedEntity(final StylesheetHandler handler, final String name) throws SAXException {
    }
    
    void setPropertiesFromAttributes(final StylesheetHandler handler, final String rawName, final Attributes attributes, final ElemTemplateElement target) throws SAXException {
        this.setPropertiesFromAttributes(handler, rawName, attributes, target, true);
    }
    
    Attributes setPropertiesFromAttributes(final StylesheetHandler handler, final String rawName, final Attributes attributes, final ElemTemplateElement target, final boolean throwError) throws SAXException {
        final XSLTElementDef def = this.getElemDef();
        AttributesImpl undefines = null;
        final boolean isCompatibleMode = (null != handler.getStylesheet() && handler.getStylesheet().getCompatibleMode()) || !throwError;
        if (isCompatibleMode) {
            undefines = new AttributesImpl();
        }
        final List processedDefs = new ArrayList();
        final List errorDefs = new ArrayList();
        for (int nAttrs = attributes.getLength(), i = 0; i < nAttrs; ++i) {
            String attrUri = attributes.getURI(i);
            if (null != attrUri && attrUri.length() == 0 && (attributes.getQName(i).startsWith("xmlns:") || attributes.getQName(i).equals("xmlns"))) {
                attrUri = "http://www.w3.org/XML/1998/namespace";
            }
            final String attrLocalName = attributes.getLocalName(i);
            final XSLTAttributeDef attrDef = def.getAttributeDef(attrUri, attrLocalName);
            if (null == attrDef) {
                if (!isCompatibleMode) {
                    handler.error("ER_ATTR_NOT_ALLOWED", new Object[] { attributes.getQName(i), rawName }, null);
                }
                else {
                    undefines.addAttribute(attrUri, attrLocalName, attributes.getQName(i), attributes.getType(i), attributes.getValue(i));
                }
            }
            else {
                if (handler.getStylesheetProcessor() == null) {
                    System.out.println("stylesheet processor null");
                }
                if (attrDef.getName().compareTo("*") == 0 && handler.getStylesheetProcessor().isSecureProcessing()) {
                    handler.error("ER_ATTR_NOT_ALLOWED", new Object[] { attributes.getQName(i), rawName }, null);
                }
                else {
                    final boolean success = attrDef.setAttrValue(handler, attrUri, attrLocalName, attributes.getQName(i), attributes.getValue(i), target);
                    if (success) {
                        processedDefs.add(attrDef);
                    }
                    else {
                        errorDefs.add(attrDef);
                    }
                }
            }
        }
        final XSLTAttributeDef[] attrDefs = def.getAttributes();
        for (int nAttrDefs = attrDefs.length, j = 0; j < nAttrDefs; ++j) {
            final XSLTAttributeDef attrDef = attrDefs[j];
            final String defVal = attrDef.getDefault();
            if (null != defVal && !processedDefs.contains(attrDef)) {
                attrDef.setDefAttrValue(handler, target);
            }
            if (attrDef.getRequired() && !processedDefs.contains(attrDef) && !errorDefs.contains(attrDef)) {
                handler.error(XSLMessages.createMessage("ER_REQUIRES_ATTRIB", new Object[] { rawName, attrDef.getName() }), null);
            }
        }
        return undefines;
    }
}
