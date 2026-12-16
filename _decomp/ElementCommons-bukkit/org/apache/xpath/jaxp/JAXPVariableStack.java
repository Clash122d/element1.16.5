// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.jaxp;

import javax.xml.transform.TransformerException;
import org.apache.xpath.res.XPATHMessages;
import org.apache.xpath.objects.XObject;
import org.apache.xml.utils.QName;
import org.apache.xpath.XPathContext;
import javax.xml.xpath.XPathVariableResolver;
import org.apache.xpath.VariableStack;

public class JAXPVariableStack extends VariableStack
{
    private final XPathVariableResolver resolver;
    
    public JAXPVariableStack(final XPathVariableResolver resolver) {
        super(2);
        this.resolver = resolver;
    }
    
    public XObject getVariableOrParam(final XPathContext xctxt, final QName qname) throws TransformerException, IllegalArgumentException {
        if (qname == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "Variable qname" });
            throw new IllegalArgumentException(fmsg);
        }
        final javax.xml.namespace.QName name = new javax.xml.namespace.QName(qname.getNamespace(), qname.getLocalPart());
        final Object varValue = this.resolver.resolveVariable(name);
        if (varValue == null) {
            final String fmsg2 = XPATHMessages.createXPATHMessage("ER_RESOLVE_VARIABLE_RETURNS_NULL", new Object[] { name.toString() });
            throw new TransformerException(fmsg2);
        }
        return XObject.create(varValue, xctxt);
    }
}
