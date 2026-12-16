// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.context;

import net.skinsrestorer.shadow.injector.exceptions.InjectorException;
import java.lang.reflect.ParameterizedType;
import java.util.Arrays;
import java.lang.annotation.Annotation;
import java.util.List;
import java.lang.reflect.Type;

public class ObjectIdentifier
{
    private final ResolutionType resolutionType;
    private final Type type;
    private final List<Annotation> annotations;
    
    public ObjectIdentifier(final ResolutionType resolutionType, final Type type, final Annotation... annotations) {
        this.resolutionType = resolutionType;
        this.type = type;
        this.annotations = Arrays.asList(annotations);
    }
    
    public ResolutionType getResolutionType() {
        return this.resolutionType;
    }
    
    public Type getType() {
        return this.type;
    }
    
    public Class<?> getTypeAsClass() {
        if (this.type instanceof Class) {
            return (Class)this.type;
        }
        if (!(this.type instanceof ParameterizedType)) {
            throw new InjectorException("Unknown Type '" + this.type + "' (" + this.type.getClass() + ") cannot be converted to Class");
        }
        final Type rawType = ((ParameterizedType)this.type).getRawType();
        if (rawType instanceof Class) {
            return (Class)rawType;
        }
        throw new InjectorException("Parameterized type '" + this.type + "' does not have a Class as its raw type");
    }
    
    public List<Annotation> getAnnotations() {
        return this.annotations;
    }
    
    @Override
    public String toString() {
        return "ObjId[type=" + this.type + ", annotations=" + this.annotations + "]";
    }
}
