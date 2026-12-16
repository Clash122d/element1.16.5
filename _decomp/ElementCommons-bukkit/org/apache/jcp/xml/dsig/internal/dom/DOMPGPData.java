// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Iterator;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import javax.xml.crypto.XMLStructure;
import java.util.List;
import javax.xml.crypto.dsig.keyinfo.PGPData;

public final class DOMPGPData extends DOMStructure implements PGPData
{
    private final byte[] keyId;
    private final byte[] keyPacket;
    private final List<XMLStructure> externalElements;
    
    public DOMPGPData(final byte[] keyPacket, final List<? extends XMLStructure> other) {
        if (keyPacket == null) {
            throw new NullPointerException("keyPacket cannot be null");
        }
        if (other == null || other.isEmpty()) {
            this.externalElements = Collections.emptyList();
        }
        else {
            this.externalElements = Collections.unmodifiableList((List<? extends XMLStructure>)new ArrayList<XMLStructure>(other));
            for (int i = 0, size = this.externalElements.size(); i < size; ++i) {
                if (!(this.externalElements.get(i) instanceof XMLStructure)) {
                    throw new ClassCastException("other[" + i + "] is not a valid PGPData type");
                }
            }
        }
        this.keyPacket = keyPacket.clone();
        this.checkKeyPacket(keyPacket);
        this.keyId = null;
    }
    
    public DOMPGPData(final byte[] keyId, final byte[] keyPacket, final List<? extends XMLStructure> other) {
        if (keyId == null) {
            throw new NullPointerException("keyId cannot be null");
        }
        if (keyId.length != 8) {
            throw new IllegalArgumentException("keyId must be 8 bytes long");
        }
        if (other == null || other.isEmpty()) {
            this.externalElements = Collections.emptyList();
        }
        else {
            this.externalElements = Collections.unmodifiableList((List<? extends XMLStructure>)new ArrayList<XMLStructure>(other));
            for (int i = 0, size = this.externalElements.size(); i < size; ++i) {
                if (!(this.externalElements.get(i) instanceof XMLStructure)) {
                    throw new ClassCastException("other[" + i + "] is not a valid PGPData type");
                }
            }
        }
        this.keyId = keyId.clone();
        this.keyPacket = (byte[])((keyPacket == null) ? null : ((byte[])keyPacket.clone()));
        if (keyPacket != null) {
            this.checkKeyPacket(keyPacket);
        }
    }
    
    public DOMPGPData(final Element pdElem) throws MarshalException {
        byte[] pgpKeyId = null;
        byte[] pgpKeyPacket = null;
        final List<XMLStructure> other = new ArrayList<XMLStructure>();
        for (Node firstChild = pdElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 1) {
                final Element childElem = (Element)firstChild;
                final String localName = childElem.getLocalName();
                final String namespace = childElem.getNamespaceURI();
                if ("PGPKeyID".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    final String content = XMLUtils.getFullTextChildrenFromNode(childElem);
                    pgpKeyId = XMLUtils.decode(content);
                }
                else if ("PGPKeyPacket".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    final String content = XMLUtils.getFullTextChildrenFromNode(childElem);
                    pgpKeyPacket = XMLUtils.decode(content);
                }
                else {
                    other.add(new javax.xml.crypto.dom.DOMStructure(childElem));
                }
            }
        }
        this.keyId = pgpKeyId;
        this.keyPacket = pgpKeyPacket;
        this.externalElements = Collections.unmodifiableList((List<? extends XMLStructure>)other);
    }
    
    @Override
    public byte[] getKeyId() {
        return (byte[])((this.keyId == null) ? null : ((byte[])this.keyId.clone()));
    }
    
    @Override
    public byte[] getKeyPacket() {
        return (byte[])((this.keyPacket == null) ? null : ((byte[])this.keyPacket.clone()));
    }
    
    @Override
    public List<XMLStructure> getExternalElements() {
        return this.externalElements;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element pdElem = DOMUtils.createElement(ownerDoc, "PGPData", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        if (this.keyId != null) {
            final Element keyIdElem = DOMUtils.createElement(ownerDoc, "PGPKeyID", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            keyIdElem.appendChild(ownerDoc.createTextNode(XMLUtils.encodeToString(this.keyId)));
            pdElem.appendChild(keyIdElem);
        }
        if (this.keyPacket != null) {
            final Element keyPktElem = DOMUtils.createElement(ownerDoc, "PGPKeyPacket", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
            keyPktElem.appendChild(ownerDoc.createTextNode(XMLUtils.encodeToString(this.keyPacket)));
            pdElem.appendChild(keyPktElem);
        }
        for (final XMLStructure extElem : this.externalElements) {
            DOMUtils.appendChild(pdElem, ((javax.xml.crypto.dom.DOMStructure)extElem).getNode());
        }
        parent.appendChild(pdElem);
    }
    
    private void checkKeyPacket(final byte[] keyPacket) {
        if (keyPacket.length < 3) {
            throw new IllegalArgumentException("keypacket must be at least 3 bytes long");
        }
        final int tag = keyPacket[0];
        if ((tag & 0x80) != 0x80) {
            throw new IllegalArgumentException("keypacket tag is invalid: bit 7 is not set");
        }
        if ((tag & 0x40) != 0x40) {
            throw new IllegalArgumentException("old keypacket tag format is unsupported");
        }
        if ((tag & 0x6) != 0x6 && (tag & 0xE) != 0xE && (tag & 0x5) != 0x5 && (tag & 0x7) != 0x7) {
            throw new IllegalArgumentException("keypacket tag is invalid: must be 6, 14, 5, or 7");
        }
    }
}
