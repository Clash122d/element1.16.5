// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.transforms.implementations;

import org.slf4j.LoggerFactory;
import java.io.IOException;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import org.apache.xml.security.exceptions.XMLSecurityException;
import java.io.InputStream;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import javax.xml.transform.Result;
import javax.xml.transform.Source;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Node;
import javax.xml.transform.dom.DOMSource;
import java.io.ByteArrayOutputStream;
import javax.xml.transform.TransformerFactory;
import org.apache.xml.security.transforms.TransformationException;
import org.apache.xml.security.utils.XMLUtils;
import org.w3c.dom.Element;
import java.io.OutputStream;
import org.apache.xml.security.signature.XMLSignatureInput;
import org.slf4j.Logger;
import org.apache.xml.security.transforms.TransformSpi;

public class TransformXSLT extends TransformSpi
{
    static final String XSLTSpecNS = "http://www.w3.org/1999/XSL/Transform";
    static final String defaultXSLTSpecNSprefix = "xslt";
    static final String XSLTSTYLESHEET = "stylesheet";
    private static final Logger LOG;
    
    @Override
    protected String engineGetURI() {
        return "http://www.w3.org/TR/1999/REC-xslt-19991116";
    }
    
    @Override
    protected XMLSignatureInput enginePerformTransform(final XMLSignatureInput input, final OutputStream baos, final Element transformElement, final String baseURI, final boolean secureValidation) throws IOException, TransformationException {
        try {
            Element xsltElement = XMLUtils.selectNode(transformElement.getFirstChild(), "http://www.w3.org/1999/XSL/Transform", "stylesheet", 0);
            if (xsltElement == null) {
                xsltElement = XMLUtils.selectNode(transformElement.getFirstChild(), "http://www.w3.org/1999/XSL/Transform", "transform", 0);
            }
            if (xsltElement == null) {
                final Object[] exArgs = { "xslt:stylesheet", "Transform" };
                throw new TransformationException("xml.WrongContent", exArgs);
            }
            final TransformerFactory tFactory = TransformerFactory.newInstance();
            tFactory.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
            if (secureValidation) {
                try {
                    tFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalDTD", "");
                    tFactory.setAttribute("http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
                }
                catch (final IllegalArgumentException ex2) {}
            }
            final ByteArrayOutputStream os = new ByteArrayOutputStream();
            Throwable x0 = null;
            Source stylesheet;
            try {
                final Transformer transformer = tFactory.newTransformer();
                final DOMSource source = new DOMSource(xsltElement);
                final StreamResult result = new StreamResult(os);
                transformer.transform(source, result);
                stylesheet = new StreamSource(new ByteArrayInputStream(os.toByteArray()));
            }
            catch (final Throwable t) {
                x0 = t;
                throw t;
            }
            finally {
                $closeResource(x0, os);
            }
            final Transformer transformer2 = tFactory.newTransformer(stylesheet);
            try {
                transformer2.setOutputProperty("{http://xml.apache.org/xalan}line-separator", "\n");
            }
            catch (final Exception e) {
                TransformXSLT.LOG.warn("Unable to set Xalan line-separator property: " + e.getMessage());
            }
            final InputStream is = new ByteArrayInputStream(input.getBytes());
            Throwable x2 = null;
            try {
                final Source xmlSource = new StreamSource(is);
                if (baos == null) {
                    final ByteArrayOutputStream baos2 = new ByteArrayOutputStream();
                    Throwable x3 = null;
                    try {
                        final StreamResult outputTarget = new StreamResult(baos2);
                        transformer2.transform(xmlSource, outputTarget);
                        final XMLSignatureInput output = new XMLSignatureInput(baos2.toByteArray());
                        output.setSecureValidation(secureValidation);
                        return output;
                    }
                    catch (final Throwable t2) {
                        x3 = t2;
                        throw t2;
                    }
                    finally {
                        $closeResource(x3, baos2);
                    }
                }
                final StreamResult outputTarget2 = new StreamResult(baos);
                transformer2.transform(xmlSource, outputTarget2);
            }
            catch (final Throwable t3) {
                x2 = t3;
                throw t3;
            }
            finally {
                $closeResource(x2, is);
            }
            final XMLSignatureInput output2 = new XMLSignatureInput((byte[])null);
            output2.setSecureValidation(secureValidation);
            output2.setOutputStream(baos);
            return output2;
        }
        catch (final XMLSecurityException | TransformerException ex) {
            throw new TransformationException(ex);
        }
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
    
    static {
        LOG = LoggerFactory.getLogger((Class)TransformXSLT.class);
    }
}
