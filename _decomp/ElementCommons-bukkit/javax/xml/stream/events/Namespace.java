// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream.events;

public interface Namespace extends Attribute
{
    String getNamespaceURI();
    
    String getPrefix();
    
    boolean isDefaultNamespaceDeclaration();
}
