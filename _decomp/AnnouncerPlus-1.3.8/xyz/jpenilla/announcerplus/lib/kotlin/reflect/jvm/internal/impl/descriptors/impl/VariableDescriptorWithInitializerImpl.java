// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;

public abstract class VariableDescriptorWithInitializerImpl extends VariableDescriptorImpl
{
    private final boolean isVar;
    protected NullableLazyValue<ConstantValue<?>> compileTimeInitializer;
    protected Function0<NullableLazyValue<ConstantValue<?>>> compileTimeInitializerFactory;
    
    public VariableDescriptorWithInitializerImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Annotations annotations, @NotNull final Name name, @Nullable final KotlinType outType, final boolean isVar, @NotNull final SourceElement source) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (annotations == null) {
            $$$reportNull$$$0(1);
        }
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        if (source == null) {
            $$$reportNull$$$0(3);
        }
        super(containingDeclaration, annotations, name, outType, source);
        this.isVar = isVar;
    }
    
    @Override
    public boolean isVar() {
        return this.isVar;
    }
    
    @Nullable
    @Override
    public ConstantValue<?> getCompileTimeInitializer() {
        if (this.compileTimeInitializer != null) {
            return this.compileTimeInitializer.invoke();
        }
        return null;
    }
    
    public void setCompileTimeInitializerFactory(@NotNull final Function0<NullableLazyValue<ConstantValue<?>>> compileTimeInitializerFactory) {
        if (compileTimeInitializerFactory == null) {
            $$$reportNull$$$0(4);
        }
        assert !this.isVar() : "Constant value for variable initializer should be recorded only for final variables: " + this.getName();
        this.setCompileTimeInitializer(null, compileTimeInitializerFactory);
    }
    
    public void setCompileTimeInitializer(@Nullable final NullableLazyValue<ConstantValue<?>> compileTimeInitializer, @NotNull final Function0<NullableLazyValue<ConstantValue<?>>> compileTimeInitializerFactory) {
        if (compileTimeInitializerFactory == null) {
            $$$reportNull$$$0(5);
        }
        assert !this.isVar() : "Constant value for variable initializer should be recorded only for final variables: " + this.getName();
        this.compileTimeInitializerFactory = compileTimeInitializerFactory;
        this.compileTimeInitializer = ((compileTimeInitializer != null) ? compileTimeInitializer : compileTimeInitializerFactory.invoke());
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        final Object[] args = new Object[3];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1: {
                args[0] = "annotations";
                break;
            }
            case 2: {
                args[0] = "name";
                break;
            }
            case 3: {
                args[0] = "source";
                break;
            }
            case 4:
            case 5: {
                args[0] = "compileTimeInitializerFactory";
                break;
            }
        }
        args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/VariableDescriptorWithInitializerImpl";
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 4: {
                args[2] = "setCompileTimeInitializerFactory";
                break;
            }
            case 5: {
                args[2] = "setCompileTimeInitializer";
                break;
            }
        }
        throw new IllegalArgumentException(String.format(format, args));
    }
}
