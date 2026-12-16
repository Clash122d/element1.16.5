// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.expression;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.h2.value.DataType;
import ru.elementcraft.commons.__libraries__.h2.value.ValueNull;
import ru.elementcraft.commons.__libraries__.h2.value.Value;
import ru.elementcraft.commons.__libraries__.h2.value.TypeInfo;

public class TypedValueExpression extends ValueExpression
{
    public static final TypedValueExpression UNKNOWN;
    private final TypeInfo type;
    
    public static ValueExpression get(final Value value, final TypeInfo typeInfo) {
        return getImpl(value, typeInfo, true);
    }
    
    public static ValueExpression getTypedIfNull(final Value value, final TypeInfo typeInfo) {
        return getImpl(value, typeInfo, false);
    }
    
    private static ValueExpression getImpl(final Value value, final TypeInfo typeInfo, final boolean b) {
        if (value != ValueNull.INSTANCE) {
            if (b) {
                final DataType dataType = DataType.getDataType(typeInfo.getValueType());
                final TypeInfo type = value.getType();
                if ((dataType.supportsPrecision && typeInfo.getPrecision() != type.getPrecision()) || (dataType.supportsScale && typeInfo.getScale() != type.getScale()) || !Objects.equals(typeInfo.getExtTypeInfo(), type.getExtTypeInfo())) {
                    return new TypedValueExpression(value, typeInfo);
                }
            }
            return ValueExpression.get(value);
        }
        switch (typeInfo.getValueType()) {
            case 0: {
                return ValueExpression.NULL;
            }
            case 8: {
                return TypedValueExpression.UNKNOWN;
            }
            default: {
                return new TypedValueExpression(value, typeInfo);
            }
        }
    }
    
    private TypedValueExpression(final Value value, final TypeInfo type) {
        super(value);
        this.type = type;
    }
    
    @Override
    public TypeInfo getType() {
        return this.type;
    }
    
    @Override
    public StringBuilder getUnenclosedSQL(final StringBuilder sb, final int n) {
        if (this == TypedValueExpression.UNKNOWN) {
            sb.append("UNKNOWN");
        }
        else {
            this.value.getSQL(sb.append("CAST("), n | 0x4).append(" AS ");
            this.type.getSQL(sb, n).append(')');
        }
        return sb;
    }
    
    @Override
    public boolean isNullConstant() {
        return this.value == ValueNull.INSTANCE;
    }
    
    static {
        UNKNOWN = new TypedValueExpression(ValueNull.INSTANCE, TypeInfo.TYPE_BOOLEAN);
    }
}
