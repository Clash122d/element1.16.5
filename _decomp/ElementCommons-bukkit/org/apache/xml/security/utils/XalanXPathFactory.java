// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

public class XalanXPathFactory extends XPathFactory
{
    @Override
    public XPathAPI newXPathAPI() {
        return new XalanXPathAPI();
    }
}
