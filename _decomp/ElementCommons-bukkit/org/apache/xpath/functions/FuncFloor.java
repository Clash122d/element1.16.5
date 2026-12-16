// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;

public class FuncFloor extends FunctionOneArg
{
    static final long serialVersionUID = 2326752233236309265L;
    
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        return new XNumber(Math.floor(this.m_arg0.execute(xctxt).num()));
    }
}
