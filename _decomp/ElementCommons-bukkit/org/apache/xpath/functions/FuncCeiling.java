// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;

public class FuncCeiling extends FunctionOneArg
{
    static final long serialVersionUID = -1275988936390464739L;
    
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        return new XNumber(Math.ceil(this.m_arg0.execute(xctxt).num()));
    }
}
