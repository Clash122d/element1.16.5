// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.math3.stat.regression;

import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.util.Localizable;
import ru.elementcraft.commons.__libraries__.org.apache.commons.math3.exception.MathIllegalArgumentException;

public class ModelSpecificationException extends MathIllegalArgumentException
{
    private static final long serialVersionUID = 4206514456095401070L;
    
    public ModelSpecificationException(final Localizable pattern, final Object... args) {
        super(pattern, args);
    }
}
