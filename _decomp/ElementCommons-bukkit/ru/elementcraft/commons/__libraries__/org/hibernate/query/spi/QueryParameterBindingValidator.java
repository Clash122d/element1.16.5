// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.spi;

import java.util.Calendar;
import java.util.Date;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.QueryArgumentException;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TemporalType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.BindableType;

public class QueryParameterBindingValidator
{
    public static final QueryParameterBindingValidator INSTANCE;
    
    private QueryParameterBindingValidator() {
    }
    
    public void validate(final BindableType<?> paramType, final Object bind, final SessionFactoryImplementor sessionFactory) {
        this.validate(paramType, bind, null, sessionFactory);
    }
    
    public void validate(final BindableType<?> paramType, final Object bind, final TemporalType temporalPrecision, final SessionFactoryImplementor sessionFactory) {
        if (bind == null || paramType == null) {
            return;
        }
        final SqmExpressible<?> sqmExpressible = paramType.resolveExpressible(sessionFactory);
        Class<?> parameterJavaType;
        if (paramType.getBindableJavaType() != null) {
            parameterJavaType = paramType.getBindableJavaType();
        }
        else {
            parameterJavaType = sqmExpressible.getBindableJavaType();
        }
        if (parameterJavaType == null) {
            return;
        }
        if (bind instanceof Collection && !Collection.class.isAssignableFrom(parameterJavaType)) {
            this.validateCollectionValuedParameterBinding(parameterJavaType, (Collection<?>)bind, temporalPrecision);
        }
        else if (bind.getClass().isArray()) {
            this.validateArrayValuedParameterBinding(parameterJavaType, bind, temporalPrecision);
        }
        else if (!isValidBindValue(sqmExpressible.getExpressibleJavaType(), parameterJavaType, bind, temporalPrecision)) {
            throw new QueryArgumentException(String.format("Argument [%s] of type [%s] did not match parameter type [%s (%s)]", bind, bind.getClass().getName(), parameterJavaType.getName(), this.extractName(temporalPrecision)), parameterJavaType, bind);
        }
    }
    
    private String extractName(final TemporalType temporalType) {
        return (temporalType == null) ? "n/a" : temporalType.name();
    }
    
    private void validateCollectionValuedParameterBinding(final Class<?> parameterType, final Collection<?> value, final TemporalType temporalType) {
        for (final Object element : value) {
            if (!isValidBindValue(parameterType, element, temporalType)) {
                throw new QueryArgumentException(String.format("Parameter value element [%s] did not match expected type [%s (%s)]", element, parameterType.getName(), this.extractName(temporalType)), parameterType, element);
            }
        }
    }
    
    private static boolean isValidBindValue(final JavaType<?> expectedJavaType, final Class<?> expectedType, final Object value, final TemporalType temporalType) {
        if (value == null) {
            return true;
        }
        if (expectedJavaType.isInstance(value)) {
            return true;
        }
        if (temporalType != null) {
            final boolean parameterDeclarationIsTemporal = Date.class.isAssignableFrom(expectedType) || Calendar.class.isAssignableFrom(expectedType);
            final boolean bindIsTemporal = value instanceof Date || value instanceof Calendar;
            return parameterDeclarationIsTemporal && bindIsTemporal;
        }
        return false;
    }
    
    private static boolean isValidBindValue(final Class<?> expectedType, final Object value, final TemporalType temporalType) {
        if (expectedType.isPrimitive()) {
            if (expectedType == Boolean.TYPE) {
                return value instanceof Boolean;
            }
            if (expectedType == Character.TYPE) {
                return value instanceof Character;
            }
            if (expectedType == Byte.TYPE) {
                return value instanceof Byte;
            }
            if (expectedType == Short.TYPE) {
                return value instanceof Short;
            }
            if (expectedType == Integer.TYPE) {
                return value instanceof Integer;
            }
            if (expectedType == Long.TYPE) {
                return value instanceof Long;
            }
            if (expectedType == Float.TYPE) {
                return value instanceof Float;
            }
            return expectedType == Double.TYPE && value instanceof Double;
        }
        else {
            if (value == null) {
                return true;
            }
            if (expectedType.isInstance(value)) {
                return true;
            }
            if (temporalType != null) {
                final boolean parameterDeclarationIsTemporal = Date.class.isAssignableFrom(expectedType) || Calendar.class.isAssignableFrom(expectedType);
                final boolean bindIsTemporal = value instanceof Date || value instanceof Calendar;
                return parameterDeclarationIsTemporal && bindIsTemporal;
            }
            return false;
        }
    }
    
    private void validateArrayValuedParameterBinding(final Class<?> parameterType, final Object value, final TemporalType temporalType) {
        if (!parameterType.isArray()) {
            throw new QueryArgumentException(String.format("Encountered array-valued parameter binding, but was expecting [%s (%s)]", parameterType.getName(), this.extractName(temporalType)), parameterType, value);
        }
        if (value.getClass().getComponentType().isPrimitive()) {
            if (!parameterType.getComponentType().isAssignableFrom(value.getClass().getComponentType())) {
                throw new QueryArgumentException(String.format("Primitive array-valued parameter bind value type [%s] did not match expected type [%s (%s)]", value.getClass().getComponentType().getName(), parameterType.getName(), this.extractName(temporalType)), parameterType, value);
            }
        }
        else {
            final Object[] array2;
            final Object[] array = array2 = (Object[])value;
            for (final Object element : array2) {
                if (!isValidBindValue(parameterType.getComponentType(), element, temporalType)) {
                    throw new QueryArgumentException(String.format("Array-valued parameter value element [%s] did not match expected type [%s (%s)]", element, parameterType.getName(), this.extractName(temporalType)), parameterType, array);
                }
            }
        }
    }
    
    static {
        INSTANCE = new QueryParameterBindingValidator();
    }
}
