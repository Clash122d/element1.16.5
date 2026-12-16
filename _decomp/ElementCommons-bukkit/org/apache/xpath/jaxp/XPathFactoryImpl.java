// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xpath.jaxp;

import javax.xml.xpath.XPathFactoryConfigurationException;
import javax.xml.xpath.XPath;
import org.apache.xpath.res.XPATHMessages;
import javax.xml.xpath.XPathVariableResolver;
import javax.xml.xpath.XPathFunctionResolver;
import javax.xml.xpath.XPathFactory;

public class XPathFactoryImpl extends XPathFactory
{
    private static final String CLASS_NAME = "XPathFactoryImpl";
    private XPathFunctionResolver xPathFunctionResolver;
    private XPathVariableResolver xPathVariableResolver;
    private boolean featureSecureProcessing;
    
    public XPathFactoryImpl() {
        this.xPathFunctionResolver = null;
        this.xPathVariableResolver = null;
        this.featureSecureProcessing = false;
    }
    
    public boolean isObjectModelSupported(final String objectModel) {
        if (objectModel == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_OBJECT_MODEL_NULL", new Object[] { this.getClass().getName() });
            throw new NullPointerException(fmsg);
        }
        if (objectModel.length() == 0) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_OBJECT_MODEL_EMPTY", new Object[] { this.getClass().getName() });
            throw new IllegalArgumentException(fmsg);
        }
        return objectModel.equals("http://java.sun.com/jaxp/xpath/dom");
    }
    
    public XPath newXPath() {
        return new XPathImpl(this.xPathVariableResolver, this.xPathFunctionResolver, this.featureSecureProcessing);
    }
    
    public void setFeature(final String name, final boolean value) throws XPathFactoryConfigurationException {
        if (name == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_FEATURE_NAME_NULL", new Object[] { "XPathFactoryImpl", value ? Boolean.TRUE : Boolean.FALSE });
            throw new NullPointerException(fmsg);
        }
        if (name.equals("http://javax.xml.XMLConstants/feature/secure-processing")) {
            this.featureSecureProcessing = value;
            return;
        }
        final String fmsg = XPATHMessages.createXPATHMessage("ER_FEATURE_UNKNOWN", new Object[] { name, "XPathFactoryImpl", value ? Boolean.TRUE : Boolean.FALSE });
        throw new XPathFactoryConfigurationException(fmsg);
    }
    
    public boolean getFeature(final String name) throws XPathFactoryConfigurationException {
        if (name == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_GETTING_NULL_FEATURE", new Object[] { "XPathFactoryImpl" });
            throw new NullPointerException(fmsg);
        }
        if (name.equals("http://javax.xml.XMLConstants/feature/secure-processing")) {
            return this.featureSecureProcessing;
        }
        final String fmsg = XPATHMessages.createXPATHMessage("ER_GETTING_UNKNOWN_FEATURE", new Object[] { name, "XPathFactoryImpl" });
        throw new XPathFactoryConfigurationException(fmsg);
    }
    
    public void setXPathFunctionResolver(final XPathFunctionResolver resolver) {
        if (resolver == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_NULL_XPATH_FUNCTION_RESOLVER", new Object[] { "XPathFactoryImpl" });
            throw new NullPointerException(fmsg);
        }
        this.xPathFunctionResolver = resolver;
    }
    
    public void setXPathVariableResolver(final XPathVariableResolver resolver) {
        if (resolver == null) {
            final String fmsg = XPATHMessages.createXPATHMessage("ER_NULL_XPATH_VARIABLE_RESOLVER", new Object[] { "XPathFactoryImpl" });
            throw new NullPointerException(fmsg);
        }
        this.xPathVariableResolver = resolver;
    }
}
