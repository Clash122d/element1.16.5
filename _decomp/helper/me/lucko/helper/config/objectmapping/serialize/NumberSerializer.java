// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.objectmapping.InvalidTypeException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;
import java.util.function.Predicate;

class NumberSerializer implements TypeSerializer<Number>
{
    public static Predicate<TypeToken<Number>> getPredicate() {
        return type -> {
            type = type.wrap();
            final Class clazz = type.getRawType();
            return Integer.class.equals(clazz) || Long.class.equals(clazz) || Short.class.equals(clazz) || Byte.class.equals(clazz) || Float.class.equals(clazz) || Double.class.equals(clazz);
        };
    }
    
    @Override
    public Number deserialize(TypeToken<?> type, final ConfigurationNode value) throws InvalidTypeException {
        type = (TypeToken<?>)type.wrap();
        final Class<?> clazz = type.getRawType();
        if (Integer.class.equals(clazz)) {
            return value.getInt();
        }
        if (Long.class.equals(clazz)) {
            return value.getLong();
        }
        if (Short.class.equals(clazz)) {
            return (short)value.getInt();
        }
        if (Byte.class.equals(clazz)) {
            return (byte)value.getInt();
        }
        if (Float.class.equals(clazz)) {
            return value.getFloat();
        }
        if (Double.class.equals(clazz)) {
            return value.getDouble();
        }
        return null;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Number obj, final ConfigurationNode value) throws ObjectMappingException {
        if (obj == null) {
            value.setValue(null);
            return;
        }
        if (value.getOptions().acceptsType(obj.getClass())) {
            value.setValue(obj);
            return;
        }
        if (obj instanceof Float && value.getOptions().acceptsType(Double.class)) {
            value.setValue(obj.doubleValue());
        }
        else if (obj instanceof Byte) {
            if (value.getOptions().acceptsType(Short.class)) {
                value.setValue(obj.shortValue());
            }
            else if (value.getOptions().acceptsType(Integer.class)) {
                value.setValue(obj.intValue());
            }
            else if (value.getOptions().acceptsType(Long.class)) {
                value.setValue(obj.longValue());
            }
        }
        else if (obj instanceof Short) {
            if (value.getOptions().acceptsType(Integer.class)) {
                value.setValue(obj.intValue());
            }
            else if (value.getOptions().acceptsType(Long.class)) {
                value.setValue(obj.longValue());
            }
        }
        else {
            if (!(obj instanceof Integer)) {
                throw new ObjectMappingException("Unable to coerce value of type " + obj.getClass() + " to one accepted by node " + value);
            }
            if (value.getOptions().acceptsType(Long.class)) {
                value.setValue(obj.longValue());
            }
        }
    }
}
