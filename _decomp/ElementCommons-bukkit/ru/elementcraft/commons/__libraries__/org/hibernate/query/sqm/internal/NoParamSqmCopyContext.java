// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmParameter;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmQuerySource;

public class NoParamSqmCopyContext extends SimpleSqmCopyContext
{
    public NoParamSqmCopyContext() {
    }
    
    public NoParamSqmCopyContext(final SqmQuerySource querySource) {
        super(querySource);
    }
    
    @Override
    public <T> T getCopy(final T original) {
        if (original instanceof SqmParameter) {
            return original;
        }
        return super.getCopy(original);
    }
}
