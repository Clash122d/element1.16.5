// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XBoolean;
import org.apache.xpath.objects.XObject;

public class Gte extends Operation
{
    static final long serialVersionUID = 9142945909906680220L;
    
    public XObject operate(final XObject left, final XObject right) throws TransformerException {
        return left.greaterThanOrEqual(right) ? XBoolean.S_TRUE : XBoolean.S_FALSE;
    }
}
