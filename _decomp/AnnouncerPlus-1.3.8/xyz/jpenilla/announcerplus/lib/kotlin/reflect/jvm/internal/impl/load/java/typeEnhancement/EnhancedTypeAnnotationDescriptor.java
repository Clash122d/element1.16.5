// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;

final class EnhancedTypeAnnotationDescriptor implements AnnotationDescriptor
{
    @NotNull
    public static final EnhancedTypeAnnotationDescriptor INSTANCE;
    
    private EnhancedTypeAnnotationDescriptor() {
    }
    
    private final Void throwError() {
        throw new IllegalStateException("No methods should be called on this descriptor. Only its presence matters".toString());
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        this.throwError();
        throw null;
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        this.throwError();
        throw null;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        this.throwError();
        throw null;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "[EnhancedType]";
    }
    
    @Nullable
    @Override
    public FqName getFqName() {
        return DefaultImpls.getFqName(this);
    }
    
    static {
        INSTANCE = new EnhancedTypeAnnotationDescriptor();
    }
}
