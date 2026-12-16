// 
// Decompiled by Procyon v0.6.0
// 

package javax.xml.stream.events;

public interface EntityReference extends XMLEvent
{
    EntityDeclaration getDeclaration();
    
    String getName();
}
