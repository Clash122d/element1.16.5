// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlbeans.impl.xpath;

import org.apache.xmlbeans.XmlError;
import org.apache.xmlbeans.XmlException;
import java.util.Map;

public class XPath
{
    public static final String _NS_BOUNDARY = "$xmlbeans!ns_boundary";
    public static final String _DEFAULT_ELT_NS = "$xmlbeans!default_uri";
    final Selector _selector;
    private final boolean _sawDeepDot;
    
    public static XPath compileXPath(final String xpath) throws XPathCompileException {
        return compileXPath(xpath, "$this", null);
    }
    
    public static XPath compileXPath(final String xpath, final String currentNodeVar) throws XPathCompileException {
        return compileXPath(xpath, currentNodeVar, null);
    }
    
    public static XPath compileXPath(final String xpath, final Map<String, String> namespaces) throws XPathCompileException {
        return compileXPath(xpath, "$this", namespaces);
    }
    
    public static XPath compileXPath(final String xpath, final String currentNodeVar, final Map<String, String> namespaces) throws XPathCompileException {
        return new XPathCompilationContext(namespaces, currentNodeVar).compile(xpath);
    }
    
    XPath(final Selector selector, final boolean sawDeepDot) {
        this._selector = selector;
        this._sawDeepDot = sawDeepDot;
    }
    
    public boolean sawDeepDot() {
        return this._sawDeepDot;
    }
    
    public static class XPathCompileException extends XmlException
    {
        XPathCompileException(final XmlError err) {
            super(err.toString(), null, err);
        }
    }
    
    static final class Selector
    {
        final XPathStep[] _paths;
        
        Selector(final XPathStep[] paths) {
            this._paths = paths;
        }
    }
}
