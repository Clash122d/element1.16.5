// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import java.util.concurrent.atomic.AtomicLong;

public class SqmCreationHelper
{
    public static final String IMPLICIT_ALIAS = "{implicit}";
    private static final AtomicLong UNIQUE_ID_COUNTER;
    
    public static NavigablePath buildRootNavigablePath(final String base, final String alias) {
        return new NavigablePath(base, determineAlias(alias));
    }
    
    public static NavigablePath buildSubNavigablePath(final NavigablePath lhs, final String base, final String alias) {
        return lhs.append(base, determineAlias(alias));
    }
    
    public static String acquireUniqueAlias() {
        return Long.toString(SqmCreationHelper.UNIQUE_ID_COUNTER.incrementAndGet());
    }
    
    public static String determineAlias(final String alias) {
        if (alias == null) {
            return acquireUniqueAlias();
        }
        if (alias == "{implicit}") {
            return null;
        }
        return alias;
    }
    
    public static NavigablePath buildSubNavigablePath(final SqmPath<?> lhs, final String subNavigable, final String alias) {
        if (lhs == null) {
            throw new IllegalArgumentException("`lhs` cannot be null for a sub-navigable reference - " + subNavigable);
        }
        NavigablePath navigablePath = lhs.getNavigablePath();
        if (lhs.getResolvedModel() instanceof PluralPersistentAttribute && CollectionPart.Nature.fromName(subNavigable) == null) {
            navigablePath = navigablePath.append(CollectionPart.Nature.ELEMENT.getName());
        }
        return buildSubNavigablePath(navigablePath, subNavigable, alias);
    }
    
    private SqmCreationHelper() {
    }
    
    static {
        UNIQUE_ID_COUNTER = new AtomicLong();
    }
}
