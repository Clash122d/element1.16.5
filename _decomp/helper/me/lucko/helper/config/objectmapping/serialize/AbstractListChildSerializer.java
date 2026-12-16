// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.objectmapping.serialize;

import me.lucko.helper.config.util.CheckedConsumer;
import com.google.common.collect.ImmutableList;
import java.util.List;
import me.lucko.helper.config.objectmapping.ObjectMappingException;
import me.lucko.helper.config.ConfigurationNode;
import com.google.common.reflect.TypeToken;

abstract class AbstractListChildSerializer<T> implements TypeSerializer<T>
{
    @Override
    public final T deserialize(final TypeToken<?> type, final ConfigurationNode value) throws ObjectMappingException {
        final TypeToken<?> entryType = this.getElementType(type);
        final TypeSerializer<?> entrySerial = value.getOptions().getSerializers().get(entryType);
        if (entrySerial == null) {
            throw new ObjectMappingException("No applicable type serializer for type " + entryType);
        }
        if (value.isList()) {
            final List<? extends ConfigurationNode> values = value.getChildrenList();
            final T ret = this.createNew(values.size(), entryType);
            for (int i = 0; i < values.size(); ++i) {
                this.deserializeSingle(i, ret, entrySerial.deserialize(entryType, (ConfigurationNode)values.get(i)));
            }
            return ret;
        }
        final Object unwrappedVal = value.getValue();
        if (unwrappedVal != null) {
            final T ret = this.createNew(1, entryType);
            this.deserializeSingle(0, ret, entrySerial.deserialize(entryType, value));
            return ret;
        }
        return this.createNew(0, entryType);
    }
    
    @Override
    public final void serialize(final TypeToken<?> type, final T obj, final ConfigurationNode value) throws ObjectMappingException {
        final TypeToken<?> entryType = this.getElementType(type);
        final TypeSerializer entrySerial = value.getOptions().getSerializers().get(entryType);
        if (entrySerial == null) {
            throw new ObjectMappingException("No applicable type serializer for type " + entryType);
        }
        value.setValue(ImmutableList.of());
        if (obj != null) {
            this.forEachElement(obj, el -> entrySerial.serialize(entryType, el, value.appendListNode()));
        }
    }
    
    abstract TypeToken<?> getElementType(final TypeToken<?> containerType) throws ObjectMappingException;
    
    abstract T createNew(final int length, final TypeToken<?> elementType) throws ObjectMappingException;
    
    abstract void forEachElement(final T collection, final CheckedConsumer<Object, ObjectMappingException> action) throws ObjectMappingException;
    
    abstract void deserializeSingle(final int index, final T collection, final Object deserialized) throws ObjectMappingException;
}
