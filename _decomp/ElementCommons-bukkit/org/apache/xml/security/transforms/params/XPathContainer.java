// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.params;

import org.w3c.dom.Text;
import org.w3c.dom.Node;
import org.w3c.dom.Document;
import org.apache.xml.security.transforms.TransformParam;
import org.apache.xml.security.utils.SignatureElementProxy;

public class XPathContainer extends SignatureElementProxy implements TransformParam
{
    public XPathContainer(final Document doc) {
        super(doc);
    }
    
    public void setXPath(final String xpath) {
        Node childNode = this.getElement().getFirstChild();
        while (childNode != null) {
            final Node nodeToBeRemoved = childNode;
            childNode = childNode.getNextSibling();
            this.getElement().removeChild(nodeToBeRemoved);
        }
        final Text xpathText = this.createText(xpath);
        this.appendSelf(xpathText);
    }
    
    public String getXPath() {
        return this.getTextFromTextChild();
    }
    
    @Override
    public String getBaseLocalName() {
        return "XPath";
    }
}
