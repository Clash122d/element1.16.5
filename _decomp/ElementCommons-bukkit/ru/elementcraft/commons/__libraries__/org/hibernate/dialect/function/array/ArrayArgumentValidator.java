// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public class ArrayArgumentValidator implements ArgumentsValidator
{
    public static final ArgumentsValidator DEFAULT_INSTANCE;
    private final int arrayIndex;
    
    public ArrayArgumentValidator(final int arrayIndex) {
        this.arrayIndex = arrayIndex;
    }
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        this.getElementType(arguments, functionName, typeConfiguration);
    }
    
    protected BasicType<?> getElementType(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        return this.getElementType(this.arrayIndex, arguments, functionName, typeConfiguration);
    }
    
    protected BasicPluralType<?, ?> getPluralType(final int arrayIndex, final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        final SqmTypedNode<?> arrayArgument = (SqmTypedNode<?>)arguments.get(arrayIndex);
        final SqmExpressible<?> expressible = arrayArgument.getExpressible();
        if (expressible == null) {
            return null;
        }
        final SqmExpressible<?> arrayType = expressible.getSqmType();
        if (arrayType == null) {
            return null;
        }
        if (!(arrayType instanceof BasicPluralType)) {
            throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' requires an array type, but argument is of type '%s'", arrayIndex, functionName, arrayType.getTypeName()));
        }
        return (BasicPluralType)arrayType;
    }
    
    protected BasicType<?> getElementType(final int arrayIndex, final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        return this.getPluralType(arrayIndex, arguments, functionName, typeConfiguration).getElementType();
    }
    
    static {
        DEFAULT_INSTANCE = new ArrayArgumentValidator(0);
    }
}
