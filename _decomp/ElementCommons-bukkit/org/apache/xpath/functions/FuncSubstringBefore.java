// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.functions;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XString;
import org.apache.xpath.objects.XObject;
import org.apache.xpath.XPathContext;

public class FuncSubstringBefore extends Function2Args
{
    static final long serialVersionUID = 4110547161672431775L;
    
    public XObject execute(final XPathContext xctxt) throws TransformerException {
        final String s1 = this.m_arg0.execute(xctxt).str();
        final String s2 = this.m_arg1.execute(xctxt).str();
        final int index = s1.indexOf(s2);
        return (-1 == index) ? XString.EMPTYSTRING : new XString(s1.substring(0, index));
    }
}
