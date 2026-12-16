// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import org.checkerframework.dataflow.qual.SideEffectFree;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import java.util.Objects;
import org.checkerframework.dataflow.qual.Pure;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.io.Serializable;

@Incubating
public class NavigablePath implements DotIdentifierSequence, Serializable
{
    public static final String IDENTIFIER_MAPPER_PROPERTY = "_identifierMapper";
    private final NavigablePath parent;
    private final String localName;
    private final String alias;
    private final String identifierForTableGroup;
    private final int hashCode;
    
    public NavigablePath(final String localName) {
        this(localName, null);
    }
    
    public NavigablePath(final String rootName, String alias) {
        this.parent = null;
        alias = (this.alias = StringHelper.nullIfEmpty(alias));
        this.localName = rootName;
        this.identifierForTableGroup = rootName;
        this.hashCode = this.localName.hashCode() + ((alias == null) ? 0 : alias.hashCode());
    }
    
    public NavigablePath(final NavigablePath parent, final String navigableName) {
        this(parent, navigableName, null);
    }
    
    public NavigablePath(final NavigablePath parent, final String localName, String alias) {
        assert parent != null;
        this.parent = parent;
        alias = (this.alias = StringHelper.nullIfEmpty(alias));
        final String aliasedLocalName = (alias == null) ? localName : (localName + "(" + alias);
        this.hashCode = parent.hashCode() + aliasedLocalName.hashCode();
        if ("_identifierMapper".equals(localName)) {
            this.localName = "";
            this.identifierForTableGroup = parent.getFullPath();
        }
        else {
            this.localName = localName;
            final String parentFullPath = parent.getFullPath();
            this.identifierForTableGroup = (StringHelper.isEmpty(parentFullPath) ? aliasedLocalName : (parentFullPath + "." + localName));
        }
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    public NavigablePath(final NavigablePath parent, final String localName, final String alias, final String identifierForTableGroup, final FullPathCalculator fullPathCalculator, final int hashCode) {
        this(parent, localName, alias, identifierForTableGroup, hashCode);
    }
    
    public NavigablePath(final NavigablePath parent, final String localName, final String alias, final String identifierForTableGroup, final int hashCode) {
        this.parent = parent;
        this.localName = localName;
        this.hashCode = hashCode;
        this.alias = StringHelper.nullIfEmpty(alias);
        this.identifierForTableGroup = identifierForTableGroup;
    }
    
    @Override
    public NavigablePath getParent() {
        return (this.parent instanceof TreatedNavigablePath) ? this.parent.getParent() : this.parent;
    }
    
    @Override
    public String getLocalName() {
        return this.localName;
    }
    
    public String getAlias() {
        return this.alias;
    }
    
    public boolean isAliased() {
        return this.alias != null;
    }
    
    public String getIdentifierForTableGroup() {
        return this.identifierForTableGroup;
    }
    
    @Pure
    @Override
    public int hashCode() {
        return this.hashCode;
    }
    
    @EnsuresNonNullIf(expression = { "#1" }, result = true)
    @Pure
    @Override
    public boolean equals(final Object other) {
        if (this == other) {
            return true;
        }
        if (other == null) {
            return false;
        }
        final DotIdentifierSequence otherPath = (DotIdentifierSequence)other;
        if (!this.localNamesMatch(otherPath)) {
            return false;
        }
        if (otherPath instanceof NavigablePath) {
            final NavigablePath otherNavigablePath = (NavigablePath)otherPath;
            return Objects.equals(this.getAlias(), otherNavigablePath.getAlias()) && Objects.equals(this.getRealParent(), otherNavigablePath.getRealParent());
        }
        return Objects.equals(this.getParent(), otherPath.getParent());
    }
    
    protected boolean localNamesMatch(final DotIdentifierSequence other) {
        if (other instanceof EntityIdentifierNavigablePath) {
            return this.localNamesMatch((EntityIdentifierNavigablePath)other);
        }
        return Objects.equals(this.getLocalName(), other.getLocalName());
    }
    
    protected boolean localNamesMatch(final EntityIdentifierNavigablePath other) {
        return Objects.equals(this.getLocalName(), other.getLocalName()) || Objects.equals(this.getLocalName(), other.getIdentifierAttributeName());
    }
    
    @Override
    public NavigablePath append(final String property) {
        return new NavigablePath(this, property);
    }
    
    public NavigablePath append(final String property, final String alias) {
        return new NavigablePath(this, property, alias);
    }
    
    public NavigablePath treatAs(final String entityName) {
        return new TreatedNavigablePath(this, entityName);
    }
    
    public NavigablePath treatAs(final String entityName, final String alias) {
        return new TreatedNavigablePath(this, entityName, alias);
    }
    
    public NavigablePath getRealParent() {
        return this.parent;
    }
    
    public boolean isParent(NavigablePath navigablePath) {
        while (navigablePath != null) {
            if (this.equals(navigablePath.getParent())) {
                return true;
            }
            navigablePath = navigablePath.getParent();
        }
        return false;
    }
    
    public boolean isSuffix(final DotIdentifierSequence dotIdentifierSequence) {
        if (dotIdentifierSequence == null) {
            return true;
        }
        if (!this.localNamesMatch(dotIdentifierSequence)) {
            return false;
        }
        final NavigablePath parent = this.getParent();
        return parent != null && parent.isSuffix(dotIdentifierSequence.getParent());
    }
    
    public NavigablePath trimSuffix(final DotIdentifierSequence suffix) {
        if (suffix == null) {
            return this;
        }
        if (!this.getLocalName().equals(suffix.getLocalName())) {
            return null;
        }
        final NavigablePath parent = this.getParent();
        if (parent != null) {
            return parent.trimSuffix(suffix.getParent());
        }
        return null;
    }
    
    public boolean isParentOrEqual(NavigablePath navigablePath) {
        while (navigablePath != null) {
            if (this.equals(navigablePath)) {
                return true;
            }
            navigablePath = navigablePath.getParent();
        }
        return false;
    }
    
    public boolean pathsMatch(final NavigablePath p) {
        return this == p || (p != null && this.localName.equals(p.localName) && ((this.parent != null) ? this.parent.pathsMatch(p.parent) : (p.parent == null && Objects.equals(this.alias, p.alias))));
    }
    
    public String relativize(final NavigablePath base) {
        final RelativePathCollector pathCollector = new RelativePathCollector();
        this.relativize(base, pathCollector);
        return pathCollector.resolve();
    }
    
    protected void relativize(final NavigablePath base, final RelativePathCollector collector) {
        if (this.equals(base)) {
            collector.matchedBase = true;
            return;
        }
        if (!collector.matchedBase && this.parent != null) {
            this.parent.relativize(base, collector);
        }
        collector.collectPath(this.getLocalName());
    }
    
    @Override
    public String getFullPath() {
        return (this.alias == null) ? this.identifierForTableGroup : (this.identifierForTableGroup + "(" + this.alias);
    }
    
    @SideEffectFree
    @Override
    public String toString() {
        return this.getFullPath();
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    protected static String calculateRootFullPath(final NavigablePath parent, final String rootName, final String alias) {
        assert parent == null;
        return (alias == null) ? rootName : (rootName + "(" + alias);
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    private static String calculateNormalFullPath(final NavigablePath parent, final String localName, final String alias) {
        final String parentFullPath = NullnessUtil.castNonNull(parent).getFullPath();
        final String baseFullPath = StringHelper.isEmpty(parentFullPath) ? localName : (parentFullPath + "." + localName);
        return (alias == null) ? baseFullPath : (baseFullPath + "(" + alias);
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    protected static String calculateIdMapperFullPath(final NavigablePath parent, final String localName, final String alias) {
        return (parent != null) ? parent.getFullPath() : "";
    }
    
    protected static class RelativePathCollector
    {
        private boolean matchedBase;
        private StringBuilder buffer;
        
        public void collectPath(final String path) {
            if (!this.matchedBase) {
                return;
            }
            if (this.buffer == null) {
                this.buffer = new StringBuilder();
            }
            else {
                this.buffer.append('.');
            }
            this.buffer.append(path);
        }
        
        public String resolve() {
            if (this.buffer == null) {
                return this.matchedBase ? "" : null;
            }
            return this.buffer.toString();
        }
    }
    
    @FunctionalInterface
    @Deprecated(since = "6.6", forRemoval = true)
    protected interface FullPathCalculator extends Serializable
    {
        String calculateFullPath(final NavigablePath p0, final String p1, final String p2);
    }
}
