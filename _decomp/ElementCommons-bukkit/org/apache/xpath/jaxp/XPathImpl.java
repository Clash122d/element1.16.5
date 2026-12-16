// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.jaxp;

import java.io.IOException;
import org.xml.sax.SAXException;
import org.xml.sax.InputSource;
import javax.xml.xpath.XPathExpression;
import org.w3c.dom.traversal.NodeIterator;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFunctionException;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.namespace.QName;
import javax.xml.transform.TransformerException;
import org.w3c.dom.Node;
import org.apache.xpath.VariableStack;
import org.apache.xpath.XPathContext;
import org.apache.xml.utils.PrefixResolver;
import javax.xml.transform.SourceLocator;
import org.apache.xpath.objects.XObject;
import org.w3c.dom.DOMImplementation;
import org.w3c.dom.DocumentType;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.DocumentBuilder;
import org.apache.xpath.res.XPATHMessages;
import org.w3c.dom.Document;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPathFunctionResolver;
import javax.xml.xpath.XPathVariableResolver;
import javax.xml.xpath.XPath;

public class XPathImpl implements XPath
{
    private XPathVariableResolver variableResolver;
    private XPathFunctionResolver functionResolver;
    private XPathVariableResolver origVariableResolver;
    private XPathFunctionResolver origFunctionResolver;
    private NamespaceContext namespaceContext;
    private JAXPPrefixResolver prefixResolver;
    private boolean featureSecureProcessing;
    private static Document d;
    
    XPathImpl(final XPathVariableResolver vr, final XPathFunctionResolver fr) {
        this.namespaceContext = null;
        this.featureSecureProcessing = false;
        this.variableResolver = vr;
        this.origVariableResolver = vr;
        this.functionResolver = fr;
        this.origFunctionResolver = fr;
    }
    
    XPathImpl(final XPathVariableResolver vr, final XPathFunctionResolver fr, final boolean featureSecureProcessing) {
        this.namespaceContext = null;
        this.featureSecureProcessing = false;
        this.variableResolver = vr;
        this.origVariableResolver = vr;
        this.functionResolver = fr;
        this.origFunctionResolver = fr;
        this.featureSecureProcessing = featureSecureProcessing;
    }
    
    public void setXPathVariableResolver(final XPathVariableResolver resolver) {
        if (resolver == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "XPathVariableResolver" });
            throw new NullPointerException(fmsg);
        }
        this.variableResolver = resolver;
    }
    
    public XPathVariableResolver getXPathVariableResolver() {
        return this.variableResolver;
    }
    
    public void setXPathFunctionResolver(final XPathFunctionResolver resolver) {
        if (resolver == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "XPathFunctionResolver" });
            throw new NullPointerException(fmsg);
        }
        this.functionResolver = resolver;
    }
    
    public XPathFunctionResolver getXPathFunctionResolver() {
        return this.functionResolver;
    }
    
    public void setNamespaceContext(final NamespaceContext nsContext) {
        if (nsContext == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "NamespaceContext" });
            throw new NullPointerException(fmsg);
        }
        this.namespaceContext = nsContext;
        this.prefixResolver = new JAXPPrefixResolver(nsContext);
    }
    
    public NamespaceContext getNamespaceContext() {
        return this.namespaceContext;
    }
    
    private static DocumentBuilder getParser() {
        try {
            final DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            dbf.setNamespaceAware(true);
            dbf.setValidating(false);
            return dbf.newDocumentBuilder();
        }
        catch (final ParserConfigurationException e) {
            throw new Error(e.toString());
        }
    }
    
    private static Document getDummyDocument() {
        if (XPathImpl.d == null) {
            final DOMImplementation dim = getParser().getDOMImplementation();
            XPathImpl.d = dim.createDocument("http://java.sun.com/jaxp/xpath", "dummyroot", null);
        }
        return XPathImpl.d;
    }
    
    private XObject eval(final String expression, final Object contextItem) throws TransformerException {
        final org.apache.xpath.XPath xpath = new org.apache.xpath.XPath(expression, null, this.prefixResolver, 0);
        XPathContext xpathSupport = null;
        if (this.functionResolver != null) {
            final JAXPExtensionsProvider jep = new JAXPExtensionsProvider(this.functionResolver, this.featureSecureProcessing);
            xpathSupport = new XPathContext(jep, false);
        }
        else {
            xpathSupport = new XPathContext(false);
        }
        XObject xobj = null;
        xpathSupport.setVarStack(new JAXPVariableStack(this.variableResolver));
        if (contextItem instanceof Node) {
            xobj = xpath.execute(xpathSupport, (Node)contextItem, this.prefixResolver);
        }
        else {
            xobj = xpath.execute(xpathSupport, -1, this.prefixResolver);
        }
        return xobj;
    }
    
    public Object evaluate(final String expression, final Object item, final QName returnType) throws XPathExpressionException {
        if (expression == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "XPath expression" });
            throw new NullPointerException(fmsg);
        }
        if (returnType == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "returnType" });
            throw new NullPointerException(fmsg);
        }
        if (!this.isSupported(returnType)) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_UNSUPPORTED_RETURN_TYPE", new Object[] { returnType.toString() });
            throw new IllegalArgumentException(fmsg);
        }
        try {
            final XObject resultObject = this.eval(expression, item);
            return this.getResultAsType(resultObject, returnType);
        }
        catch (final NullPointerException npe) {
            throw new XPathExpressionException(npe);
        }
        catch (final TransformerException te) {
            final Throwable nestedException = te.getException();
            if (nestedException instanceof XPathFunctionException) {
                throw (XPathFunctionException)nestedException;
            }
            throw new XPathExpressionException(te);
        }
    }
    
    private boolean isSupported(final QName returnType) {
        return returnType.equals(XPathConstants.STRING) || returnType.equals(XPathConstants.NUMBER) || returnType.equals(XPathConstants.BOOLEAN) || returnType.equals(XPathConstants.NODE) || returnType.equals(XPathConstants.NODESET);
    }
    
    private Object getResultAsType(final XObject resultObject, final QName returnType) throws TransformerException {
        if (returnType.equals(XPathConstants.STRING)) {
            return resultObject.str();
        }
        if (returnType.equals(XPathConstants.NUMBER)) {
            return new Double(resultObject.num());
        }
        if (returnType.equals(XPathConstants.BOOLEAN)) {
            return resultObject.bool() ? Boolean.TRUE : Boolean.FALSE;
        }
        if (returnType.equals(XPathConstants.NODESET)) {
            return resultObject.nodelist();
        }
        if (returnType.equals(XPathConstants.NODE)) {
            final NodeIterator ni = resultObject.nodeset();
            return ni.nextNode();
        }
        final String fmsg = XPATHMessages.createXPATHMessage("ER_UNSUPPORTED_RETURN_TYPE", new Object[] { returnType.toString() });
        throw new IllegalArgumentException(fmsg);
    }
    
    public String evaluate(final String expression, final Object item) throws XPathExpressionException {
        return (String)this.evaluate(expression, item, XPathConstants.STRING);
    }
    
    public XPathExpression compile(final String expression) throws XPathExpressionException {
        if (expression == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "XPath expression" });
            throw new NullPointerException(fmsg);
        }
        try {
            final org.apache.xpath.XPath xpath = new org.apache.xpath.XPath(expression, null, this.prefixResolver, 0);
            final XPathExpressionImpl ximpl = new XPathExpressionImpl(xpath, this.prefixResolver, this.functionResolver, this.variableResolver, this.featureSecureProcessing);
            return ximpl;
        }
        catch (final TransformerException te) {
            throw new XPathExpressionException(te);
        }
    }
    
    public Object evaluate(final String expression, final InputSource source, final QName returnType) throws XPathExpressionException {
        if (source == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "source" });
            throw new NullPointerException(fmsg);
        }
        if (expression == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "XPath expression" });
            throw new NullPointerException(fmsg);
        }
        if (returnType == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "returnType" });
            throw new NullPointerException(fmsg);
        }
        if (!this.isSupported(returnType)) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_UNSUPPORTED_RETURN_TYPE", new Object[] { returnType.toString() });
            throw new IllegalArgumentException(fmsg);
        }
        try {
            final Document document = getParser().parse(source);
            final XObject resultObject = this.eval(expression, document);
            return this.getResultAsType(resultObject, returnType);
        }
        catch (final SAXException e) {
            throw new XPathExpressionException(e);
        }
        catch (final IOException e2) {
            throw new XPathExpressionException(e2);
        }
        catch (final TransformerException te) {
            final Throwable nestedException = te.getException();
            if (nestedException instanceof XPathFunctionException) {
                throw (XPathFunctionException)nestedException;
            }
            throw new XPathExpressionException(te);
        }
    }
    
    public String evaluate(final String expression, final InputSource source) throws XPathExpressionException {
        return (String)this.evaluate(expression, source, XPathConstants.STRING);
    }
    
    public void reset() {
        this.variableResolver = this.origVariableResolver;
        this.functionResolver = this.origFunctionResolver;
        this.namespaceContext = null;
    }
    
    static {
        XPathImpl.d = null;
    }
}
