// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.InnerClassesScopeWrapper;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public abstract class AbstractClassDescriptor extends ModuleAwareClassDescriptor
{
    private final Name name;
    protected final NotNullLazyValue<SimpleType> defaultType;
    private final NotNullLazyValue<MemberScope> unsubstitutedInnerClassesScope;
    private final NotNullLazyValue<ReceiverParameterDescriptor> thisAsReceiverParameter;
    
    public AbstractClassDescriptor(@NotNull final StorageManager storageManager, @NotNull final Name name) {
        if (storageManager == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        this.name = name;
        this.defaultType = storageManager.createLazyValue((Function0<? extends SimpleType>)new Function0<SimpleType>() {
            @Override
            public SimpleType invoke() {
                return TypeUtils.makeUnsubstitutedType(AbstractClassDescriptor.this, AbstractClassDescriptor.this.getUnsubstitutedMemberScope(), new Function1<KotlinTypeRefiner, SimpleType>() {
                    @Override
                    public SimpleType invoke(final KotlinTypeRefiner kotlinTypeRefiner) {
                        final ClassifierDescriptor descriptor = kotlinTypeRefiner.refineDescriptor(AbstractClassDescriptor.this);
                        if (descriptor == null) {
                            return AbstractClassDescriptor.this.defaultType.invoke();
                        }
                        if (descriptor instanceof TypeAliasDescriptor) {
                            return KotlinTypeFactory.computeExpandedType((TypeAliasDescriptor)descriptor, TypeUtils.getDefaultTypeProjections(descriptor.getTypeConstructor().getParameters()));
                        }
                        if (descriptor instanceof ModuleAwareClassDescriptor) {
                            final TypeConstructor refinedConstructor = descriptor.getTypeConstructor().refine(kotlinTypeRefiner);
                            return TypeUtils.makeUnsubstitutedType(refinedConstructor, ((ModuleAwareClassDescriptor)descriptor).getUnsubstitutedMemberScope(kotlinTypeRefiner), this);
                        }
                        return descriptor.getDefaultType();
                    }
                });
            }
        });
        this.unsubstitutedInnerClassesScope = storageManager.createLazyValue((Function0<? extends MemberScope>)new Function0<MemberScope>() {
            @Override
            public MemberScope invoke() {
                return new InnerClassesScopeWrapper(AbstractClassDescriptor.this.getUnsubstitutedMemberScope());
            }
        });
        this.thisAsReceiverParameter = storageManager.createLazyValue((Function0<? extends ReceiverParameterDescriptor>)new Function0<ReceiverParameterDescriptor>() {
            @Override
            public ReceiverParameterDescriptor invoke() {
                return new LazyClassReceiverParameterDescriptor(AbstractClassDescriptor.this);
            }
        });
    }
    
    @NotNull
    @Override
    public Name getName() {
        final Name name = this.name;
        if (name == null) {
            $$$reportNull$$$0(2);
        }
        return name;
    }
    
    @NotNull
    @Override
    public ClassDescriptor getOriginal() {
        if (this == null) {
            $$$reportNull$$$0(3);
        }
        return this;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedInnerClassesScope() {
        final MemberScope memberScope = this.unsubstitutedInnerClassesScope.invoke();
        if (memberScope == null) {
            $$$reportNull$$$0(4);
        }
        return memberScope;
    }
    
    @NotNull
    @Override
    public ReceiverParameterDescriptor getThisAsReceiverParameter() {
        final ReceiverParameterDescriptor receiverParameterDescriptor = this.thisAsReceiverParameter.invoke();
        if (receiverParameterDescriptor == null) {
            $$$reportNull$$$0(5);
        }
        return receiverParameterDescriptor;
    }
    
    @NotNull
    @Override
    public List<ReceiverParameterDescriptor> getContextReceivers() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(6);
        }
        return (List<ReceiverParameterDescriptor>)emptyList;
    }
    
    @NotNull
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(10);
        }
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(11);
        }
        if (typeSubstitution.isEmpty()) {
            final MemberScope unsubstitutedMemberScope = this.getUnsubstitutedMemberScope(kotlinTypeRefiner);
            if (unsubstitutedMemberScope == null) {
                $$$reportNull$$$0(12);
            }
            return unsubstitutedMemberScope;
        }
        final TypeSubstitutor substitutor = TypeSubstitutor.create(typeSubstitution);
        return new SubstitutingScope(this.getUnsubstitutedMemberScope(kotlinTypeRefiner), substitutor);
    }
    
    @NotNull
    @Override
    public MemberScope getMemberScope(@NotNull final TypeSubstitution typeSubstitution) {
        if (typeSubstitution == null) {
            $$$reportNull$$$0(15);
        }
        final MemberScope memberScope = this.getMemberScope(typeSubstitution, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
        if (memberScope == null) {
            $$$reportNull$$$0(16);
        }
        return memberScope;
    }
    
    @NotNull
    @Override
    public MemberScope getUnsubstitutedMemberScope() {
        final MemberScope unsubstitutedMemberScope = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(17);
        }
        return unsubstitutedMemberScope;
    }
    
    @NotNull
    @Override
    public ClassDescriptor substitute(@NotNull final TypeSubstitutor substitutor) {
        if (substitutor == null) {
            $$$reportNull$$$0(18);
        }
        if (substitutor.isEmpty()) {
            if (this == null) {
                $$$reportNull$$$0(19);
            }
            return this;
        }
        return new LazySubstitutingClassDescriptor(this, substitutor);
    }
    
    @NotNull
    @Override
    public SimpleType getDefaultType() {
        final SimpleType simpleType = this.defaultType.invoke();
        if (simpleType == null) {
            $$$reportNull$$$0(20);
        }
        return simpleType;
    }
    
    @Override
    public <R, D> R accept(final DeclarationDescriptorVisitor<R, D> visitor, final D data) {
        return visitor.visitClassDescriptor(this, data);
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 2,  3,  4,  5,  6,  9,  12,  14,  16,  
                 17,  19,  20 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "storageManager";
                break;
            }
            case 1: {
                args[0] = "name";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            }
            case 7:
            case 13: {
                args[0] = "typeArguments";
                break;
            }
            case 8:
            case 11: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                break;
            }
            case 10:
            case 15: {
                args[0] = "typeSubstitution";
                break;
            }
            case 18: {
                args[0] = "substitutor";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/AbstractClassDescriptor";
                break;
            }
            case 2: {
                args[1] = "getName";
                break;
            }
            case 3: {
                args[1] = "getOriginal";
                break;
            }
            case 4: {
                args[1] = "getUnsubstitutedInnerClassesScope";
                break;
            }
            case 5: {
                args[1] = "getThisAsReceiverParameter";
                break;
            }
            case 6: {
                args[1] = "getContextReceivers";
                break;
            }
            case 9:
            case 12:
            case 14:
            case 16: {
                args[1] = "getMemberScope";
                break;
            }
            case 17: {
                args[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 19: {
                args[1] = "substitute";
                break;
            }
            case 20: {
                args[1] = "getDefaultType";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 9:
            case 12:
            case 14:
            case 16:
            case 17:
            case 19:
            case 20: {
                break;
            }
            case 7:
            case 8:
            case 10:
            case 11:
            case 13:
            case 15: {
                args[2] = "getMemberScope";
                break;
            }
            case 18: {
                args[2] = "substitute";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 2,  3,  4,  5,  6,  9,  12,  14,  16,  
                 17,  19,  20 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 2,  3,  4,  5,  6,  9,  12,  14,  16,  
                 17,  19,  20 -> new IllegalStateException(format2);
        };
    }
}
