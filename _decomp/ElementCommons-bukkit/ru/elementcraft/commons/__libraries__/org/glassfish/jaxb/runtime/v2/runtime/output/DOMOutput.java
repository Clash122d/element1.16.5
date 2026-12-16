// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.output;

import org.xml.sax.SAXException;
import org.xml.sax.ContentHandler;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.core.marshaller.SAX2DOMEx;
import org.w3c.dom.Node;
import ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.v2.runtime.AssociationMap;

public final class DOMOutput extends SAXOutput
{
    private final AssociationMap assoc;
    
    public DOMOutput(final Node node, final AssociationMap assoc) {
        super(new SAX2DOMEx(node));
        this.assoc = assoc;
        assert assoc != null;
    }
    
    private SAX2DOMEx getBuilder() {
        return (SAX2DOMEx)this.out;
    }
    
    @Override
    public void endStartTag() throws SAXException {
        super.endStartTag();
        final Object op = this.nsContext.getCurrent().getOuterPeer();
        if (op != null) {
            this.assoc.addOuter(this.getBuilder().getCurrentElement(), op);
        }
        final Object ip = this.nsContext.getCurrent().getInnerPeer();
        if (ip != null) {
            this.assoc.addInner(this.getBuilder().getCurrentElement(), ip);
        }
    }
}
