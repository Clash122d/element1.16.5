// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Text;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import java.math.BigInteger;

public final class DOMCryptoBinary extends DOMStructure
{
    private final BigInteger bigNum;
    private final String value;
    
    public DOMCryptoBinary(final BigInteger bigNum) {
        if (bigNum == null) {
            throw new NullPointerException("bigNum is null");
        }
        this.bigNum = bigNum;
        final byte[] bytes = XMLUtils.getBytes(bigNum, bigNum.bitLength());
        this.value = XMLUtils.encodeToString(bytes);
    }
    
    public DOMCryptoBinary(final Node cbNode) throws MarshalException {
        this.value = cbNode.getNodeValue();
        try {
            this.bigNum = new BigInteger(1, XMLUtils.decode(((Text)cbNode).getData()));
        }
        catch (final Exception ex) {
            throw new MarshalException(ex);
        }
    }
    
    public BigInteger getBigNum() {
        return this.bigNum;
    }
    
    @Override
    public void marshal(final Node parent, final String prefix, final DOMCryptoContext context) throws MarshalException {
        parent.appendChild(DOMUtils.getOwnerDocument(parent).createTextNode(this.value));
    }
}
