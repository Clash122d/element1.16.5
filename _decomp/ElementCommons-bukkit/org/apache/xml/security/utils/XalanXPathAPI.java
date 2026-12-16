// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import org.slf4j.LoggerFactory;
import java.lang.reflect.Method;
import org.apache.xml.security.transforms.implementations.FuncHere;
import org.apache.xpath.Expression;
import java.lang.reflect.Constructor;
import javax.xml.transform.ErrorListener;
import javax.xml.transform.SourceLocator;
import org.apache.xml.utils.PrefixResolver;
import org.apache.xml.utils.PrefixResolverDefault;
import org.w3c.dom.Document;
import javax.xml.transform.TransformerException;
import org.apache.xpath.objects.XObject;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import org.apache.xpath.XPathContext;
import org.apache.xpath.compiler.FunctionTable;
import org.apache.xpath.XPath;
import org.slf4j.Logger;

class XalanXPathAPI implements XPathAPI
{
    private static final Logger LOG;
    private String xpathStr;
    private XPath xpath;
    private static FunctionTable funcTable;
    private static boolean installed;
    private XPathContext context;
    
    @Override
    public NodeList selectNodeList(final Node contextNode, final Node xpathnode, final String str, final Node namespaceNode) throws TransformerException {
        final XObject list = this.eval(contextNode, xpathnode, str, namespaceNode);
        return list.nodelist();
    }
    
    @Override
    public boolean evaluate(final Node contextNode, final Node xpathnode, final String str, final Node namespaceNode) throws TransformerException {
        final XObject object = this.eval(contextNode, xpathnode, str, namespaceNode);
        return object.bool();
    }
    
    @Override
    public void clear() {
        this.xpathStr = null;
        this.xpath = null;
        this.context = null;
    }
    
    public static boolean isInstalled() {
        return XalanXPathAPI.installed;
    }
    
    private XObject eval(final Node contextNode, final Node xpathnode, final String str, final Node namespaceNode) throws TransformerException {
        if (this.context == null) {
            (this.context = new XPathContext(xpathnode)).setSecureProcessing(true);
        }
        final Node resolverNode = (namespaceNode.getNodeType() == 9) ? ((Document)namespaceNode).getDocumentElement() : namespaceNode;
        final PrefixResolverDefault prefixResolver = new PrefixResolverDefault(resolverNode);
        if (!str.equals(this.xpathStr)) {
            if (str.indexOf("here()") > 0) {
                this.context.reset();
            }
            this.xpath = this.createXPath(str, prefixResolver);
            this.xpathStr = str;
        }
        final int ctxtNode = this.context.getDTMHandleFromNode(contextNode);
        return this.xpath.execute(this.context, ctxtNode, prefixResolver);
    }
    
    private XPath createXPath(final String str, final PrefixResolver prefixResolver) throws TransformerException {
        XPath xpath = null;
        final Class<?>[] classes = { String.class, SourceLocator.class, PrefixResolver.class, Integer.TYPE, ErrorListener.class, FunctionTable.class };
        final Object[] objects = { str, null, prefixResolver, 0, null, XalanXPathAPI.funcTable };
        try {
            final Constructor<?> constructor = XPath.class.getConstructor(classes);
            xpath = (XPath)constructor.newInstance(objects);
        }
        catch (final Exception ex) {
            XalanXPathAPI.LOG.debug(ex.getMessage(), (Throwable)ex);
        }
        if (xpath == null) {
            xpath = new XPath(str, null, prefixResolver, 0, null);
        }
        return xpath;
    }
    
    private static synchronized void fixupFunctionTable() {
        XalanXPathAPI.installed = false;
        if (new FunctionTable().functionAvailable("here")) {
            XalanXPathAPI.LOG.debug("Here function already registered");
            XalanXPathAPI.installed = true;
            return;
        }
        XalanXPathAPI.LOG.debug("Registering Here function");
        try {
            final Class<?>[] args = { String.class, Expression.class };
            final Method installFunction = FunctionTable.class.getMethod("installFunction", args);
            if ((installFunction.getModifiers() & 0x8) != 0x0) {
                final Object[] params = { "here", new FuncHere() };
                installFunction.invoke(null, params);
                XalanXPathAPI.installed = true;
            }
        }
        catch (final Exception ex) {
            XalanXPathAPI.LOG.debug("Error installing function using the static installFunction method", (Throwable)ex);
        }
        if (!XalanXPathAPI.installed) {
            try {
                XalanXPathAPI.funcTable = new FunctionTable();
                final Class<?>[] args = { String.class, Class.class };
                final Method installFunction = FunctionTable.class.getMethod("installFunction", args);
                final Object[] params = { "here", FuncHere.class };
                installFunction.invoke(XalanXPathAPI.funcTable, params);
                XalanXPathAPI.installed = true;
            }
            catch (final Exception ex) {
                XalanXPathAPI.LOG.debug("Error installing function using the static installFunction method", (Throwable)ex);
            }
        }
        if (XalanXPathAPI.installed) {
            XalanXPathAPI.LOG.debug("Registered class {} for XPath function 'here()' function in internal table", (Object)FuncHere.class.getName());
        }
        else {
            XalanXPathAPI.LOG.debug("Unable to register class {} for XPath function 'here()' function in internal table", (Object)FuncHere.class.getName());
        }
    }
    
    static {
        LOG = LoggerFactory.getLogger((Class)XalanXPathAPI.class);
        fixupFunctionTable();
    }
}
