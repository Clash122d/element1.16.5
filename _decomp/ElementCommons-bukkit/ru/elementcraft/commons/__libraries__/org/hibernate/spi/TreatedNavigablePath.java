// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.NullnessUtil;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public class TreatedNavigablePath extends NavigablePath
{
    public TreatedNavigablePath(final NavigablePath parent, final String entityTypeName) {
        this(parent, entityTypeName, null);
    }
    
    public TreatedNavigablePath(final NavigablePath parent, final String entityTypeName, final String alias) {
        super(parent, "#" + entityTypeName, alias, "treat(" + parent + " as " + entityTypeName, 1);
        assert !(parent instanceof TreatedNavigablePath);
    }
    
    @Deprecated(since = "6.6", forRemoval = true)
    protected static String calculateTreatedFullPath(final NavigablePath parent, final String localName, final String alias) {
        return (alias == null) ? ("treat(" + parent + " as " + localName) : ("treat(" + parent + " as " + localName + ")(" + alias);
    }
    
    @Override
    public NavigablePath treatAs(final String entityName) {
        return new TreatedNavigablePath(NullnessUtil.castNonNull(this.getRealParent()), entityName);
    }
    
    @Override
    public NavigablePath treatAs(final String entityName, final String alias) {
        return new TreatedNavigablePath(NullnessUtil.castNonNull(this.getRealParent()), entityName, alias);
    }
}
