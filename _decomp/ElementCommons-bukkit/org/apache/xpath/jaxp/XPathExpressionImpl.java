// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.jaxp;

import org.w3c.dom.DOMImplementation;
import org.w3c.dom.DocumentType;
import org.w3c.dom.traversal.NodeIterator;
import org.xml.sax.InputSource;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFunctionException;
import javax.xml.xpath.XPathExpressionException;
import org.apache.xpath.res.XPATHMessages;
import org.apache.xml.utils.PrefixResolver;
import org.w3c.dom.Node;
import org.apache.xpath.VariableStack;
import org.apache.xpath.XPathContext;
import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XObject;
import javax.xml.namespace.QName;
import org.w3c.dom.Document;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import org.apache.xpath.XPath;
import javax.xml.xpath.XPathVariableResolver;
import javax.xml.xpath.XPathFunctionResolver;
import javax.xml.xpath.XPathExpression;

public class XPathExpressionImpl implements XPathExpression
{
    private XPathFunctionResolver functionResolver;
    private XPathVariableResolver variableResolver;
    private JAXPPrefixResolver prefixResolver;
    private XPath xpath;
    private boolean featureSecureProcessing;
    static DocumentBuilderFactory dbf;
    static DocumentBuilder db;
    static Document d;
    
    protected XPathExpressionImpl() {
        this.featureSecureProcessing = false;
    }
    
    protected XPathExpressionImpl(final XPath xpath, final JAXPPrefixResolver prefixResolver, final XPathFunctionResolver functionResolver, final XPathVariableResolver variableResolver) {
        this.featureSecureProcessing = false;
        this.xpath = xpath;
        this.prefixResolver = prefixResolver;
        this.functionResolver = functionResolver;
        this.variableResolver = variableResolver;
        this.featureSecureProcessing = false;
    }
    
    protected XPathExpressionImpl(final XPath xpath, final JAXPPrefixResolver prefixResolver, final XPathFunctionResolver functionResolver, final XPathVariableResolver variableResolver, final boolean featureSecureProcessing) {
        this.featureSecureProcessing = false;
        this.xpath = xpath;
        this.prefixResolver = prefixResolver;
        this.functionResolver = functionResolver;
        this.variableResolver = variableResolver;
        this.featureSecureProcessing = featureSecureProcessing;
    }
    
    public void setXPath(final XPath xpath) {
        this.xpath = xpath;
    }
    
    public Object eval(final Object item, final QName returnType) throws TransformerException {
        final XObject resultObject = this.eval(item);
        return this.getResultAsType(resultObject, returnType);
    }
    
    private XObject eval(final Object contextItem) throws TransformerException {
        XPathContext xpathSupport = null;
        if (this.functionResolver != null) {
            final JAXPExtensionsProvider jep = new JAXPExtensionsProvider(this.functionResolver, this.featureSecureProcessing);
            xpathSupport = new XPathContext(jep, false);
        }
        else {
            xpathSupport = new XPathContext(false);
        }
        xpathSupport.setVarStack(new JAXPVariableStack(this.variableResolver));
        XObject xobj = null;
        Node contextNode = (Node)contextItem;
        if (contextNode == null) {
            contextNode = getDummyDocument();
        }
        xobj = this.xpath.execute(xpathSupport, contextNode, this.prefixResolver);
        return xobj;
    }
    
    public Object evaluate(final Object item, final QName returnType) throws XPathExpressionException {
        if (returnType == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_ARG_CANNOT_BE_NULL", new Object[] { "returnType" });
            throw new NullPointerException(fmsg);
        }
        if (!this.isSupported(returnType)) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_UNSUPPORTED_RETURN_TYPE", new Object[] { returnType.toString() });
            throw new IllegalArgumentException(fmsg);
        }
        try {
            return this.eval(item, returnType);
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
    
    public String evaluate(final Object item) throws XPathExpressionException {
        return (String)this.evaluate(item, XPathConstants.STRING);
    }
    
    public Object evaluate(final InputSource source, final QName returnType) throws XPathExpressionException {
        if (source == null || returnType == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_SOURCE_RETURN_TYPE_CANNOT_BE_NULL", null);
            throw new NullPointerException(fmsg);
        }
        if (!this.isSupported(returnType)) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_UNSUPPORTED_RETURN_TYPE", new Object[] { returnType.toString() });
            throw new IllegalArgumentException(fmsg);
        }
        try {
            if (XPathExpressionImpl.dbf == null) {
                (XPathExpressionImpl.dbf = DocumentBuilderFactory.newInstance()).setNamespaceAware(true);
                XPathExpressionImpl.dbf.setValidating(false);
            }
            XPathExpressionImpl.db = XPathExpressionImpl.dbf.newDocumentBuilder();
            final Document document = XPathExpressionImpl.db.parse(source);
            return this.eval(document, returnType);
        }
        catch (final Exception e) {
            throw new XPathExpressionException(e);
        }
    }
    
    public String evaluate(final InputSource source) throws XPathExpressionException {
        return (String)this.evaluate(source, XPathConstants.STRING);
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
    
    private static Document getDummyDocument() {
        try {
            if (XPathExpressionImpl.dbf == null) {
                (XPathExpressionImpl.dbf = DocumentBuilderFactory.newInstance()).setNamespaceAware(true);
                XPathExpressionImpl.dbf.setValidating(false);
            }
            XPathExpressionImpl.db = XPathExpressionImpl.dbf.newDocumentBuilder();
            final DOMImplementation dim = XPathExpressionImpl.db.getDOMImplementation();
            return XPathExpressionImpl.d = dim.createDocument("http://java.sun.com/jaxp/xpath", "dummyroot", null);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    static {
        XPathExpressionImpl.dbf = null;
        XPathExpressionImpl.db = null;
        XPathExpressionImpl.d = null;
    }
}
