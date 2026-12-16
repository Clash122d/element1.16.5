// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import java.util.Map;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class AnnotationDescriptorImpl implements AnnotationDescriptor
{
    private final KotlinType annotationType;
    private final Map<Name, ConstantValue<?>> valueArguments;
    private final SourceElement source;
    
    public AnnotationDescriptorImpl(@NotNull final KotlinType annotationType, @NotNull final Map<Name, ConstantValue<?>> valueArguments, @NotNull final SourceElement source) {
        if (annotationType == null) {
            $$$reportNull$$$0(0);
        }
        if (valueArguments == null) {
            $$$reportNull$$$0(1);
        }
        if (source == null) {
            $$$reportNull$$$0(2);
        }
        this.annotationType = annotationType;
        this.valueArguments = valueArguments;
        this.source = source;
    }
    
    @NotNull
    @Override
    public KotlinType getType() {
        final KotlinType annotationType = this.annotationType;
        if (annotationType == null) {
            $$$reportNull$$$0(3);
        }
        return annotationType;
    }
    
    @Nullable
    @Override
    public FqName getFqName() {
        return DefaultImpls.getFqName(this);
    }
    
    @NotNull
    @Override
    public Map<Name, ConstantValue<?>> getAllValueArguments() {
        final Map<Name, ConstantValue<?>> valueArguments = this.valueArguments;
        if (valueArguments == null) {
            $$$reportNull$$$0(4);
        }
        return valueArguments;
    }
    
    @NotNull
    @Override
    public SourceElement getSource() {
        final SourceElement source = this.source;
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        return source;
    }
    
    @Override
    public String toString() {
        return DescriptorRenderer.FQ_NAMES_IN_TYPES.renderAnnotation(this, null);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 3,  4,  5 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "annotationType";
                break;
            }
            case 1: {
                args[0] = "valueArguments";
                break;
            }
            case 2: {
                args[0] = "source";
                break;
            }
            case 3:
            case 4:
            case 5: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/annotations/AnnotationDescriptorImpl";
                break;
            }
            case 3: {
                args[1] = "getType";
                break;
            }
            case 4: {
                args[1] = "getAllValueArguments";
                break;
            }
            case 5: {
                args[1] = "getSource";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 3:
            case 4:
            case 5: {
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 3,  4,  5 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 3,  4,  5 -> new IllegalStateException(format2);
        };
    }
}
