// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.jcp.xml.dsig.internal.dom;

import javax.xml.crypto.dsig.dom.DOMSignContext;
import java.io.OutputStream;
import javax.xml.crypto.dsig.TransformException;
import javax.xml.crypto.Data;
import org.w3c.dom.Document;
import javax.xml.crypto.dom.DOMCryptoContext;
import java.security.spec.AlgorithmParameterSpec;
import java.security.InvalidAlgorithmParameterException;
import javax.xml.crypto.XMLStructure;
import org.w3c.dom.Node;
import java.security.NoSuchAlgorithmException;
import javax.xml.crypto.MarshalException;
import java.security.Provider;
import javax.xml.crypto.XMLCryptoContext;
import org.w3c.dom.Element;
import javax.xml.crypto.dsig.TransformService;
import javax.xml.crypto.dsig.Transform;

public class DOMTransform extends DOMStructure implements Transform
{
    protected TransformService spi;
    
    public DOMTransform(final TransformService spi) {
        this.spi = spi;
    }
    
    public DOMTransform(final Element transElem, final XMLCryptoContext context, final Provider provider) throws MarshalException {
        final String algorithm = DOMUtils.getAttributeValue(transElem, "Algorithm");
        Label_0085: {
            if (provider == null) {
                try {
                    this.spi = TransformService.getInstance(algorithm, "DOM");
                    break Label_0085;
                }
                catch (final NoSuchAlgorithmException e1) {
                    throw new MarshalException(e1);
                }
            }
            try {
                this.spi = TransformService.getInstance(algorithm, "DOM", provider);
            }
            catch (final NoSuchAlgorithmException nsae) {
                try {
                    this.spi = TransformService.getInstance(algorithm, "DOM");
                }
                catch (final NoSuchAlgorithmException e2) {
                    throw new MarshalException(e2);
                }
            }
            try {
                this.spi.init(new javax.xml.crypto.dom.DOMStructure(transElem), context);
            }
            catch (final InvalidAlgorithmParameterException iape) {
                throw new MarshalException(iape);
            }
        }
    }
    
    @Override
    public final AlgorithmParameterSpec getParameterSpec() {
        return this.spi.getParameterSpec();
    }
    
    @Override
    public final String getAlgorithm() {
        return this.spi.getAlgorithm();
    }
    
    @Override
    public void marshal(final Node parent, final String dsPrefix, final DOMCryptoContext context) throws MarshalException {
        final Document ownerDoc = DOMUtils.getOwnerDocument(parent);
        Element transformElem = null;
        if (parent.getLocalName().equals("Transforms")) {
            transformElem = DOMUtils.createElement(ownerDoc, "Transform", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        }
        else {
            transformElem = DOMUtils.createElement(ownerDoc, "CanonicalizationMethod", "http://www.w3.org/2000/09/xmldsig#", dsPrefix);
        }
        DOMUtils.setAttribute(transformElem, "Algorithm", this.getAlgorithm());
        this.spi.marshalParams(new javax.xml.crypto.dom.DOMStructure(transformElem), context);
        parent.appendChild(transformElem);
    }
    
    @Override
    public Data transform(final Data data, final XMLCryptoContext xc) throws TransformException {
        return this.spi.transform(data, xc);
    }
    
    @Override
    public Data transform(final Data data, final XMLCryptoContext xc, final OutputStream os) throws TransformException {
        return this.spi.transform(data, xc, os);
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Transform)) {
            return false;
        }
        final Transform otransform = (Transform)o;
        return this.getAlgorithm().equals(otransform.getAlgorithm()) && DOMUtils.paramsEqual(this.getParameterSpec(), otransform.getParameterSpec());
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
    
    Data transform(final Data data, final XMLCryptoContext xc, final DOMSignContext context) throws MarshalException, TransformException {
        this.marshal(context.getParent(), DOMUtils.getSignaturePrefix(context), context);
        return this.transform(data, xc);
    }
}
