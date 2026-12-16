// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.DotIdentifierSequence;

@Deprecated(since = "6", forRemoval = true)
public class PropertyPath implements DotIdentifierSequence
{
    public static final String IDENTIFIER_MAPPER_PROPERTY = "_identifierMapper";
    private final PropertyPath parent;
    private final String property;
    private final String fullPath;
    
    public PropertyPath(final PropertyPath parent, final String property) {
        this.parent = parent;
        this.property = property;
        if ("_identifierMapper".equals(property)) {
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
                    prefix = resolvedParent;
                }
            }
            else {
                prefix = "";
            }
            this.fullPath = prefix + property;
        }
    }
    
    public PropertyPath(final String property) {
        this(null, property);
    }
    
    public PropertyPath() {
        this("");
    }
    
    @Override
    public PropertyPath append(final String property) {
        return new PropertyPath(this, property);
    }
    
    @Override
    public PropertyPath getParent() {
        return this.parent;
    }
    
    @Override
    public String getLocalName() {
        return this.property;
    }
    
    public String getProperty() {
        return this.property;
    }
    
    @Override
    public String getFullPath() {
        return this.fullPath;
    }
    
    @Override
    public boolean isRoot() {
        return this.parent == null && StringHelper.isEmpty(this.property);
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.fullPath;
    }
}
