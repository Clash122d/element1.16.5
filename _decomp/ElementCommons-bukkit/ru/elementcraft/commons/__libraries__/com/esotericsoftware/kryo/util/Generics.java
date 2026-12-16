// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import java.util.ArrayList;
import java.lang.reflect.TypeVariable;

public interface Generics
{
    GenericsHierarchy buildHierarchy(final Class p0);
    
    void pushGenericType(final GenericType p0);
    
    void popGenericType();
    
    GenericType[] nextGenericTypes();
    
    Class nextGenericClass();
    
    int pushTypeVariables(final GenericsHierarchy p0, final GenericType[] p1);
    
    void popTypeVariables(final int p0);
    
    Class resolveTypeVariable(final TypeVariable p0);
    
    int getGenericTypesSize();
    
    public static class GenericsHierarchy
    {
        static final GenericsHierarchy EMPTY;
        final int total;
        final int rootTotal;
        final int[] counts;
        final TypeVariable[] parameters;
        
        public GenericsHierarchy(final Class type) {
            final IntArray counts = new IntArray();
            final ArrayList<TypeVariable> parameters = new ArrayList<TypeVariable>();
            int total = 0;
            Class current = type;
            do {
                final TypeVariable[] params = current.getTypeParameters();
                for (int i = 0, n = params.length; i < n; ++i) {
                    TypeVariable param = params[i];
                    parameters.add(param);
                    counts.add(1);
                    Class currentSuper = current;
                    while (true) {
                        final Type genericSuper = currentSuper.getGenericSuperclass();
                        currentSuper = currentSuper.getSuperclass();
                        if (!(genericSuper instanceof ParameterizedType)) {
                            break;
                        }
                        final TypeVariable[] superParams = currentSuper.getTypeParameters();
                        final Type[] superArgs = ((ParameterizedType)genericSuper).getActualTypeArguments();
                        for (int ii = 0, nn = superArgs.length; ii < nn; ++ii) {
                            final Type superArg = superArgs[ii];
                            if (superArg == param) {
                                param = superParams[ii];
                                parameters.add(param);
                                counts.incr(counts.size - 1, 1);
                            }
                        }
                    }
                    total += counts.peek();
                }
                current = current.getSuperclass();
            } while (current != null);
            this.total = total;
            this.rootTotal = type.getTypeParameters().length;
            this.counts = counts.toArray();
            this.parameters = parameters.toArray(new TypeVariable[parameters.size()]);
        }
        
        GenericsHierarchy(final int total, final int rootTotal, final int[] counts, final TypeVariable[] parameters) {
            this.total = total;
            this.rootTotal = rootTotal;
            this.counts = counts;
            this.parameters = parameters;
        }
        
        @Override
        public String toString() {
            final StringBuilder buffer = new StringBuilder();
            buffer.append("[");
            final int[] counts = this.counts;
            final TypeVariable[] parameters = this.parameters;
            int i = 0;
            int p = 0;
            for (int n = counts.length; i < n; ++i) {
                final int count = counts[i];
                for (int nn = p + count; p < nn; ++p) {
                    if (buffer.length() > 1) {
                        buffer.append(", ");
                    }
                    final GenericDeclaration declaration = parameters[p].getGenericDeclaration();
                    if (declaration instanceof Class) {
                        buffer.append(((Class)declaration).getSimpleName());
                    }
                    else {
                        buffer.append(declaration);
                    }
                    buffer.append('<');
                    buffer.append(parameters[p].getName());
                    buffer.append('>');
                }
            }
            buffer.append("]");
            return buffer.toString();
        }
        
        static {
            EMPTY = new GenericsHierarchy(0, 0, new int[0], new TypeVariable[0]);
        }
    }
    
    public static class GenericType
    {
        Type type;
        GenericType[] arguments;
        
        public GenericType(final Class fromClass, final Class toClass, final Type context) {
            this.initialize(fromClass, toClass, context);
        }
        
        private void initialize(final Class fromClass, final Class toClass, Type context) {
            if (context instanceof ParameterizedType) {
                final ParameterizedType paramType = (ParameterizedType)context;
                final Class rawType = (Class)paramType.getRawType();
                this.type = rawType;
                final Type[] actualArgs = paramType.getActualTypeArguments();
                final int n = actualArgs.length;
                this.arguments = new GenericType[n];
                for (int i = 0; i < n; ++i) {
                    this.arguments[i] = new GenericType(fromClass, toClass, actualArgs[i]);
                }
            }
            else if (context instanceof GenericArrayType) {
                int dimensions = 1;
                while (true) {
                    context = ((GenericArrayType)context).getGenericComponentType();
                    if (!(context instanceof GenericArrayType)) {
                        break;
                    }
                    ++dimensions;
                }
                this.initialize(fromClass, toClass, context);
                final Type componentType = GenericsUtil.resolveType(fromClass, toClass, context);
                if (componentType instanceof Class) {
                    if (dimensions == 1) {
                        this.type = Array.newInstance((Class<?>)componentType, 0).getClass();
                    }
                    else {
                        this.type = Array.newInstance((Class<?>)componentType, new int[dimensions]).getClass();
                    }
                }
            }
            else {
                this.type = GenericsUtil.resolveType(fromClass, toClass, context);
            }
        }
        
        public Class resolve(final Generics generics) {
            if (this.type instanceof Class) {
                return (Class)this.type;
            }
            return generics.resolveTypeVariable((TypeVariable)this.type);
        }
        
        public Type getType() {
            return this.type;
        }
        
        public GenericType[] getTypeParameters() {
            return this.arguments;
        }
        
        @Override
        public String toString() {
            final StringBuilder buffer = new StringBuilder(32);
            boolean array = false;
            if (this.type instanceof Class) {
                final Class c = (Class)this.type;
                array = c.isArray();
                buffer.append((array ? Util.getElementClass(c) : c).getSimpleName());
                if (this.arguments != null) {
                    buffer.append('<');
                    for (int i = 0, n = this.arguments.length; i < n; ++i) {
                        if (i > 0) {
                            buffer.append(", ");
                        }
                        buffer.append(this.arguments[i].toString());
                    }
                    buffer.append('>');
                }
            }
            else {
                buffer.append(this.type.toString());
            }
            if (array) {
                for (int j = 0, n2 = Util.getDimensionCount((Class)this.type); j < n2; ++j) {
                    buffer.append("[]");
                }
            }
            return buffer.toString();
        }
    }
}
