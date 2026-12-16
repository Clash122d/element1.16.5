// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class QueryHelper
{
    private QueryHelper() {
    }
    
    @SafeVarargs
    public static <T> SqmExpressible<? extends T> highestPrecedenceType(final SqmExpressible<? extends T>... types) {
        if (types == null || types.length == 0) {
            return null;
        }
        if (types.length == 1) {
            return types[0];
        }
        SqmExpressible<? extends T> highest = (SqmExpressible<? extends T>)highestPrecedenceType2((SqmExpressible<?>)types[0], (SqmExpressible<?>)types[1]);
        for (int i = 2; i < types.length; ++i) {
            highest = (SqmExpressible<? extends T>)highestPrecedenceType2((SqmExpressible<?>)highest, (SqmExpressible<?>)types[i]);
        }
        return highest;
    }
    
    public static <X> SqmExpressible<? extends X> highestPrecedenceType2(final SqmExpressible<? extends X> type1, final SqmExpressible<? extends X> type2) {
        if (type1 == null && type2 == null) {
            return null;
        }
        if (type1 == null) {
            return type2;
        }
        if (type2 == null) {
            return type1;
        }
        if (type1 instanceof SqmPathSource) {
            return type1;
        }
        if (type2 instanceof SqmPathSource) {
            return type2;
        }
        if (type1.getExpressibleJavaType() == null) {
            return type2;
        }
        if (type2.getExpressibleJavaType() == null) {
            return type1;
        }
        if (type2.getExpressibleJavaType().isWider(type1.getExpressibleJavaType())) {
            return type2;
        }
        return type1;
    }
}
