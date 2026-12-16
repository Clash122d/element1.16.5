// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.List;
import javax.xml.crypto.MarshalException;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Node;
import javax.xml.crypto.XMLStructure;

public abstract class DOMStructure implements XMLStructure
{
    @Override
    public final boolean isFeatureSupported(final String feature) {
        if (feature == null) {
            throw new NullPointerException();
        }
        return false;
    }
    
    public abstract void marshal(final Node p0, final String p1, final DOMCryptoContext p2) throws MarshalException;
    
    protected boolean equalsContent(final List<XMLStructure> content, final List<XMLStructure> otherContent) {
        final int size = content.size();
        if (size != otherContent.size()) {
            return false;
        }
        for (int i = 0; i < size; ++i) {
            final XMLStructure oxs = otherContent.get(i);
            final XMLStructure xs = content.get(i);
            if (oxs instanceof javax.xml.crypto.dom.DOMStructure) {
                if (!(xs instanceof javax.xml.crypto.dom.DOMStructure)) {
                    return false;
                }
                final Node otherNode = ((javax.xml.crypto.dom.DOMStructure)oxs).getNode();
                final Node node = ((javax.xml.crypto.dom.DOMStructure)xs).getNode();
                if (!DOMUtils.nodesEqual(node, otherNode)) {
                    return false;
                }
            }
            else if (!xs.equals(oxs)) {
                return false;
            }
        }
        return true;
    }
}
