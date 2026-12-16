// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public class ArrayContainsArgumentValidator extends ArrayArgumentValidator
{
    public static final ArgumentsValidator INSTANCE;
    
    protected ArrayContainsArgumentValidator() {
        super(0);
    }
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        final BasicPluralType<?, ?> haystackType = this.getPluralType(0, arguments, functionName, typeConfiguration);
        final SqmExpressible<?> expressible = ((SqmTypedNode)arguments.get(1)).getExpressible();
        final SqmExpressible<?> needleType = (expressible == null) ? null : expressible.getSqmType();
        if (haystackType != null && needleType != null && !haystackType.equals(needleType) && !haystackType.getElementType().equals(needleType)) {
            throw new FunctionArgumentException(String.format("Parameter 1 of function '%s()' has type %s, but argument is of type '%s'", functionName, haystackType.getJavaTypeDescriptor().getTypeName(), needleType.getTypeName()));
        }
    }
    
    static {
        INSTANCE = new ArrayContainsArgumentValidator();
    }
}
