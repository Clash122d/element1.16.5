// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.util;

import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.EnumNamingStrategy;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.AnnotationIntrospector;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.cfg.MapperConfig;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.MapperFeature;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.introspect.AnnotatedClass;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.DeserializationConfig;
import java.util.HashMap;
import java.io.Serializable;

public class EnumResolver implements Serializable
{
    private static final long serialVersionUID = 1L;
    protected final Class<Enum<?>> _enumClass;
    protected final Enum<?>[] _enums;
    protected final HashMap<String, Enum<?>> _enumsById;
    protected final Enum<?> _defaultValue;
    protected final boolean _isIgnoreCase;
    protected final boolean _isFromIntValue;
    
    protected EnumResolver(final Class<Enum<?>> enumClass, final Enum<?>[] enums, final HashMap<String, Enum<?>> map, final Enum<?> defaultValue, final boolean isIgnoreCase, final boolean isFromIntValue) {
        this._enumClass = enumClass;
        this._enums = enums;
        this._enumsById = map;
        this._defaultValue = defaultValue;
        this._isIgnoreCase = isIgnoreCase;
        this._isFromIntValue = isFromIntValue;
    }
    
    public static EnumResolver constructFor(final DeserializationConfig config, final AnnotatedClass annotatedClass) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<?> enumCls0 = annotatedClass.getRawType();
        final Class<Enum<?>> enumCls2 = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final String[] names = ai.findEnumValues(config, annotatedClass, enumConstants, new String[enumConstants.length]);
        final String[][] allAliases = new String[names.length][];
        ai.findEnumAliases(config, annotatedClass, enumConstants, allAliases);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        for (int i = 0, len = enumConstants.length; i < len; ++i) {
            final Enum<?> enumValue = enumConstants[i];
            String name = names[i];
            if (name == null) {
                name = enumValue.name();
            }
            map.put(name, enumValue);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, enumValue);
                }
            }
        }
        return new EnumResolver(enumCls2, enumConstants, map, _enumDefault(ai, annotatedClass, enumConstants), isIgnoreCase, false);
    }
    
    @Deprecated
    public static EnumResolver constructFor(final DeserializationConfig config, final Class<?> enumCls0) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<Enum<?>> enumCls = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final String[] names = ai.findEnumValues(enumCls, enumConstants, new String[enumConstants.length]);
        final String[][] allAliases = new String[names.length][];
        ai.findEnumAliases(enumCls, enumConstants, allAliases);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        for (int i = 0, len = enumConstants.length; i < len; ++i) {
            final Enum<?> enumValue = enumConstants[i];
            String name = names[i];
            if (name == null) {
                name = enumValue.name();
            }
            map.put(name, enumValue);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, enumValue);
                }
            }
        }
        return new EnumResolver(enumCls, enumConstants, map, _enumDefault(ai, enumCls), isIgnoreCase, false);
    }
    
    public static EnumResolver constructUsingToString(final DeserializationConfig config, final AnnotatedClass annotatedClass) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<?> enumCls0 = annotatedClass.getRawType();
        final Class<Enum<?>> enumCls2 = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final String[] names = new String[enumConstants.length];
        final String[][] allAliases = new String[enumConstants.length][];
        if (ai != null) {
            ai.findEnumValues(config, annotatedClass, enumConstants, names);
            ai.findEnumAliases(config, annotatedClass, enumConstants, allAliases);
        }
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> enumValue = enumConstants[i];
            String name = names[i];
            if (name == null) {
                name = enumValue.toString();
            }
            map.put(name, enumValue);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, enumValue);
                }
            }
        }
        return new EnumResolver(enumCls2, enumConstants, map, _enumDefault(ai, annotatedClass, enumConstants), isIgnoreCase, false);
    }
    
    @Deprecated
    public static EnumResolver constructUsingToString(final DeserializationConfig config, final Class<?> enumCls0) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<Enum<?>> enumCls = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        final String[][] allAliases = new String[enumConstants.length][];
        if (ai != null) {
            ai.findEnumAliases(enumCls, enumConstants, allAliases);
        }
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> enumValue = enumConstants[i];
            map.put(enumValue.toString(), enumValue);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, enumValue);
                }
            }
        }
        return new EnumResolver(enumCls, enumConstants, map, _enumDefault(ai, enumCls), isIgnoreCase, false);
    }
    
    public static EnumResolver constructUsingIndex(final DeserializationConfig config, final AnnotatedClass annotatedClass) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<?> enumCls0 = annotatedClass.getRawType();
        final Class<Enum<?>> enumCls2 = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> enumValue = enumConstants[i];
            map.put(String.valueOf(i), enumValue);
        }
        return new EnumResolver(enumCls2, enumConstants, map, _enumDefault(ai, annotatedClass, enumConstants), isIgnoreCase, false);
    }
    
    @Deprecated
    public static EnumResolver constructUsingIndex(final DeserializationConfig config, final Class<Enum<?>> enumCls0) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<Enum<?>> enumCls = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> enumValue = enumConstants[i];
            map.put(String.valueOf(i), enumValue);
        }
        return new EnumResolver(enumCls, enumConstants, map, _enumDefault(ai, enumCls), isIgnoreCase, false);
    }
    
    @Deprecated
    public static EnumResolver constructUsingEnumNamingStrategy(final DeserializationConfig config, final Class<?> enumCls0, final EnumNamingStrategy enumNamingStrategy) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<Enum<?>> enumCls = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        final String[] names = new String[enumConstants.length];
        final String[][] allAliases = new String[enumConstants.length][];
        if (ai != null) {
            ai.findEnumValues(enumCls, enumConstants, names);
            ai.findEnumAliases(enumCls, enumConstants, allAliases);
        }
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> anEnum = enumConstants[i];
            String name = names[i];
            if (name == null) {
                name = enumNamingStrategy.convertEnumToExternalName(anEnum.name());
            }
            map.put(name, anEnum);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, anEnum);
                }
            }
        }
        return new EnumResolver(enumCls, enumConstants, map, _enumDefault(ai, enumCls), isIgnoreCase, false);
    }
    
    public static EnumResolver constructUsingEnumNamingStrategy(final DeserializationConfig config, final AnnotatedClass annotatedClass, final EnumNamingStrategy enumNamingStrategy) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<?> enumCls0 = annotatedClass.getRawType();
        final Class<Enum<?>> enumCls2 = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final String[] names = new String[enumConstants.length];
        final String[][] allAliases = new String[enumConstants.length][];
        if (ai != null) {
            ai.findEnumValues(config, annotatedClass, enumConstants, names);
            ai.findEnumAliases(config, annotatedClass, enumConstants, allAliases);
        }
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> anEnum = enumConstants[i];
            String name = names[i];
            if (name == null) {
                name = enumNamingStrategy.convertEnumToExternalName(anEnum.name());
            }
            map.put(name, anEnum);
            final String[] aliases = allAliases[i];
            if (aliases != null) {
                for (final String alias : aliases) {
                    map.putIfAbsent(alias, anEnum);
                }
            }
        }
        return new EnumResolver(enumCls2, enumConstants, map, _enumDefault(ai, annotatedClass, enumConstants), isIgnoreCase, false);
    }
    
    @Deprecated
    public static EnumResolver constructUsingMethod(final DeserializationConfig config, final Class<?> enumCls0, final AnnotatedMember accessor) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<Enum<?>> enumCls = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> en = enumConstants[i];
            try {
                final Object o = accessor.getValue(en);
                if (o == null) {
                    continue;
                }
                map.put(o.toString(), en);
            }
            catch (final Exception e) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + en + ": " + e.getMessage());
            }
        }
        return new EnumResolver(enumCls, enumConstants, map, _enumDefault(ai, enumCls), isIgnoreCase, _isIntType(accessor.getRawType()));
    }
    
    public static EnumResolver constructUsingMethod(final DeserializationConfig config, final AnnotatedClass annotatedClass, final AnnotatedMember accessor) {
        final AnnotationIntrospector ai = config.getAnnotationIntrospector();
        final boolean isIgnoreCase = config.isEnabled(MapperFeature.ACCEPT_CASE_INSENSITIVE_ENUMS);
        final Class<?> enumCls0 = annotatedClass.getRawType();
        final Class<Enum<?>> enumCls2 = _enumClass(enumCls0);
        final Enum<?>[] enumConstants = _enumConstants(enumCls0);
        final HashMap<String, Enum<?>> map = new HashMap<String, Enum<?>>();
        int i = enumConstants.length;
        while (--i >= 0) {
            final Enum<?> en = enumConstants[i];
            try {
                final Object o = accessor.getValue(en);
                if (o == null) {
                    continue;
                }
                map.put(o.toString(), en);
            }
            catch (final Exception e) {
                throw new IllegalArgumentException("Failed to access @JsonValue of Enum value " + en + ": " + e.getMessage());
            }
        }
        return new EnumResolver(enumCls2, enumConstants, map, _enumDefault(ai, annotatedClass, enumConstants), isIgnoreCase, _isIntType(accessor.getRawType()));
    }
    
    public CompactStringObjectMap constructLookup() {
        return CompactStringObjectMap.construct(this._enumsById);
    }
    
    protected static Class<Enum<?>> _enumClass(final Class<?> enumCls0) {
        return (Class<Enum<?>>)enumCls0;
    }
    
    protected static Enum<?>[] _enumConstants(final Class<?> enumCls) {
        final Enum<?>[] enumValues = _enumClass(enumCls).getEnumConstants();
        if (enumValues == null) {
            throw new IllegalArgumentException("No enum constants for class " + enumCls.getName());
        }
        return enumValues;
    }
    
    protected static Enum<?> _enumDefault(final AnnotationIntrospector intr, final AnnotatedClass annotatedClass, final Enum<?>[] enums) {
        return (intr != null) ? intr.findDefaultEnumValue(annotatedClass, enums) : null;
    }
    
    @Deprecated
    protected static Enum<?> _enumDefault(final AnnotationIntrospector intr, final Class<?> enumCls) {
        return (intr != null) ? intr.findDefaultEnumValue(_enumClass(enumCls)) : null;
    }
    
    protected static boolean _isIntType(Class<?> erasedType) {
        if (erasedType.isPrimitive()) {
            erasedType = ClassUtil.wrapperType(erasedType);
        }
        return erasedType == Long.class || erasedType == Integer.class || erasedType == Short.class || erasedType == Byte.class;
    }
    
    public Enum<?> findEnum(final String key) {
        final Enum<?> en = this._enumsById.get(key);
        if (en == null && this._isIgnoreCase) {
            return this._findEnumCaseInsensitive(key);
        }
        return en;
    }
    
    protected Enum<?> _findEnumCaseInsensitive(final String key) {
        for (final Map.Entry<String, Enum<?>> entry : this._enumsById.entrySet()) {
            if (key.equalsIgnoreCase(entry.getKey())) {
                return entry.getValue();
            }
        }
        return null;
    }
    
    public Enum<?> getEnum(final int index) {
        if (index < 0 || index >= this._enums.length) {
            return null;
        }
        return this._enums[index];
    }
    
    public Enum<?> getDefaultValue() {
        return this._defaultValue;
    }
    
    public Enum<?>[] getRawEnums() {
        return this._enums;
    }
    
    public List<Enum<?>> getEnums() {
        final ArrayList<Enum<?>> enums = new ArrayList<Enum<?>>(this._enums.length);
        for (final Enum<?> e : this._enums) {
            enums.add(e);
        }
        return enums;
    }
    
    public Collection<String> getEnumIds() {
        return this._enumsById.keySet();
    }
    
    public Class<Enum<?>> getEnumClass() {
        return this._enumClass;
    }
    
    public int lastValidIndex() {
        return this._enums.length - 1;
    }
    
    public boolean isFromIntValue() {
        return this._isFromIntValue;
    }
}
