// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.xml;

import org.mozilla.javascript.Ref;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.ScriptRuntime;
import org.mozilla.javascript.Scriptable;

public abstract class XMLLib
{
    private static final Object XML_LIB_KEY;
    
    static {
        XML_LIB_KEY = new Object();
    }
    
    public static XMLLib extractFromScopeOrNull(final Scriptable scope) {
        final ScriptableObject so = ScriptRuntime.getLibraryScopeOrNull(scope);
        if (so == null) {
            return null;
        }
        ScriptableObject.getProperty(so, "XML");
        return (XMLLib)so.getAssociatedValue(XMLLib.XML_LIB_KEY);
    }
    
    public static XMLLib extractFromScope(final Scriptable scope) {
        final XMLLib lib = extractFromScopeOrNull(scope);
        if (lib != null) {
            return lib;
        }
        final String msg = ScriptRuntime.getMessage0("msg.XML.not.available");
        throw Context.reportRuntimeError(msg);
    }
    
    protected final XMLLib bindToScope(final Scriptable scope) {
        final ScriptableObject so = ScriptRuntime.getLibraryScopeOrNull(scope);
        if (so == null) {
            throw new IllegalStateException();
        }
        return (XMLLib)so.associateValue(XMLLib.XML_LIB_KEY, this);
    }
    
    public abstract boolean isXMLName(final Context p0, final Object p1);
    
    public abstract Ref nameRef(final Context p0, final Object p1, final Scriptable p2, final int p3);
    
    public abstract Ref nameRef(final Context p0, final Object p1, final Object p2, final Scriptable p3, final int p4);
    
    public abstract String escapeAttributeValue(final Object p0);
    
    public abstract String escapeTextValue(final Object p0);
    
    public abstract Object toDefaultXmlNamespace(final Context p0, final Object p1);
    
    public void setIgnoreComments(final boolean b) {
        throw new UnsupportedOperationException();
    }
    
    public void setIgnoreWhitespace(final boolean b) {
        throw new UnsupportedOperationException();
    }
    
    public void setIgnoreProcessingInstructions(final boolean b) {
        throw new UnsupportedOperationException();
    }
    
    public void setPrettyPrinting(final boolean b) {
        throw new UnsupportedOperationException();
    }
    
    public void setPrettyIndent(final int i) {
        throw new UnsupportedOperationException();
    }
    
    public boolean isIgnoreComments() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isIgnoreProcessingInstructions() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isIgnoreWhitespace() {
        throw new UnsupportedOperationException();
    }
    
    public boolean isPrettyPrinting() {
        throw new UnsupportedOperationException();
    }
    
    public int getPrettyIndent() {
        throw new UnsupportedOperationException();
    }
    
    public abstract static class Factory
    {
        public static Factory create(final String className) {
            return new Factory() {
                @Override
                public String getImplementationClassName() {
                    return className;
                }
            };
        }
        
        public abstract String getImplementationClassName();
    }
}
