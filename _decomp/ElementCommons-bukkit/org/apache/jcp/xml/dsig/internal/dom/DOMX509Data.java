// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.util.Arrays;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.security.cert.CertificateException;
import java.io.InputStream;
import java.security.cert.CRLException;
import java.security.cert.CertificateEncodingException;
import org.w3c.dom.Document;
import javax.xml.crypto.dsig.keyinfo.X509IssuerSerial;
import javax.xml.crypto.dom.DOMCryptoContext;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.util.Collections;
import javax.xml.crypto.XMLStructure;
import java.security.cert.X509CRL;
import java.security.cert.X509Certificate;
import javax.security.auth.x500.X500Principal;
import java.util.Collection;
import java.util.ArrayList;
import java.security.cert.CertificateFactory;
import java.util.List;
import javax.xml.crypto.dsig.keyinfo.X509Data;

public final class DOMX509Data extends DOMStructure implements X509Data
{
    private final List<Object> content;
    private CertificateFactory cf;
    
    public DOMX509Data(final List<?> content) {
        if (content == null) {
            throw new NullPointerException("content cannot be null");
        }
        final List<Object> contentCopy = new ArrayList<Object>(content);
        if (contentCopy.isEmpty()) {
            throw new IllegalArgumentException("content cannot be empty");
        }
        for (int i = 0, size = contentCopy.size(); i < size; ++i) {
            final Object x509Type = contentCopy.get(i);
            if (x509Type instanceof String) {
                new X500Principal((String)x509Type);
            }
            else if (!(x509Type instanceof byte[]) && !(x509Type instanceof X509Certificate) && !(x509Type instanceof X509CRL) && !(x509Type instanceof XMLStructure)) {
                throw new ClassCastException("content[" + i + "] is not a valid X509Data type");
            }
        }
        this.content = Collections.unmodifiableList((List<?>)contentCopy);
    }
    
    public DOMX509Data(final Element xdElem) throws MarshalException {
        final List<Object> newContent = new ArrayList<Object>();
        for (Node firstChild = xdElem.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
            if (firstChild.getNodeType() == 1) {
                final Element childElem = (Element)firstChild;
                final String localName = childElem.getLocalName();
                final String namespace = childElem.getNamespaceURI();
                if ("X509Certificate".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(this.unmarshalX509Certificate(childElem));
                }
                else if ("X509IssuerSerial".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(new DOMX509IssuerSerial(childElem));
                }
                else if ("X509SubjectName".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(childElem.getFirstChild().getNodeValue());
                }
                else if ("X509SKI".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    final String content = XMLUtils.getFullTextChildrenFromNode(childElem);
                    newContent.add(XMLUtils.decode(content));
                }
                else if ("X509CRL".equals(localName) && "http://www.w3.org/2000/09/xmldsig#".equals(namespace)) {
                    newContent.add(this.unmarshalX509CRL(childElem));
                }
                else {
                    newContent.add(new javax.xml.crypto.dom.DOMStructure(childElem));
                }
            }
        }
        this.content = Collections.unmodifiableList((List<?>)newContent);
    }
    
    @Override
    public List<Object> getContent() {
        return this.content;
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element xdElem = DOMUtils.createElement(ownerDoc, "X509Data", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        for (int i = 0, size = this.content.size(); i < size; ++i) {
            final Object object = this.content.get(i);
            if (object instanceof X509Certificate) {
                this.marshalCert((X509Certificate)object, xdElem, ownerDoc, dsPrefix);
            }
            else if (object instanceof XMLStructure) {
                if (object instanceof X509IssuerSerial) {
                    ((DOMX509IssuerSerial)object).marshal(xdElem, dsPrefix, context);
                }
                else {
                    final javax.xml.crypto.dom.DOMStructure domContent = (javax.xml.crypto.dom.DOMStructure)object;
                    DOMUtils.appendChild(xdElem, domContent.getNode());
                }
            }
            else if (object instanceof byte[]) {
                this.marshalSKI((byte[])object, xdElem, ownerDoc, dsPrefix);
            }
            else if (object instanceof String) {
                this.marshalSubjectName((String)object, xdElem, ownerDoc, dsPrefix);
            }
            else if (object instanceof X509CRL) {
                this.marshalCRL((X509CRL)object, xdElem, ownerDoc, dsPrefix);
            }
        }
        parent.appendChild(xdElem);
    }
    
    private void marshalSKI(final byte[] skid, final Node parent, final Document doc, final String dsPrefix) {
        final Element skidElem = DOMUtils.createElement(doc, "X509SKI", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        skidElem.appendChild(doc.createTextNode(XMLUtils.encodeToString(skid)));
        parent.appendChild(skidElem);
    }
    
    private void marshalSubjectName(final String name, final Node parent, final Document doc, final String dsPrefix) {
        final Element snElem = DOMUtils.createElement(doc, "X509SubjectName", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        snElem.appendChild(doc.createTextNode(name));
        parent.appendChild(snElem);
    }
    
    private void marshalCert(final X509Certificate cert, final Node parent, final Document doc, final String dsPrefix) throws MarshalException {
        final Element certElem = DOMUtils.createElement(doc, "X509Certificate", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        try {
            certElem.appendChild(doc.createTextNode(XMLUtils.encodeToString(cert.getEncoded())));
        }
        catch (final CertificateEncodingException e) {
            throw new MarshalException("Error encoding X509Certificate", e);
        }
        parent.appendChild(certElem);
    }
    
    private void marshalCRL(final X509CRL crl, final Node parent, final Document doc, final String dsPrefix) throws MarshalException {
        final Element crlElem = DOMUtils.createElement(doc, "X509CRL", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        try {
            crlElem.appendChild(doc.createTextNode(XMLUtils.encodeToString(crl.getEncoded())));
        }
        catch (final CRLException e) {
            throw new MarshalException("Error encoding X509CRL", e);
        }
        parent.appendChild(crlElem);
    }
    
    private X509Certificate unmarshalX509Certificate(final Element elem) throws MarshalException {
        try {
            final ByteArrayInputStream bs = this.unmarshalBase64Binary(elem);
            Throwable x0 = null;
            try {
                return (X509Certificate)this.cf.generateCertificate(bs);
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                if (bs != null) {
                    $closeResource(x0, bs);
                }
            }
        }
        catch (final CertificateException e) {
            throw new MarshalException("Cannot create X509Certificate", e);
        }
        catch (final IOException e2) {
            throw new MarshalException("Error closing stream", e2);
        }
    }
    
    private X509CRL unmarshalX509CRL(final Element elem) throws MarshalException {
        try {
            final ByteArrayInputStream bs = this.unmarshalBase64Binary(elem);
            Throwable x0 = null;
            try {
                return (X509CRL)this.cf.generateCRL(bs);
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                if (bs != null) {
                    $closeResource(x0, bs);
                }
            }
        }
        catch (final CRLException e) {
            throw new MarshalException("Cannot create X509CRL", e);
        }
        catch (final IOException e2) {
            throw new MarshalException("Error closing stream", e2);
        }
    }
    
    private ByteArrayInputStream unmarshalBase64Binary(final Element elem) throws MarshalException {
        try {
            if (this.cf == null) {
                this.cf = CertificateFactory.getInstance("X.509");
            }
            final String content = XMLUtils.getFullTextChildrenFromNode(elem);
            return new ByteArrayInputStream(XMLUtils.decode(content));
        }
        catch (final CertificateException e) {
            throw new MarshalException("Cannot create CertificateFactory", e);
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof X509Data)) {
            return false;
        }
        final X509Data oxd = (X509Data)o;
        final List<?> ocontent = oxd.getContent();
        final int size = this.content.size();
        if (size != ocontent.size()) {
            return false;
        }
        for (int i = 0; i < size; ++i) {
            final Object x = this.content.get(i);
            final Object ox = ocontent.get(i);
            if (x instanceof byte[]) {
                if (!(ox instanceof byte[]) || !Arrays.equals((byte[])x, (byte[])ox)) {
                    return false;
                }
            }
            else if (!x.equals(ox)) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.content.hashCode();
        return result;
    }
    
    private static /* synthetic */ void $closeResource(final Throwable x0, final AutoCloseable x1) {
        if (x0 != null) {
            try {
                x1.close();
            }
            catch (final Throwable exception) {
                x0.addSuppressed(exception);
            }
        }
        else {
            x1.close();
        }
    }
}
