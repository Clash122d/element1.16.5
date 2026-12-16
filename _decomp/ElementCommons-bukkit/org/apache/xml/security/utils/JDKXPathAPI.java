// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathExpressionException;
import javax.xml.namespace.NamespaceContext;
import javax.xml.xpath.XPathFactoryConfigurationException;
import javax.xml.transform.TransformerException;
import org.w3c.dom.NodeList;
import org.w3c.dom.Node;
import javax.xml.xpath.XPathExpression;
import javax.xml.xpath.XPathFactory;

class JDKXPathAPI implements XPathAPI
{
    private XPathFactory xpf;
    private String xpathStr;
    private XPathExpression xpathExpression;
    
    @Override
    public NodeList selectNodeList(final Node contextNode, final Node xpathnode, final String str, final Node namespaceNode) throws TransformerException {
        if (!str.equals(this.xpathStr) || this.xpathExpression == null) {
            if (this.xpf == null) {
                this.xpf = XPathFactory.newInstance();
                try {
                    this.xpf.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
                }
                catch (final XPathFactoryConfigurationException ex) {
                    throw new TransformerException(ex);
                }
            }
            final XPath xpath = this.xpf.newXPath();
            xpath.setNamespaceContext(new DOMNamespaceContext(namespaceNode));
            this.xpathStr = str;
            try {
                this.xpathExpression = xpath.compile(this.xpathStr);
            }
            catch (final XPathExpressionException ex2) {
                throw new TransformerException(ex2);
            }
        }
        try {
            return (NodeList)this.xpathExpression.evaluate(contextNode, XPathConstants.NODESET);
        }
        catch (final XPathExpressionException ex3) {
            throw new TransformerException(ex3);
        }
    }
    
    @Override
    public boolean evaluate(final Node contextNode, final Node xpathnode, final String str, final Node namespaceNode) throws TransformerException {
        if (!str.equals(this.xpathStr) || this.xpathExpression == null) {
            if (this.xpf == null) {
                this.xpf = XPathFactory.newInstance();
                try {
                    this.xpf.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", Boolean.TRUE);
                }
                catch (final XPathFactoryConfigurationException ex) {
                    throw new TransformerException(ex);
                }
            }
            final XPath xpath = this.xpf.newXPath();
            xpath.setNamespaceContext(new DOMNamespaceContext(namespaceNode));
            this.xpathStr = str;
            try {
                this.xpathExpression = xpath.compile(this.xpathStr);
            }
            catch (final XPathExpressionException ex2) {
                throw new TransformerException(ex2);
            }
        }
        try {
            return (boolean)this.xpathExpression.evaluate(contextNode, XPathConstants.BOOLEAN);
        }
        catch (final XPathExpressionException ex3) {
            throw new TransformerException(ex3);
        }
    }
    
    @Override
    public void clear() {
        this.xpathStr = null;
        this.xpathExpression = null;
        this.xpf = null;
    }
}
