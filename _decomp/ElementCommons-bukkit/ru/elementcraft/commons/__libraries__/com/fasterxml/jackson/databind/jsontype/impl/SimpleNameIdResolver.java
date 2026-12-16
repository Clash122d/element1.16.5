// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.impl;

import java.util.TreeSet;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DatabindContext;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.BeanDescription;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonTypeInfo;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.jsontype.NamedType;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import java.io.Serializable;

public class SimpleNameIdResolver extends TypeIdResolverBase implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected final MapperConfig<?> _config;
    protected final ConcurrentHashMap<String, String> _typeToId;
    protected final Map<String, JavaType> _idToType;
    protected final boolean _caseInsensitive;
    
    protected SimpleNameIdResolver(final MapperConfig<?> config, final JavaType baseType, final ConcurrentHashMap<String, String> typeToId, final HashMap<String, JavaType> idToType) {
        super(baseType, config.getTypeFactory());
        this._config = config;
        this._typeToId = typeToId;
        this._idToType = idToType;
        this._caseInsensitive = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
    }
    
    public static SimpleNameIdResolver construct(final MapperConfig<?> config, final JavaType baseType, final Collection<NamedType> subtypes, final boolean forSer, final boolean forDeser) {
        if (forSer == forDeser) {
            throw new IllegalArgumentException();
        }
        ConcurrentHashMap<String, String> typeToId;
        HashMap<String, JavaType> idToType;
        if (forSer) {
            typeToId = new ConcurrentHashMap<String, String>();
            idToType = null;
        }
        else {
            idToType = new HashMap<String, JavaType>();
            typeToId = new ConcurrentHashMap<String, String>(4);
        }
        final boolean caseInsensitive = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_VALUES);
        if (subtypes != null) {
            for (final NamedType t : subtypes) {
                final Class<?> cls = t.getType();
                String id = t.hasName() ? t.getName() : _defaultTypeId(cls);
                if (forSer) {
                    typeToId.put(cls.getName(), id);
                }
                if (forDeser) {
                    if (caseInsensitive) {
                        id = id.toLowerCase();
                    }
                    final JavaType prev = idToType.get(id);
                    if (prev != null && cls.isAssignableFrom(prev.getRawClass())) {
                        continue;
                    }
                    idToType.put(id, config.constructType(cls));
                }
            }
        }
        return new SimpleNameIdResolver(config, baseType, typeToId, idToType);
    }
    
    @Override
    public JsonTypeInfo.Id getMechanism() {
        return JsonTypeInfo.Id.SIMPLE_NAME;
    }
    
    @Override
    public String idFromValue(final Object value) {
        return this.idFromClass(value.getClass());
    }
    
    protected String idFromClass(Class<?> clazz) {
        if (clazz == null) {
            return null;
        }
        clazz = this._resolveToParentAsNecessary(clazz);
        final String key = clazz.getName();
        String name = this._typeToId.get(key);
        if (name == null) {
            final Class<?> cls = this._typeFactory.constructType(clazz).getRawClass();
            if (this._config.isAnnotationProcessingEnabled()) {
                final BeanDescription beanDesc = this._config.introspectClassAnnotations(cls);
                name = this._config.getAnnotationIntrospector().findTypeName(beanDesc.getClassInfo());
            }
            if (name == null) {
                name = _defaultTypeId(cls);
            }
            this._typeToId.put(key, name);
        }
        return name;
    }
    
    @Override
    public String idFromValueAndType(final Object value, final Class<?> type) {
        if (value == null) {
            return this.idFromClass(type);
        }
        return this.idFromValue(value);
    }
    
    @Override
    public JavaType typeFromId(final DatabindContext context, final String id) {
        return this._typeFromId(id);
    }
    
    protected JavaType _typeFromId(String id) {
        if (this._caseInsensitive) {
            id = id.toLowerCase();
        }
        return this._idToType.get(id);
    }
    
    @Override
    public String getDescForKnownTypeIds() {
        final TreeSet<String> ids = new TreeSet<String>();
        for (final Map.Entry<String, JavaType> entry : this._idToType.entrySet()) {
            if (entry.getValue().isConcrete()) {
                ids.add(entry.getKey());
            }
        }
        return ids.toString();
    }
    
    @Override
    public String toString() {
        return String.format("[%s; id-to-type=%s]", this.getClass().getName(), this._idToType);
    }
    
    protected static String _defaultTypeId(final Class<?> cls) {
        final String n = cls.getName();
        final int ix = Math.max(n.lastIndexOf(46), n.lastIndexOf(36));
        return (ix < 0) ? n : n.substring(ix + 1);
    }
}
