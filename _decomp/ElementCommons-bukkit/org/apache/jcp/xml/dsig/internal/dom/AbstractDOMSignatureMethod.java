// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import javax.xml.crypto.dsig.spec.SignatureMethodParameterSpec;
import javax.xml.crypto.MarshalException;
import org.w3c.dom.Element;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import org.w3c.dom.Node;
import javax.xml.crypto.dsig.XMLSignContext;
import javax.xml.crypto.dsig.XMLSignatureException;
import java.security.SignatureException;
import java.security.InvalidKeyException;
import javax.xml.crypto.dsig.XMLValidateContext;
import javax.xml.crypto.dsig.SignedInfo;
import java.security.Key;
import javax.xml.crypto.dsig.SignatureMethod;

abstract class AbstractDOMSignatureMethod extends DOMStructure implements SignatureMethod
{
    abstract boolean verify(final Key p0, final SignedInfo p1, final byte[] p2, final XMLValidateContext p3) throws InvalidKeyException, SignatureException, XMLSignatureException;
    
    abstract byte[] sign(final Key p0, final SignedInfo p1, final XMLSignContext p2) throws InvalidKeyException, XMLSignatureException;
    
    abstract String getJCAAlgorithm();
    
    abstract Type getAlgorithmType();
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        final Element smElem = DOMUtils.createElement(ownerDoc, "SignatureMethod", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        DOMUtils.setAttribute(smElem, "Algorithm", this.getAlgorithm());
        if (this.getParameterSpec() != null) {
            this.marshalParams(smElem, dsPrefix);
        }
        parent.appendChild(smElem);
    }
    
    void marshalParams(final Element parent, final String paramsPrefix) throws MarshalException {
        throw new MarshalException("no parameters should be specified for the " + this.getAlgorithm() + " SignatureMethod algorithm");
    }
    
    SignatureMethodParameterSpec unmarshalParams(final Element paramsElem) throws MarshalException {
        throw new MarshalException("no parameters should be specified for the " + this.getAlgorithm() + " SignatureMethod algorithm");
    }
    
    void checkParams(final SignatureMethodParameterSpec params) throws InvalidAlgorithmParameterException {
        if (params != null) {
            throw new InvalidAlgorithmParameterException("no parameters should be specified for the " + this.getAlgorithm() + " SignatureMethod algorithm");
        }
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof SignatureMethod)) {
            return false;
        }
        final SignatureMethod osm = (SignatureMethod)o;
        return this.getAlgorithm().equals(osm.getAlgorithm()) && this.paramsEqual(osm.getParameterSpec());
    }
    
    @Override
    public int hashCode() {
        int result = 17;
        result = 31 * result + this.getAlgorithm().hashCode();
        final AlgorithmParameterSpec spec = this.getParameterSpec();
        if (spec != null) {
            result = 31 * result + spec.hashCode();
        }
        return result;
    }
    
    boolean paramsEqual(final AlgorithmParameterSpec spec) {
        return this.getParameterSpec() == spec;
    }
    
    enum Type
    {
        DSA, 
        RSA, 
        ECDSA, 
        HMAC;
    }
}
