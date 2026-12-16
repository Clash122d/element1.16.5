// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class EntityIdentifierNavigablePath extends NavigablePath
{
    private final String identifierAttributeName;
    
    public EntityIdentifierNavigablePath(final NavigablePath parent, final String identifierAttributeName) {
        super(parent, "{id}");
        this.identifierAttributeName = identifierAttributeName;
    }
    
    public EntityIdentifierNavigablePath(final NavigablePath parent, final String alias, final String identifierAttributeName) {
        super(parent, "{id}", alias);
        this.identifierAttributeName = identifierAttributeName;
    }
    
    public String getIdentifierAttributeName() {
        return this.identifierAttributeName;
    }
    
    @Override
    public String getLocalName() {
        return "{id}";
    }
    
    @Override
    protected boolean localNamesMatch(final DotIdentifierSequence otherPath) {
        final String otherLocalName = otherPath.getLocalName();
        return otherLocalName.equals(this.getLocalName()) || otherLocalName.equals(this.identifierAttributeName);
    }
    
    @Override
    protected boolean localNamesMatch(final EntityIdentifierNavigablePath otherPath) {
        return super.localNamesMatch(otherPath);
    }
}
