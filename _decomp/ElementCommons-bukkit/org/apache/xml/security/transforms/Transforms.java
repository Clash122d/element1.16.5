// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms;

import org.slf4j.LoggerFactory;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.apache.xml.security.signature.XMLSignatureException;
import org.w3c.dom.DOMException;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public class Transforms extends SignatureElementProxy
{
    public static final String TRANSFORM_C14N_OMIT_COMMENTS = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315";
    public static final String TRANSFORM_C14N_WITH_COMMENTS = "http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments";
    public static final String TRANSFORM_C14N11_OMIT_COMMENTS = "http://www.w3.org/2006/12/xml-c14n11";
    public static final String TRANSFORM_C14N11_WITH_COMMENTS = "http://www.w3.org/2006/12/xml-c14n11#WithComments";
    public static final String TRANSFORM_C14N_EXCL_OMIT_COMMENTS = "http://www.w3.org/2001/10/xml-exc-c14n#";
    public static final String TRANSFORM_C14N_EXCL_WITH_COMMENTS = "http://www.w3.org/2001/10/xml-exc-c14n#WithComments";
    public static final String TRANSFORM_XSLT = "http://www.w3.org/TR/1999/REC-xslt-19991116";
    public static final String TRANSFORM_BASE64_DECODE = "http://www.w3.org/2000/09/xmldsig#base64";
    public static final String TRANSFORM_XPATH = "http://www.w3.org/TR/1999/REC-xpath-19991116";
    public static final String TRANSFORM_ENVELOPED_SIGNATURE = "http://www.w3.org/2000/09/xmldsig#enveloped-signature";
    public static final String TRANSFORM_XPOINTER = "http://www.w3.org/TR/2001/WD-xptr-20010108";
    public static final String TRANSFORM_XPATH2FILTER = "http://www.w3.org/2002/06/xmldsig-filter2";
    private static final Logger LOG;
    private Element[] transformsElement;
    private boolean secureValidation;
    
    protected Transforms() {
    }
    
    public Transforms(final Document doc) {
        super(doc);
        this.addReturnToSelf();
    }
    
    public Transforms(final Element element, final String baseURI) throws DOMException, XMLSignatureException, InvalidTransformException, TransformationException, XMLSecurityException {
        super(element, baseURI);
        final int numberOfTransformElems = this.getLength();
        if (numberOfTransformElems == 0) {
            final Object[] exArgs = { "Transform", "Transforms" };
            throw new TransformationException("xml.WrongContent", exArgs);
        }
    }
    
    public void setSecureValidation(final boolean secureValidation) {
        this.secureValidation = secureValidation;
    }
    
    public void addTransform(final String transformURI) throws TransformationException {
        try {
            Transforms.LOG.debug("Transforms.addTransform({})", (Object)transformURI);
            final Transform transform = new Transform(this.getDocument(), transformURI);
            this.addTransform(transform);
        }
        catch (final InvalidTransformException ex) {
            throw new TransformationException(ex);
        }
    }
    
    public void addTransform(final String transformURI, final Element contextElement) throws TransformationException {
        try {
            Transforms.LOG.debug("Transforms.addTransform({})", (Object)transformURI);
            final Transform transform = new Transform(this.getDocument(), transformURI, contextElement);
            this.addTransform(transform);
        }
        catch (final InvalidTransformException ex) {
            throw new TransformationException(ex);
        }
    }
    
    public void addTransform(final String transformURI, final NodeList contextNodes) throws TransformationException {
        try {
            final Transform transform = new Transform(this.getDocument(), transformURI, contextNodes);
            this.addTransform(transform);
        }
        catch (final InvalidTransformException ex) {
            throw new TransformationException(ex);
        }
    }
    
    private void addTransform(final Transform transform) {
        Transforms.LOG.debug("Transforms.addTransform({})", (Object)transform.getURI());
        final Element transformElement = transform.getElement();
        this.appendSelf(transformElement);
        this.addReturnToSelf();
    }
    
    public XMLSignatureInput performTransforms(final XMLSignatureInput xmlSignatureInput) throws TransformationException {
        return this.performTransforms(xmlSignatureInput, null);
    }
    
    public XMLSignatureInput performTransforms(XMLSignatureInput xmlSignatureInput, final OutputStream os) throws TransformationException {
        try {
            final int last = this.getLength() - 1;
            for (int i = 0; i < last; ++i) {
                final Transform t = this.item(i);
                Transforms.LOG.debug("Perform the ({})th {} transform", (Object)i, (Object)t.getURI());
                this.checkSecureValidation(t);
                xmlSignatureInput = t.performTransform(xmlSignatureInput, this.secureValidation);
            }
            if (last >= 0) {
                final Transform t2 = this.item(last);
                Transforms.LOG.debug("Perform the ({})th {} transform", (Object)last, (Object)t2.getURI());
                this.checkSecureValidation(t2);
                xmlSignatureInput = t2.performTransform(xmlSignatureInput, os, this.secureValidation);
            }
            return xmlSignatureInput;
        }
        catch (final IOException | CanonicalizationException | InvalidCanonicalizerException ex) {
            throw new TransformationException(ex);
        }
    }
    
    private void checkSecureValidation(final Transform transform) throws TransformationException {
        final String uri = transform.getURI();
        if (this.secureValidation && "http://www.w3.org/TR/1999/REC-xslt-19991116".equals(uri)) {
            final Object[] exArgs = { uri };
            throw new TransformationException("signature.Transform.ForbiddenTransform", exArgs);
        }
    }
    
    public int getLength() {
        this.initTransforms();
        return this.transformsElement.length;
    }
    
    public Transform item(final int i) throws TransformationException {
        try {
            this.initTransforms();
            return new Transform(this.transformsElement[i], this.baseURI);
        }
        catch (final XMLSecurityException ex) {
            throw new TransformationException(ex);
        }
    }
    
    private void initTransforms() {
        if (this.transformsElement == null) {
            this.transformsElement = XMLUtils.selectDsNodes(this.getFirstChild(), "Transform");
        }
    }
    
    @Override
    public String getBaseLocalName() {
        return "Transforms";
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)Transforms.class);
    }
}
