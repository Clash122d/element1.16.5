// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.poifs.crypt.agile;

import ru.elementcraft.commons.__libraries__.org.apache.commons.codec.binary.Base64;
import java.util.Iterator;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import org.apache.poi.EncryptedDocumentException;
import org.w3c.dom.Document;
import java.util.ArrayList;
import java.util.List;

public class EncryptionDocument
{
    static final String ENC_NS = "http://schemas.microsoft.com/office/2006/encryption";
    private KeyData keyData;
    private DataIntegrity dataIntegrity;
    private final List<KeyEncryptor> keyEncryptors;
    
    public EncryptionDocument() {
        this.keyEncryptors = new ArrayList<KeyEncryptor>();
    }
    
    public void parse(final Document doc) {
        final Element encryption = doc.getDocumentElement();
        if (!"http://schemas.microsoft.com/office/2006/encryption".equals(encryption.getNamespaceURI()) || !"encryption".equals(encryption.getLocalName())) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        this.keyData = new KeyData(encryption);
        this.dataIntegrity = new DataIntegrity(encryption);
        final Element keyEncryptors = getTag(encryption, "http://schemas.microsoft.com/office/2006/encryption", "keyEncryptors");
        if (keyEncryptors == null) {
            throw new EncryptedDocumentException("Unable to parse encryption descriptor");
        }
        final NodeList ke = keyEncryptors.getElementsByTagNameNS("http://schemas.microsoft.com/office/2006/encryption", "keyEncryptor");
        for (int i = 0; i < ke.getLength(); ++i) {
            this.keyEncryptors.add(new KeyEncryptor((Element)ke.item(i)));
        }
    }
    
    public void write(final Document doc) {
        doc.setXmlStandalone(true);
        final Element encryption = (Element)doc.appendChild(doc.createElementNS("http://schemas.microsoft.com/office/2006/encryption", "encryption"));
        if (this.keyData != null) {
            this.keyData.write(encryption);
        }
        if (this.dataIntegrity != null) {
            this.dataIntegrity.write(encryption);
        }
        final Element keyEncryptors = (Element)encryption.appendChild(doc.createElement("keyEncryptors"));
        boolean hasPass = false;
        boolean hasCert = false;
        for (final KeyEncryptor ke : this.keyEncryptors) {
            ke.write(keyEncryptors);
            hasPass |= (ke.getPasswordKeyEncryptor() != null);
            hasCert |= (ke.getCertificateKeyEncryptor() != null);
        }
        if (hasPass) {
            encryption.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:p", "http://schemas.microsoft.com/office/2006/keyEncryptor/password");
        }
        if (hasCert) {
            encryption.setAttributeNS("http://www.w3.org/2000/xmlns/", "xmlns:c", "http://schemas.microsoft.com/office/2006/keyEncryptor/certificate");
        }
    }
    
    public KeyData getKeyData() {
        return this.keyData;
    }
    
    public void setKeyData(final KeyData keyData) {
        this.keyData = keyData;
    }
    
    public DataIntegrity getDataIntegrity() {
        return this.dataIntegrity;
    }
    
    public void setDataIntegrity(final DataIntegrity dataIntegrity) {
        this.dataIntegrity = dataIntegrity;
    }
    
    public List<KeyEncryptor> getKeyEncryptors() {
        return this.keyEncryptors;
    }
    
    static Element getTag(final Element el, final String ns, final String name) {
        if (el == null) {
            return null;
        }
        final NodeList nl = el.getElementsByTagNameNS(ns, name);
        return (nl.getLength() > 0) ? ((Element)nl.item(0)) : null;
    }
    
    static Integer getIntAttr(final Element el, final String name) {
        final String at = el.getAttribute(name);
        return at.isEmpty() ? null : Integer.valueOf(at);
    }
    
    static byte[] getBinAttr(final Element el, final String name) {
        final String at = el.getAttribute(name);
        return (byte[])(at.isEmpty() ? null : Base64.decodeBase64(at));
    }
    
    static void setIntAttr(final Element el, final String name, final Integer val) {
        setAttr(el, name, (val == null) ? null : val.toString());
    }
    
    static void setAttr(final Element el, final String name, final String val) {
        if (val != null) {
            el.setAttribute(name, val);
        }
    }
    
    static void setBinAttr(final Element el, final String name, final byte[] val) {
        if (val != null) {
            setAttr(el, name, Base64.encodeBase64String(val));
        }
    }
}
