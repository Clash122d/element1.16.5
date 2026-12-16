// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;

public class UnknownPathException extends PathException
{
    public UnknownPathException(final String message) {
        super(message);
    }
    
    public UnknownPathException(final String message, final String hql, final Exception cause) {
        super(message, hql, cause);
    }
    
    public static UnknownPathException unknownSubPath(final SqmPath base, final String name) {
        return new UnknownPathException(String.format(Locale.ROOT, "Could not resolve path element '%s' relative to '%s' (%s)", name, base.getReferencedPathSource().getSqmPathType().getTypeName(), base.getNavigablePath()));
    }
}
