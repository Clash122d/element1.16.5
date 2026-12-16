// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping;

import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.NodeResolver;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.util.CheckedFunction;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Processor;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.meta.Constraint;
import java.util.List;
import java.lang.reflect.AnnotatedType;

final class AutoValue_FieldData<I, O> extends FieldData<I, O>
{
    private final String name;
    private final AnnotatedType resolvedType;
    private final List<Constraint<?>> constraints;
    private final List<Processor<?>> processors;
    private final Deserializer<I> deserializer;
    private final CheckedFunction<O, Object, Exception> serializer;
    private final NodeResolver nodeResolver;
    
    AutoValue_FieldData(final String name, final AnnotatedType resolvedType, final List<Constraint<?>> constraints, final List<Processor<?>> processors, final Deserializer<I> deserializer, final CheckedFunction<O, Object, Exception> serializer, final NodeResolver nodeResolver) {
        if (name == null) {
            throw new NullPointerException("Null name");
        }
        this.name = name;
        if (resolvedType == null) {
            throw new NullPointerException("Null resolvedType");
        }
        this.resolvedType = resolvedType;
        if (constraints == null) {
            throw new NullPointerException("Null constraints");
        }
        this.constraints = constraints;
        if (processors == null) {
            throw new NullPointerException("Null processors");
        }
        this.processors = processors;
        if (deserializer == null) {
            throw new NullPointerException("Null deserializer");
        }
        this.deserializer = deserializer;
        if (serializer == null) {
            throw new NullPointerException("Null serializer");
        }
        this.serializer = serializer;
        if (nodeResolver == null) {
            throw new NullPointerException("Null nodeResolver");
        }
        this.nodeResolver = nodeResolver;
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public AnnotatedType resolvedType() {
        return this.resolvedType;
    }
    
    @Override
    List<Constraint<?>> constraints() {
        return this.constraints;
    }
    
    @Override
    List<Processor<?>> processors() {
        return this.processors;
    }
    
    @Override
    Deserializer<I> deserializer() {
        return this.deserializer;
    }
    
    @Override
    CheckedFunction<O, Object, Exception> serializer() {
        return this.serializer;
    }
    
    @Override
    NodeResolver nodeResolver() {
        return this.nodeResolver;
    }
    
    @Override
    public String toString() {
        return "FieldData{name=" + this.name + ", resolvedType=" + this.resolvedType + ", constraints=" + this.constraints + ", processors=" + this.processors + ", deserializer=" + this.deserializer + ", serializer=" + this.serializer + ", nodeResolver=" + this.nodeResolver + "}";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (o instanceof FieldData) {
            final FieldData<?, ?> that = (FieldData<?, ?>)o;
            return this.name.equals(that.name()) && this.resolvedType.equals(that.resolvedType()) && this.constraints.equals(that.constraints()) && this.processors.equals(that.processors()) && this.deserializer.equals(that.deserializer()) && this.serializer.equals(that.serializer()) && this.nodeResolver.equals(that.nodeResolver());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int h$ = 1;
        h$ *= 1000003;
        h$ ^= this.name.hashCode();
        h$ *= 1000003;
        h$ ^= this.resolvedType.hashCode();
        h$ *= 1000003;
        h$ ^= this.constraints.hashCode();
        h$ *= 1000003;
        h$ ^= this.processors.hashCode();
        h$ *= 1000003;
        h$ ^= this.deserializer.hashCode();
        h$ *= 1000003;
        h$ ^= this.serializer.hashCode();
        h$ *= 1000003;
        h$ ^= this.nodeResolver.hashCode();
        return h$;
    }
}
