// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.type;

import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.ResolvedType;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.databind.JavaType;

public class IterationType extends SimpleType
{
    private static final long serialVersionUID = 1L;
    protected final JavaType _iteratedType;
    
    protected IterationType(final Class<?> cls, final TypeBindings bindings, final JavaType superClass, final JavaType[] superInts, final JavaType iteratedType, final Object valueHandler, final Object typeHandler, final boolean asStatic) {
        super(cls, bindings, superClass, superInts, Objects.hashCode(iteratedType), valueHandler, typeHandler, asStatic);
        this._iteratedType = iteratedType;
    }
    
    protected IterationType(final TypeBase base, final JavaType iteratedType) {
        super(base);
        this._iteratedType = iteratedType;
    }
    
    public static IterationType upgradeFrom(final JavaType baseType, final JavaType iteratedType) {
        Objects.requireNonNull(iteratedType);
        if (baseType instanceof TypeBase) {
            return new IterationType((TypeBase)baseType, iteratedType);
        }
        throw new IllegalArgumentException("Cannot upgrade from an instance of " + baseType.getClass());
    }
    
    public static IterationType construct(final Class<?> cls, final TypeBindings bindings, final JavaType superClass, final JavaType[] superInts, final JavaType iteratedType) {
        return new IterationType(cls, bindings, superClass, superInts, iteratedType, null, null, false);
    }
    
    @Override
    public JavaType withContentType(final JavaType contentType) {
        if (this._iteratedType == contentType) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, contentType, this._valueHandler, this._typeHandler, this._asStatic);
    }
    
    @Override
    public IterationType withTypeHandler(final Object h) {
        if (h == this._typeHandler) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, this._iteratedType, this._valueHandler, h, this._asStatic);
    }
    
    @Override
    public IterationType withContentTypeHandler(final Object h) {
        if (h == this._iteratedType.getTypeHandler()) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, this._iteratedType.withTypeHandler(h), this._valueHandler, this._typeHandler, this._asStatic);
    }
    
    @Override
    public IterationType withValueHandler(final Object h) {
        if (h == this._valueHandler) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, this._iteratedType, h, this._typeHandler, this._asStatic);
    }
    
    @Override
    public IterationType withContentValueHandler(final Object h) {
        if (h == this._iteratedType.getValueHandler()) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, this._iteratedType.withValueHandler(h), this._valueHandler, this._typeHandler, this._asStatic);
    }
    
    @Override
    public IterationType withStaticTyping() {
        if (this._asStatic) {
            return this;
        }
        return new IterationType(this._class, this._bindings, this._superClass, this._superInterfaces, this._iteratedType.withStaticTyping(), this._valueHandler, this._typeHandler, true);
    }
    
    @Override
    public JavaType refine(final Class<?> rawType, final TypeBindings bindings, final JavaType superClass, final JavaType[] superInterfaces) {
        return new IterationType(rawType, this._bindings, superClass, superInterfaces, this._iteratedType, this._valueHandler, this._typeHandler, this._asStatic);
    }
    
    @Override
    protected String buildCanonicalName() {
        final StringBuilder sb = new StringBuilder();
        sb.append(this._class.getName());
        if (this._iteratedType != null && this._hasNTypeParameters(1)) {
            sb.append('<');
            sb.append(this._iteratedType.toCanonical());
            sb.append('>');
        }
        return sb.toString();
    }
    
    @Override
    public JavaType getContentType() {
        return this._iteratedType;
    }
    
    @Override
    public boolean hasContentType() {
        return true;
    }
    
    @Override
    public boolean isIterationType() {
        return true;
    }
    
    @Override
    public StringBuilder getErasedSignature(final StringBuilder sb) {
        return TypeBase._classSignature(this._class, sb, true);
    }
    
    @Override
    public StringBuilder getGenericSignature(StringBuilder sb) {
        TypeBase._classSignature(this._class, sb, false);
        sb.append('<');
        sb = this._iteratedType.getGenericSignature(sb);
        sb.append(">;");
        return sb;
    }
}
