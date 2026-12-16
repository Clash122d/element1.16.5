// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.util;

import java.lang.reflect.TypeVariable;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.com.esotericsoftware.kryo.Kryo;

public final class DefaultGenerics implements Generics
{
    private final Kryo kryo;
    private int genericTypesSize;
    private GenericType[] genericTypes;
    private int[] depths;
    private int argumentsSize;
    private Type[] arguments;
    
    public DefaultGenerics(final Kryo kryo) {
        this.genericTypes = new GenericType[16];
        this.depths = new int[16];
        this.arguments = new Type[16];
        this.kryo = kryo;
    }
    
    @Override
    public GenericsHierarchy buildHierarchy(final Class type) {
        return new GenericsHierarchy(type);
    }
    
    @Override
    public void pushGenericType(final GenericType fieldType) {
        final int size = this.genericTypesSize;
        if (size + 1 == this.genericTypes.length) {
            final GenericType[] genericTypesNew = new GenericType[this.genericTypes.length << 1];
            System.arraycopy(this.genericTypes, 0, genericTypesNew, 0, size);
            this.genericTypes = genericTypesNew;
            final int[] depthsNew = new int[this.depths.length << 1];
            System.arraycopy(this.depths, 0, depthsNew, 0, size);
            this.depths = depthsNew;
        }
        this.genericTypesSize = size + 1;
        this.genericTypes[size] = fieldType;
        this.depths[size] = this.kryo.getDepth();
    }
    
    @Override
    public void popGenericType() {
        int size = this.genericTypesSize;
        if (size == 0) {
            return;
        }
        --size;
        if (this.depths[size] < this.kryo.getDepth()) {
            return;
        }
        this.genericTypes[size] = null;
        this.genericTypesSize = size;
    }
    
    @Override
    public GenericType[] nextGenericTypes() {
        int index = this.genericTypesSize;
        if (index > 0) {
            --index;
            final GenericType genericType = this.genericTypes[index];
            if (genericType.arguments == null) {
                return null;
            }
            if (this.depths[index] == this.kryo.getDepth() - 1) {
                this.pushGenericType(genericType.arguments[genericType.arguments.length - 1]);
                return genericType.arguments;
            }
        }
        return null;
    }
    
    @Override
    public Class nextGenericClass() {
        final GenericType[] arguments = this.nextGenericTypes();
        if (arguments == null) {
            return null;
        }
        return arguments[0].resolve(this);
    }
    
    @Override
    public int pushTypeVariables(final GenericsHierarchy hierarchy, final GenericType[] args) {
        if (hierarchy.total == 0 || hierarchy.rootTotal > args.length || args.length > hierarchy.counts.length) {
            return 0;
        }
        final int startSize = this.argumentsSize;
        final int sizeNeeded = startSize + hierarchy.total;
        if (sizeNeeded > this.arguments.length) {
            final Type[] newArray = new Type[Math.max(sizeNeeded, this.arguments.length << 1)];
            System.arraycopy(this.arguments, 0, newArray, 0, startSize);
            this.arguments = newArray;
        }
        final int[] counts = hierarchy.counts;
        final TypeVariable[] params = hierarchy.parameters;
        int i = 0;
        int p = 0;
        for (int n = args.length; i < n; ++i) {
            final GenericType arg = args[i];
            final Class resolved = arg.resolve(this);
            if (resolved != null) {
                final int count = counts[i];
                if (arg == null) {
                    p += count;
                }
                else {
                    for (int nn = p + count; p < nn; ++p) {
                        this.arguments[this.argumentsSize] = params[p];
                        this.arguments[this.argumentsSize + 1] = resolved;
                        this.argumentsSize += 2;
                    }
                }
            }
        }
        return this.argumentsSize - startSize;
    }
    
    @Override
    public void popTypeVariables(final int count) {
        final int n = this.argumentsSize;
        int i = n - count;
        this.argumentsSize = i;
        while (i < n) {
            this.arguments[i++] = null;
        }
    }
    
    @Override
    public Class resolveTypeVariable(final TypeVariable typeVariable) {
        for (int i = this.argumentsSize - 2; i >= 0; i -= 2) {
            final Type arg = this.arguments[i];
            if (arg == typeVariable || arg.equals(typeVariable)) {
                return (Class)this.arguments[i + 1];
            }
        }
        return null;
    }
    
    @Override
    public int getGenericTypesSize() {
        return this.genericTypesSize;
    }
    
    @Override
    public String toString() {
        final StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < this.argumentsSize; i += 2) {
            if (i != 0) {
                buffer.append(", ");
            }
            buffer.append(((TypeVariable)this.arguments[i]).getName());
            buffer.append("=");
            buffer.append(((Class)this.arguments[i + 1]).getSimpleName());
        }
        return buffer.toString();
    }
}
