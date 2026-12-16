// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms;

import java.util.concurrent.ConcurrentHashMap;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;
import javax.xml.parsers.ParserConfigurationException;
import org.apache.xml.security.c14n.InvalidCanonicalizerException;
import org.apache.xml.security.c14n.CanonicalizationException;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.apache.xml.security.transforms.implementations.TransformXPath2Filter;
import org.apache.xml.security.transforms.implementations.TransformXSLT;
import org.apache.xml.security.transforms.implementations.TransformEnvelopedSignature;
import org.apache.xml.security.transforms.implementations.TransformXPath;
import org.apache.xml.security.transforms.implementations.TransformC14NExclusiveWithComments;
import org.apache.xml.security.transforms.implementations.TransformC14NExclusive;
import org.apache.xml.security.transforms.implementations.TransformC14N11_WithComments;
import org.apache.xml.security.transforms.implementations.TransformC14N11;
import org.apache.xml.security.transforms.implementations.TransformC14NWithComments;
import org.apache.xml.security.transforms.implementations.TransformC14N;
import org.apache.xml.security.transforms.implementations.TransformBase64Decode;
import org.apache.xml.security.utils.ClassLoaderUtils;
import org.apache.xml.security.exceptions.AlgorithmAlreadyRegisteredException;
import org.apache.xml.security.utils.JavaUtils;
import org.apache.xml.security.exceptions.XMLSecurityException;
import org.w3c.dom.Node;
import org.apache.xml.security.utils.XMLUtils;
import org.apache.xml.security.utils.HelperNodeList;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.Document;
import java.util.Map;
import org.slf4j.Logger;
import org.apache.xml.security.utils.SignatureElementProxy;

public final class Transform extends SignatureElementProxy
{
    private static final Logger LOG;
    private static Map<String, TransformSpi> transformSpiHash;
    private final TransformSpi transformSpi;
    
    public Transform(final Document doc, final String algorithmURI) throws InvalidTransformException {
        this(doc, algorithmURI, (NodeList)null);
    }
    
    public Transform(final Document doc, final String algorithmURI, final Element contextChild) throws InvalidTransformException {
        super(doc);
        this.setLocalAttribute("Algorithm", algorithmURI);
        this.transformSpi = this.initializeTransform(algorithmURI);
        if (contextChild != null) {
            final HelperNodeList contextNodes = new HelperNodeList();
            XMLUtils.addReturnToElement(doc, contextNodes);
            contextNodes.appendChild(contextChild);
            XMLUtils.addReturnToElement(doc, contextNodes);
            for (int length = contextNodes.getLength(), i = 0; i < length; ++i) {
                this.appendSelf(contextNodes.item(i).cloneNode(true));
            }
            Transform.LOG.debug("The NodeList is {}", (Object)contextNodes);
        }
    }
    
    public Transform(final Document doc, final String algorithmURI, final NodeList contextNodes) throws InvalidTransformException {
        super(doc);
        this.setLocalAttribute("Algorithm", algorithmURI);
        this.transformSpi = this.initializeTransform(algorithmURI);
        if (contextNodes != null) {
            for (int length = contextNodes.getLength(), i = 0; i < length; ++i) {
                this.appendSelf(contextNodes.item(i).cloneNode(true));
            }
            Transform.LOG.debug("The NodeList is {}", (Object)contextNodes);
        }
    }
    
    public Transform(final Element element, final String baseURI) throws InvalidTransformException, TransformationException, XMLSecurityException {
        super(element, baseURI);
        final String algorithmURI = element.getAttributeNS(null, "Algorithm");
        if (algorithmURI == null || algorithmURI.length() == 0) {
            final Object[] exArgs = { "Algorithm", "Transform" };
            throw new TransformationException("xml.WrongContent", exArgs);
        }
        this.transformSpi = this.initializeTransform(algorithmURI);
    }
    
    public static void register(final String algorithmURI, final String implementingClass) throws AlgorithmAlreadyRegisteredException, ClassNotFoundException, InvalidTransformException {
        JavaUtils.checkRegisterPermission();
        final TransformSpi transformSpi = Transform.transformSpiHash.get(algorithmURI);
        if (transformSpi != null) {
            final Object[] exArgs = { algorithmURI, transformSpi };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        final Class<? extends TransformSpi> transformSpiClass = (Class<? extends TransformSpi>)ClassLoaderUtils.loadClass(implementingClass, Transform.class);
        try {
            Transform.transformSpiHash.put(algorithmURI, (TransformSpi)transformSpiClass.newInstance());
        }
        catch (final InstantiationException | IllegalAccessException ex) {
            final Object[] exArgs2 = { algorithmURI };
            throw new InvalidTransformException(ex, "signature.Transform.UnknownTransform", exArgs2);
        }
    }
    
    public static void register(final String algorithmURI, final Class<? extends TransformSpi> implementingClass) throws AlgorithmAlreadyRegisteredException, InvalidTransformException {
        JavaUtils.checkRegisterPermission();
        final TransformSpi transformSpi = Transform.transformSpiHash.get(algorithmURI);
        if (transformSpi != null) {
            final Object[] exArgs = { algorithmURI, transformSpi };
            throw new AlgorithmAlreadyRegisteredException("algorithm.alreadyRegistered", exArgs);
        }
        try {
            Transform.transformSpiHash.put(algorithmURI, (TransformSpi)implementingClass.newInstance());
        }
        catch (final InstantiationException | IllegalAccessException ex) {
            final Object[] exArgs2 = { algorithmURI };
            throw new InvalidTransformException(ex, "signature.Transform.UnknownTransform", exArgs2);
        }
    }
    
    public static void registerDefaultAlgorithms() {
        Transform.transformSpiHash.put("http://www.w3.org/2000/09/xmldsig#base64", new TransformBase64Decode());
        Transform.transformSpiHash.put("http://www.w3.org/TR/2001/REC-xml-c14n-20010315", new TransformC14N());
        Transform.transformSpiHash.put("http://www.w3.org/TR/2001/REC-xml-c14n-20010315#WithComments", new TransformC14NWithComments());
        Transform.transformSpiHash.put("http://www.w3.org/2006/12/xml-c14n11", new TransformC14N11());
        Transform.transformSpiHash.put("http://www.w3.org/2006/12/xml-c14n11#WithComments", new TransformC14N11_WithComments());
        Transform.transformSpiHash.put("http://www.w3.org/2001/10/xml-exc-c14n#", new TransformC14NExclusive());
        Transform.transformSpiHash.put("http://www.w3.org/2001/10/xml-exc-c14n#WithComments", new TransformC14NExclusiveWithComments());
        Transform.transformSpiHash.put("http://www.w3.org/TR/1999/REC-xpath-19991116", new TransformXPath());
        Transform.transformSpiHash.put("http://www.w3.org/2000/09/xmldsig#enveloped-signature", new TransformEnvelopedSignature());
        Transform.transformSpiHash.put("http://www.w3.org/TR/1999/REC-xslt-19991116", new TransformXSLT());
        Transform.transformSpiHash.put("http://www.w3.org/2002/06/xmldsig-filter2", new TransformXPath2Filter());
    }
    
    public String getURI() {
        return this.getLocalAttribute("Algorithm");
    }
    
    public XMLSignatureInput performTransform(final XMLSignatureInput input, final boolean secureValidation) throws IOException, CanonicalizationException, InvalidCanonicalizerException, TransformationException {
        return this.performTransform(input, null, secureValidation);
    }
    
    public XMLSignatureInput performTransform(final XMLSignatureInput input, final OutputStream os, final boolean secureValidation) throws IOException, CanonicalizationException, InvalidCanonicalizerException, TransformationException {
        XMLSignatureInput result = null;
        try {
            result = this.transformSpi.enginePerformTransform(input, os, this.getElement(), this.baseURI, secureValidation);
        }
        catch (final ParserConfigurationException ex) {
            final Object[] exArgs = { this.getURI(), "ParserConfigurationException" };
            throw new CanonicalizationException(ex, "signature.Transform.ErrorDuringTransform", exArgs);
        }
        catch (final SAXException ex2) {
            final Object[] exArgs = { this.getURI(), "SAXException" };
            throw new CanonicalizationException(ex2, "signature.Transform.ErrorDuringTransform", exArgs);
        }
        return result;
    }
    
    @Override
    public String getBaseLocalName() {
        return "Transform";
    }
    
    private TransformSpi initializeTransform(final String algorithmURI) throws InvalidTransformException {
        final TransformSpi newTransformSpi = Transform.transformSpiHash.get(algorithmURI);
        if (newTransformSpi == null) {
            final Object[] exArgs = { algorithmURI };
            throw new InvalidTransformException("signature.Transform.UnknownTransform", exArgs);
        }
        Transform.LOG.debug("Create URI \"{}\" class \"{}\"", (Object)algorithmURI, (Object)newTransformSpi.getClass());
        return newTransformSpi;
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)Transform.class);
        Transform.transformSpiHash = new ConcurrentHashMap<String, TransformSpi>();
    }
}
