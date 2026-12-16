// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;

public class PathHelper
{
    public static NavigablePath append(final SqmPath<?> lhs, final SqmPathSource<?> rhs, final SqmPathSource<?> intermediatePathSource) {
        return (intermediatePathSource == null) ? lhs.getNavigablePath().append(rhs.getPathName()) : lhs.getNavigablePath().append(intermediatePathSource.getPathName()).append(rhs.getPathName());
    }
}
