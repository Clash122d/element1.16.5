// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public class ArraysOfSameTypeArgumentValidator implements ArgumentsValidator
{
    public static final ArgumentsValidator INSTANCE;
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        BasicPluralType<?, ?> arrayType = null;
        for (int i = 0; i < arguments.size(); ++i) {
            final SqmExpressible<?> expressible = ((SqmTypedNode)arguments.get(i)).getExpressible();
            final DomainType<?> sqmType;
            if (expressible != null && (sqmType = expressible.getSqmType()) != null) {
                if (arrayType == null) {
                    if (!(sqmType instanceof BasicPluralType)) {
                        throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' requires an array type, but argument is of type '%s'", i, functionName, sqmType.getTypeName()));
                    }
                    arrayType = (BasicPluralType)sqmType;
                }
                else if (!isCompatible(arrayType, sqmType)) {
                    throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' requires an array type %s, but argument is of type '%s'", i, functionName, arrayType.getTypeName(), sqmType.getTypeName()));
                }
            }
        }
    }
    
    private static boolean isCompatible(final BasicPluralType<?, ?> arrayType, final DomainType<?> sqmType) {
        return arrayType == sqmType || (sqmType instanceof BasicPluralType && Objects.equals(arrayType.getElementType(), ((BasicPluralType)sqmType).getElementType()));
    }
    
    @Override
    public String getSignature() {
        return "(ARRAY array0, ARRAY array1[, ARRAY array2, ...])";
    }
    
    static {
        INSTANCE = new ArraysOfSameTypeArgumentValidator();
    }
}
