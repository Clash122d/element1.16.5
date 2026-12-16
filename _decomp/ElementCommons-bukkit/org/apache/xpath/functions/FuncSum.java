// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xml.utils.XMLString;
import org.apache.xml.dtm.DTM;
import org.apache.xml.dtm.DTMIterator;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;

public class FuncSum extends FunctionOneArg
{
    static final long serialVersionUID = -2719049259574677519L;
    
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        final DTMIterator nodes = this.m_arg0.asIterator(xctxt, xctxt.getCurrentNode());
        double sum = 0.0;
        int pos;
        while (-1 != (pos = nodes.nextNode())) {
            final DTM dtm = nodes.getDTM(pos);
            final XMLString s = dtm.getStringValue(pos);
            if (null != s) {
                sum += s.toDouble();
            }
        }
        nodes.detach();
        return new XNumber(sum);
    }
}
