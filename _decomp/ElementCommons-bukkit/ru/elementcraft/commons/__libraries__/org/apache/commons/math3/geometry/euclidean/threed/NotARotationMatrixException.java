// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.geometry.euclidean.threed;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public class NotARotationMatrixException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = 5647178478658937642L;
    
    public NotARotationMatrixException(final Localizable specifier, final Object... parts) {
        super(specifier, parts);
    }
}
