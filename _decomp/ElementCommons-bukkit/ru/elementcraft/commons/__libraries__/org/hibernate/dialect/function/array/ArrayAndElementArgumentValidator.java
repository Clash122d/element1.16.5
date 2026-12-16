// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.FunctionArgumentException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.produce.function.ArgumentsValidator;

public class ArrayAndElementArgumentValidator extends ArrayArgumentValidator
{
    public static final ArgumentsValidator DEFAULT_INSTANCE;
    private final int[] elementIndexes;
    
    public ArrayAndElementArgumentValidator(final int arrayIndex, final int... elementIndexes) {
        super(arrayIndex);
        this.elementIndexes = elementIndexes;
    }
    
    @Override
    public void validate(final List<? extends SqmTypedNode<?>> arguments, final String functionName, final TypeConfiguration typeConfiguration) {
        final BasicType<?> expectedElementType = this.getElementType(arguments, functionName, typeConfiguration);
        for (final int elementIndex : this.elementIndexes) {
            if (elementIndex < arguments.size()) {
                final SqmTypedNode<?> elementArgument = (SqmTypedNode<?>)arguments.get(elementIndex);
                final SqmExpressible<?> elementType = elementArgument.getExpressible().getSqmType();
                if (expectedElementType != null && elementType != null && expectedElementType != elementType) {
                    throw new FunctionArgumentException(String.format("Parameter %d of function '%s()' has type %s, but argument is of type '%s'", elementIndex, functionName, expectedElementType.getJavaTypeDescriptor().getTypeName(), elementType.getTypeName()));
                }
            }
        }
    }
    
    static {
        DEFAULT_INSTANCE = new ArrayAndElementArgumentValidator(0, new int[] { 1 });
    }
}
