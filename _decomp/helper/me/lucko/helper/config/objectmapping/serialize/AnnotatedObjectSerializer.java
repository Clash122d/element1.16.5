// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.objectmapping.ObjectMapper;
import java.lang.reflect.Modifier;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

class AnnotatedObjectSerializer implements TypeSerializer<Object>
{
    public static final String CLASS_KEY = "__class__";
    
    @Override
    public Object deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        final TypeToken<?> clazz = this.getInstantiableType(type, value.getNode("__class__").getString());
        return value.getOptions().getObjectMapperFactory().getMapper(clazz).bindToNew().populate(value);
    }
    
    private TypeToken<?> getInstantiableType(final TypeToken<?> type, final String configuredName) throws ObjectMappingException {
        final Class<?> rawType = type.getRawType();
        TypeToken<?> retClass;
        if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
            if (configuredName == null) {
                throw new ObjectMappingException("No available configured type for instances of " + type);
            }
            try {
                retClass = (TypeToken<?>)TypeToken.of((Class)Class.forName(configuredName));
            }
            catch (final ClassNotFoundException e) {
                throw new ObjectMappingException("Unknown class of object " + configuredName, e);
            }
            if (!retClass.isSubtypeOf((TypeToken)type)) {
                throw new ObjectMappingException("Configured type " + configuredName + " does not extend " + rawType.getCanonicalName());
            }
        }
        else {
            retClass = type;
        }
        return retClass;
    }
    
    @Override
    public void serialize(final TypeToken<?> type, final Object obj, final ConfigurationNode value) throws ObjectMappingException {
        if (obj == null) {
            final ConfigurationNode clazz = value.getNode("__class__");
            value.setValue(null);
            if (!clazz.isVirtual()) {
                value.getNode("__class__").setValue(clazz);
            }
            return;
        }
        final Class<?> rawType = type.getRawType();
        ObjectMapper<?> mapper;
        if (rawType.isInterface() || Modifier.isAbstract(rawType.getModifiers())) {
            value.getNode("__class__").setValue(obj.getClass().getName());
            mapper = value.getOptions().getObjectMapperFactory().getMapper(obj.getClass());
        }
        else {
            mapper = value.getOptions().getObjectMapperFactory().getMapper(type);
        }
        mapper.bind(obj).serialize(value);
    }
}
