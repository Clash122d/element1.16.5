// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.operations;

import org.apache.xpath.XPathContext;
import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;

public class Plus extends Operation
{
    static final long serialVersionUID = -4492072861616504256L;
    
    public XObject operate(final XObject left, final XObject right) throws TransformerException {
        return new XNumber(left.num() + right.num());
    }
    
    public double num(final XPathContext xctxt) throws TransformerException {
        return this.m_right.num(xctxt) + this.m_left.num(xctxt);
    }
}
