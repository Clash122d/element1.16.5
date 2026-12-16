// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.source.spi;

import java.util.regex.Matcher;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import java.util.regex.Pattern;

public abstract class AbstractAttributeKey
{
    private static final String COLLECTION_ELEMENT = "collection&&element";
    private static final String DOT_COLLECTION_ELEMENT = ".collection&&element";
    private static final Pattern DOT_COLLECTION_ELEMENT_PATTERN;
    private final AbstractAttributeKey parent;
    private final String property;
    private final String fullPath;
    private final int depth;
    
    protected AbstractAttributeKey() {
        this(null, "");
    }
    
    protected AbstractAttributeKey(final String base) {
        this(null, base);
    }
    
    protected AbstractAttributeKey(final AbstractAttributeKey parent, final String property) {
        this.parent = parent;
        this.property = property;
        String prefix;
        if (parent != null) {
            final String resolvedParent = parent.getFullPath();
            if (StringHelper.isEmpty(resolvedParent)) {
                prefix = "";
            }
            else {
                prefix = resolvedParent + this.getDelimiter();
            }
            this.depth = parent.getDepth() + 1;
        }
        else {
            prefix = "";
            this.depth = 0;
        }
        this.fullPath = prefix + property;
    }
    
    public int getDepth() {
        return this.depth;
    }
    
    protected abstract char getDelimiter();
    
    public abstract AbstractAttributeKey append(final String p0);
    
    public AbstractAttributeKey getParent() {
        return this.parent;
    }
    
    public String getProperty() {
        return this.property;
    }
    
    public String getFullPath() {
        return this.fullPath;
    }
    
    public boolean isRoot() {
        return this.parent == null;
    }
    
    public boolean isCollectionElement() {
        return "collection&&element".equals(this.property);
    }
    
    public boolean isPartOfCollectionElement() {
        return this.fullPath.contains(".collection&&element");
    }
    
    public String stripCollectionElementMarker() {
        return AbstractAttributeKey.DOT_COLLECTION_ELEMENT_PATTERN.matcher(this.fullPath).replaceAll(Matcher.quoteReplacement(""));
    }
    
    @Override
    public String toString() {
        return this.getFullPath();
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final AbstractAttributeKey that = (AbstractAttributeKey)o;
        return this.fullPath.equals(that.fullPath);
    }
    
    @Override
    public int hashCode() {
        return this.fullPath.hashCode();
    }
    
    static {
        DOT_COLLECTION_ELEMENT_PATTERN = Pattern.compile(".collection&&element", 16);
    }
}
