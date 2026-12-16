// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xalan.processor;

import java.util.List;
import org.apache.xalan.res.XSLMessages;
import java.util.ArrayList;
import org.xml.sax.SAXException;
import org.apache.xalan.templates.ElemTemplateElement;
import javax.xml.transform.SourceLocator;
import org.apache.xalan.templates.KeyDeclaration;
import org.xml.sax.Attributes;

class ProcessorKey extends XSLTElementProcessor
{
    static final long serialVersionUID = 4285205417566822979L;
    
    public void startElement(final StylesheetHandler handler, final String uri, final String localName, final String rawName, final Attributes attributes) throws SAXException {
        final KeyDeclaration kd = new KeyDeclaration(handler.getStylesheet(), handler.nextUid());
        kd.setDOMBackPointer(handler.getOriginatingNode());
        kd.setLocaterInfo(handler.getLocator());
        this.setPropertiesFromAttributes(handler, rawName, attributes, kd);
        handler.getStylesheet().setKey(kd);
    }
    
    void setPropertiesFromAttributes(final StylesheetHandler handler, final String rawName, final Attributes attributes, final ElemTemplateElement target) throws SAXException {
        final XSLTElementDef def = this.getElemDef();
        final List processedDefs = new ArrayList();
        for (int nAttrs = attributes.getLength(), i = 0; i < nAttrs; ++i) {
            final String attrUri = attributes.getURI(i);
            final String attrLocalName = attributes.getLocalName(i);
            final XSLTAttributeDef attrDef = def.getAttributeDef(attrUri, attrLocalName);
            if (null == attrDef) {
                handler.error(attributes.getQName(i) + "attribute is not allowed on the " + rawName + " element!", null);
            }
            else {
                final String valueString = attributes.getValue(i);
                if (valueString.indexOf("key(") >= 0) {
                    handler.error(XSLMessages.createMessage("ER_INVALID_KEY_CALL", null), null);
                }
                processedDefs.add(attrDef);
                attrDef.setAttrValue(handler, attrUri, attrLocalName, attributes.getQName(i), attributes.getValue(i), target);
            }
        }
        final XSLTAttributeDef[] attrDefs = def.getAttributes();
        for (int nAttrDefs = attrDefs.length, j = 0; j < nAttrDefs; ++j) {
            final XSLTAttributeDef attrDef = attrDefs[j];
            final String defVal = attrDef.getDefault();
            if (null != defVal && !processedDefs.contains(attrDef)) {
                attrDef.setDefAttrValue(handler, target);
            }
            if (attrDef.getRequired() && !processedDefs.contains(attrDef)) {
                handler.error(XSLMessages.createMessage("ER_REQUIRES_ATTRIB", new Object[] { rawName, attrDef.getName() }), null);
            }
        }
    }
}
