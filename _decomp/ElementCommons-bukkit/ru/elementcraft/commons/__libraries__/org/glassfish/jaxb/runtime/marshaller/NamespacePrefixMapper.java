// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.glassfish.jaxb.runtime.marshaller;

public abstract class NamespacePrefixMapper
{
    private static final String[] EMPTY_STRING;
    
    protected NamespacePrefixMapper() {
    }
    
    public abstract String getPreferredPrefix(final String p0, final String p1, final boolean p2);
    
    public String[] getPreDeclaredNamespaceUris() {
        return NamespacePrefixMapper.EMPTY_STRING;
    }
    
    public String[] getPreDeclaredNamespaceUris2() {
        return NamespacePrefixMapper.EMPTY_STRING;
    }
    
    public String[] getContextualNamespaceDecls() {
        return NamespacePrefixMapper.EMPTY_STRING;
    }
    
    static {
        EMPTY_STRING = new String[0];
    }
}
