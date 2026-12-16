// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.operations;

import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XNumber;
import org.apache.xpath.objects.XObject;

public class Quo extends Operation
{
    static final long serialVersionUID = 693765299196169905L;
    
    public XObject operate(final XObject left, final XObject right) throws TransformerException {
        return new XNumber((int)(left.num() / right.num()));
    }
}
