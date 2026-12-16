// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.spi.TypeConverterBinding;
import com.sekwah.advancedportals.shadowed.inject.internal.util.SourceProvider;
import java.lang.reflect.Type;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import com.sekwah.advancedportals.shadowed.inject.matcher.AbstractMatcher;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matcher;
import com.sekwah.advancedportals.shadowed.inject.matcher.Matchers;
import com.sekwah.advancedportals.shadowed.inject.TypeLiteral;
import com.sekwah.advancedportals.shadowed.inject.spi.TypeConverter;

final class TypeConverterBindingProcessor extends AbstractProcessor
{
    TypeConverterBindingProcessor(final Errors errors) {
        super(errors);
    }
    
    static void prepareBuiltInConverters(final InjectorImpl injector) {
        convertToPrimitiveType(injector, Integer.TYPE, Integer.class);
        convertToPrimitiveType(injector, Long.TYPE, Long.class);
        convertToPrimitiveType(injector, Boolean.TYPE, Boolean.class);
        convertToPrimitiveType(injector, Byte.TYPE, Byte.class);
        convertToPrimitiveType(injector, Short.TYPE, Short.class);
        convertToPrimitiveType(injector, Float.TYPE, Float.class);
        convertToPrimitiveType(injector, Double.TYPE, Double.class);
        convertToClass(injector, Character.class, new TypeConverter() {
            @Override
            public Object convert(String value, final TypeLiteral<?> toType) {
                value = value.trim();
                if (value.length() != 1) {
                    throw new RuntimeException("Length != 1.");
                }
                return value.charAt(0);
            }
            
            @Override
            public String toString() {
                return "TypeConverter<Character>";
            }
        });
        convertToClasses(injector, Matchers.subclassesOf(Enum.class), new TypeConverter() {
            @Override
            public Object convert(final String value, final TypeLiteral<?> toType) {
                return Enum.valueOf(toType.getRawType(), value);
            }
            
            @Override
            public String toString() {
                return "TypeConverter<E extends Enum<E>>";
            }
        });
        internalConvertToTypes(injector, new AbstractMatcher<TypeLiteral<?>>() {
            @Override
            public boolean matches(final TypeLiteral<?> typeLiteral) {
                return typeLiteral.getRawType() == Class.class;
            }
            
            @Override
            public String toString() {
                return "Class<?>";
            }
        }, new TypeConverter() {
            @Override
            public Object convert(final String value, final TypeLiteral<?> toType) {
                try {
                    return Class.forName(value);
                }
                catch (final ClassNotFoundException e) {
                    throw new RuntimeException(e.getMessage());
                }
            }
            
            @Override
            public String toString() {
                return "TypeConverter<Class<?>>";
            }
        });
    }
    
    private static <T> void convertToPrimitiveType(final InjectorImpl injector, final Class<T> primitiveType, final Class<T> wrapperType) {
        try {
            final String original = "parse";
            final String value = String.valueOf(capitalize(primitiveType.getName()));
            final Method parser = wrapperType.getMethod((value.length() != 0) ? original.concat(value) : new String(original), String.class);
            final TypeConverter typeConverter = new TypeConverter() {
                @Override
                public Object convert(final String value, final TypeLiteral<?> toType) {
                    try {
                        return parser.invoke(null, value);
                    }
                    catch (final IllegalAccessException e) {
                        throw new AssertionError((Object)e);
                    }
                    catch (final InvocationTargetException e2) {
                        throw new RuntimeException(e2.getTargetException().getMessage());
                    }
                }
                
                @Override
                public String toString() {
                    final String simpleName = wrapperType.getSimpleName();
                    return new StringBuilder(15 + String.valueOf(simpleName).length()).append("TypeConverter<").append(simpleName).append(">").toString();
                }
            };
            convertToClass(injector, wrapperType, typeConverter);
        }
        catch (final NoSuchMethodException e) {
            throw new AssertionError((Object)e);
        }
    }
    
    private static <T> void convertToClass(final InjectorImpl injector, final Class<T> type, final TypeConverter converter) {
        convertToClasses(injector, Matchers.identicalTo(type), converter);
    }
    
    private static void convertToClasses(final InjectorImpl injector, final Matcher<? super Class<?>> typeMatcher, final TypeConverter converter) {
        internalConvertToTypes(injector, new AbstractMatcher<TypeLiteral<?>>() {
            @Override
            public boolean matches(final TypeLiteral<?> typeLiteral) {
                final Type type = typeLiteral.getType();
                if (!(type instanceof Class)) {
                    return false;
                }
                final Class<?> clazz = (Class<?>)type;
                return typeMatcher.matches(clazz);
            }
            
            @Override
            public String toString() {
                return typeMatcher.toString();
            }
        }, converter);
    }
    
    private static void internalConvertToTypes(final InjectorImpl injector, final Matcher<? super TypeLiteral<?>> typeMatcher, final TypeConverter converter) {
        injector.getBindingData().addConverter(new TypeConverterBinding(SourceProvider.UNKNOWN_SOURCE, typeMatcher, converter));
    }
    
    @Override
    public Boolean visit(final TypeConverterBinding command) {
        this.injector.getBindingData().addConverter(new TypeConverterBinding(command.getSource(), command.getTypeMatcher(), command.getTypeConverter()));
        return true;
    }
    
    private static String capitalize(final String s) {
        if (s.length() == 0) {
            return s;
        }
        final char first = s.charAt(0);
        final char capitalized = Character.toUpperCase(first);
        String string;
        if (first == capitalized) {
            string = s;
        }
        else {
            final String substring = s.substring(1);
            string = new StringBuilder(1 + String.valueOf(substring).length()).append(capitalized).append(substring).toString();
        }
        return string;
    }
}
