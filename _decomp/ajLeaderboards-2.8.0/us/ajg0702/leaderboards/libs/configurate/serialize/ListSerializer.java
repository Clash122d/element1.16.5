// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.configurate.serialize;

import java.util.Iterator;
import us.ajg0702.leaderboards.libs.configurate.util.CheckedConsumer;
import java.util.ArrayList;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import us.ajg0702.leaderboards.libs.geantyref.TypeToken;
import java.util.List;

final class ListSerializer extends AbstractListChildSerializer<List<?>>
{
    static final TypeToken<List<?>> TYPE;
    
    @Override
    protected Type elementType(final Type containerType) throws SerializationException {
        if (!(containerType instanceof ParameterizedType)) {
            throw new SerializationException(containerType, "Raw types are not supported for collections");
        }
        return ((ParameterizedType)containerType).getActualTypeArguments()[0];
    }
    
    @Override
    protected List<?> createNew(final int length, final Type elementType) {
        return new ArrayList<Object>(length);
    }
    
    @Override
    protected void forEachElement(final List<?> collection, final CheckedConsumer<Object, SerializationException> action) throws SerializationException {
        for (final Object el : collection) {
            action.accept(el);
        }
    }
    
    @Override
    protected void deserializeSingle(final int index, final List<?> collection, final Object deserialized) {
        collection.add(deserialized);
    }
    
    static {
        TYPE = new TypeToken<List<?>>() {};
    }
}
