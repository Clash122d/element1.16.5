// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;

public final class NavigableRole implements DotIdentifierSequence, Serializable
{
    public static final String IDENTIFIER_MAPPER_PROPERTY = "_identifierMapper";
    private final NavigableRole parent;
    private final String localName;
    private final String fullPath;
    
    public NavigableRole(final NavigableRole parent, final String localName) {
        this(parent, localName, '.');
    }
    
    public NavigableRole(final NavigableRole parent, final String localName, final char separator) {
        this.parent = parent;
        this.localName = localName;
        if ("_identifierMapper".equals(localName)) {
            this.fullPath = ((parent != null) ? parent.getFullPath() : "");
        }
        else {
            String prefix;
            if (parent != null) {
                final String resolvedParent = parent.getFullPath();
                if (StringHelper.isEmpty(resolvedParent)) {
                    prefix = "";
                }
                else {
                    prefix = resolvedParent + separator;
                }
            }
            else {
                prefix = "";
            }
            this.fullPath = prefix + localName;
        }
    }
    
    public NavigableRole(final String localName) {
        this(null, localName);
    }
    
    public NavigableRole() {
        this("");
    }
    
    @Override
    public NavigableRole append(final String name) {
        return new NavigableRole(this, name);
    }
    
    public NavigableRole appendContainer(final String name) {
        return new NavigableRole(this, name, '#');
    }
    
    @Override
    public NavigableRole getParent() {
        return this.parent;
    }
    
    @Override
    public String getLocalName() {
        return this.localName;
    }
    
    public String getNavigableName() {
        return this.getLocalName();
    }
    
    @Override
    public String getFullPath() {
        return this.fullPath;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.fullPath;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || NavigableRole.class != o.getClass()) {
            return false;
        }
        final NavigableRole that = (NavigableRole)o;
        return this.fullPath.equals(that.fullPath);
    }
    
    @Override
    public int hashCode() {
        return this.fullPath.hashCode();
    }
}
