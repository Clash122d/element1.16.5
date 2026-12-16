// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

public abstract class XPathFactory
{
    private static final boolean xalanInstalled;
    
    public static XPathFactory newInstance() {
        if (XPathFactory.xalanInstalled && XalanXPathAPI.isInstalled()) {
            return new XalanXPathFactory();
        }
        return new JDKXPathFactory();
    }
    
    public abstract XPathAPI newXPathAPI();
    
    static {
        boolean installed = false;
        try {
            final Class<?> funcTableClass = ClassLoaderUtils.loadClass("org.apache.xpath.compiler.FunctionTable", XPathFactory.class);
            if (funcTableClass != null) {
                installed = true;
            }
        }
        catch (final Exception ex) {}
        xalanInstalled = installed;
    }
}
