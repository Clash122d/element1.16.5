// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.utils;

public class JDKXPathFactory extends XPathFactory
{
    @Override
    public XPathAPI newXPathAPI() {
        return new JDKXPathAPI();
    }
}
