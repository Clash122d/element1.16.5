// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.liveobject.misc;

import ru.elementcraft.commons.__libraries__.org.redisson.cache.LRUCacheMap;
import ru.elementcraft.commons.__libraries__.org.redisson.api.annotation.RId;
import java.util.List;
import java.util.Collection;
import java.util.Collections;
import java.lang.reflect.Field;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatcher;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.matcher.ElementMatchers;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldDescription;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.field.FieldList;
import java.lang.annotation.Annotation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.type.TypeDescription;
import java.util.Map;

public class Introspectior
{
    private static final Map<Class<?>, String> ID_FIELD_NAME_CACHE;
    
    public static TypeDescription.ForLoadedType getTypeDescription(final Class<?> c) {
        return new TypeDescription.ForLoadedType(c);
    }
    
    public static FieldList<FieldDescription.InDefinedShape> getFieldsWithAnnotation(final Class<?> c, final Class<? extends Annotation> a) {
        return getAllFields(c).filter(ElementMatchers.isAnnotatedWith(a));
    }
    
    public static FieldList<FieldDescription.InDefinedShape> getAllFields(final Class<?> cls) {
        final List<Field> fields = new ArrayList<Field>();
        for (Class<?> c = cls; c != null; c = c.getSuperclass()) {
            Collections.addAll(fields, c.getDeclaredFields());
        }
        return new FieldList.ForLoadedFields(fields);
    }
    
    public static String getREntityIdFieldName(final Class<?> cls) {
        String name = Introspectior.ID_FIELD_NAME_CACHE.get(cls);
        if (name == null) {
            name = getFieldsWithAnnotation(cls, RId.class).getOnly().getName();
            Introspectior.ID_FIELD_NAME_CACHE.put(cls, name);
        }
        return name;
    }
    
    static {
        ID_FIELD_NAME_CACHE = new LRUCacheMap<Class<?>, String>(500, 0L, 0L);
    }
}
