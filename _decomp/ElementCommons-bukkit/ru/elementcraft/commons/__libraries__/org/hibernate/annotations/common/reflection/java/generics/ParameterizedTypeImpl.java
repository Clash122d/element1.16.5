// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.annotations.common.reflection.java.generics;

import java.util.StringJoiner;
import java.util.Arrays;
import java.util.Objects;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;

public class ParameterizedTypeImpl implements ParameterizedType
{
    private final Type[] substTypeArgs;
    private final Type rawType;
    private final Type ownerType;
    
    public ParameterizedTypeImpl(final Type rawType, final Type[] substTypeArgs, final Type ownerType) {
        this.substTypeArgs = substTypeArgs;
        this.rawType = rawType;
        this.ownerType = ownerType;
    }
    
    @Override
    public Type[] getActualTypeArguments() {
        return this.substTypeArgs;
    }
    
    @Override
    public Type getRawType() {
        return this.rawType;
    }
    
    @Override
    public Type getOwnerType() {
        return this.ownerType;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof ParameterizedType)) {
            return false;
        }
        final ParameterizedType other = (ParameterizedType)obj;
        return Objects.equals(this.getOwnerType(), other.getOwnerType()) && Objects.equals(this.getRawType(), other.getRawType()) && Arrays.equals(this.getActualTypeArguments(), other.getActualTypeArguments());
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.getActualTypeArguments()) ^ Objects.hashCode(this.getOwnerType()) ^ Objects.hashCode(this.getRawType());
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        if (this.ownerType != null) {
            sb.append(this.ownerType.getTypeName());
            sb.append("$");
            if (this.ownerType instanceof ParameterizedType) {
                sb.append(this.rawType.getTypeName().replace(((ParameterizedType)this.ownerType).getRawType().getTypeName(), (CharSequence)""));
            }
            else if (this.rawType instanceof Class) {
                sb.append(((Class)this.rawType).getSimpleName());
            }
            else {
                sb.append(this.rawType.getTypeName());
            }
        }
        else {
            sb.append(this.rawType.getTypeName());
        }
        if (this.substTypeArgs != null) {
            final StringJoiner sj = new StringJoiner(", ", "<", ">");
            sj.setEmptyValue("");
            for (final Type t : this.substTypeArgs) {
                sj.add(t.getTypeName());
            }
            sb.append(sj);
        }
        return sb.toString();
    }
}
