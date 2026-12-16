// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmExpressibleAccessor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;

public interface SqmPathSource<J> extends SqmExpressible<J>, Bindable<J>, SqmExpressibleAccessor<J>
{
    String getPathName();
    
    DomainType<J> getSqmPathType();
    
    SqmPathSource<?> findSubPathSource(final String p0);
    
    default SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        return this.findSubPathSource(name);
    }
    
    default SqmPathSource<?> getSubPathSource(final String name) {
        final SqmPathSource<?> subPathSource = this.findSubPathSource(name);
        if (subPathSource == null) {
            throw new PathElementException(String.format(Locale.ROOT, "Could not resolve attribute '%s' of '%s'", name, this.getExpressible().getTypeName()));
        }
        return subPathSource;
    }
    
    default SqmPathSource<?> getSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        final SqmPathSource<?> subPathSource = this.findSubPathSource(name, metamodel);
        if (subPathSource == null) {
            throw new PathElementException(String.format(Locale.ROOT, "Could not resolve attribute '%s' of '%s'", name, this.getExpressible().getTypeName()));
        }
        return subPathSource;
    }
    
    default SqmPathSource<?> getIntermediatePathSource(final SqmPathSource<?> pathSource) {
        return null;
    }
    
    SqmPath<J> createSqmPath(final SqmPath<?> p0, final SqmPathSource<?> p1);
    
    default SqmExpressible<J> getExpressible() {
        return this.getSqmPathType();
    }
    
    default DomainType<J> getSqmType() {
        return this.getSqmPathType();
    }
    
    default boolean isGeneric() {
        return false;
    }
}
