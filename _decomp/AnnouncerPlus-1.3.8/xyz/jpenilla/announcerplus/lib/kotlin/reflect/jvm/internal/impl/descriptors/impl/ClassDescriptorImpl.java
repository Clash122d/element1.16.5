// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import java.util.List;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.Modality;

public class ClassDescriptorImpl extends ClassDescriptorBase
{
    private final Modality modality;
    private final ClassKind kind;
    private final TypeConstructor typeConstructor;
    private MemberScope unsubstitutedMemberScope;
    private Set<ClassConstructorDescriptor> constructors;
    private ClassConstructorDescriptor primaryConstructor;
    
    public ClassDescriptorImpl(@NotNull final DeclarationDescriptor containingDeclaration, @NotNull final Name name, @NotNull final Modality modality, @NotNull final ClassKind kind, @NotNull final Collection<KotlinType> supertypes, @NotNull final SourceElement source, final boolean isExternal, @NotNull final StorageManager storageManager) {
        if (containingDeclaration == null) {
            $$$reportNull$$$0(0);
        }
        if (name == null) {
            $$$reportNull$$$0(1);
        }
        if (modality == null) {
            $$$reportNull$$$0(2);
        }
        if (kind == null) {
            $$$reportNull$$$0(3);
        }
        if (supertypes == null) {
            $$$reportNull$$$0(4);
        }
        if (source == null) {
            $$$reportNull$$$0(5);
        }
        if (storageManager == null) {
            $$$reportNull$$$0(6);
        }
        super(storageManager, containingDeclaration, name, source, isExternal);
        assert modality != Modality.SEALED : "Implement getSealedSubclasses() for this class: " + this.getClass();
        this.modality = modality;
        this.kind = kind;
        this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), supertypes, storageManager);
    }
    
    public final void initialize(@NotNull final MemberScope unsubstitutedMemberScope, @NotNull final Set<ClassConstructorDescriptor> constructors, @Nullable final ClassConstructorDescriptor primaryConstructor) {
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(7);
        }
        if (constructors == null) {
            $$$reportNull$$$0(8);
        }
        this.unsubstitutedMemberScope = unsubstitutedMemberScope;
        this.constructors = constructors;
        this.primaryConstructor = primaryConstructor;
    }
    
    @NotNull
    @Override
    public Annotations getAnnotations() {
        final Annotations empty = Annotations.Companion.getEMPTY();
        if (empty == null) {
            $$$reportNull$$$0(9);
        }
        return empty;
    }
    
    @NotNull
    @Override
    public TypeConstructor getTypeConstructor() {
        final TypeConstructor typeConstructor = this.typeConstructor;
        if (typeConstructor == null) {
            $$$reportNull$$$0(10);
        }
        return typeConstructor;
    }
    
    @NotNull
    @Override
    public Collection<ClassConstructorDescriptor> getConstructors() {
        final Set<ClassConstructorDescriptor> constructors = this.constructors;
        if (constructors == null) {
            $$$reportNull$$$0(11);
        }
        return constructors;
    }
    
    @NotNull
    public MemberScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
        if (kotlinTypeRefiner == null) {
            $$$reportNull$$$0(12);
        }
        final MemberScope unsubstitutedMemberScope = this.unsubstitutedMemberScope;
        if (unsubstitutedMemberScope == null) {
            $$$reportNull$$$0(13);
        }
        return unsubstitutedMemberScope;
    }
    
    @NotNull
    @Override
    public MemberScope getStaticScope() {
        final MemberScope.Empty instance = MemberScope.Empty.INSTANCE;
        if (instance == null) {
            $$$reportNull$$$0(14);
        }
        return instance;
    }
    
    @Nullable
    @Override
    public ClassDescriptor getCompanionObjectDescriptor() {
        return null;
    }
    
    @NotNull
    @Override
    public ClassKind getKind() {
        final ClassKind kind = this.kind;
        if (kind == null) {
            $$$reportNull$$$0(15);
        }
        return kind;
    }
    
    @Override
    public boolean isCompanionObject() {
        return false;
    }
    
    @Override
    public boolean isExpect() {
        return false;
    }
    
    @Override
    public boolean isActual() {
        return false;
    }
    
    @Override
    public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
        return this.primaryConstructor;
    }
    
    @NotNull
    @Override
    public Modality getModality() {
        final Modality modality = this.modality;
        if (modality == null) {
            $$$reportNull$$$0(16);
        }
        return modality;
    }
    
    @NotNull
    @Override
    public DescriptorVisibility getVisibility() {
        final DescriptorVisibility public1 = DescriptorVisibilities.PUBLIC;
        if (public1 == null) {
            $$$reportNull$$$0(17);
        }
        return public1;
    }
    
    @Override
    public boolean isData() {
        return false;
    }
    
    @Override
    public boolean isInline() {
        return false;
    }
    
    @Override
    public boolean isFun() {
        return false;
    }
    
    @Override
    public boolean isValue() {
        return false;
    }
    
    @Override
    public boolean isInner() {
        return false;
    }
    
    @Override
    public String toString() {
        return "class " + this.getName();
    }
    
    @NotNull
    @Override
    public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
        final List<Object> emptyList = (List<Object>)Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(18);
        }
        return (List<TypeParameterDescriptor>)emptyList;
    }
    
    @NotNull
    @Override
    public Collection<ClassDescriptor> getSealedSubclasses() {
        final List<Object> emptyList = Collections.emptyList();
        if (emptyList == null) {
            $$$reportNull$$$0(19);
        }
        return (Collection<ClassDescriptor>)emptyList;
    }
    
    @Nullable
    @Override
    public ValueClassRepresentation<SimpleType> getValueClassRepresentation() {
        return null;
    }
    
    private static /* synthetic */ void $$$reportNull$$$0(final int n) {
        final Object[] args = new Object[switch (n) {
            default -> 3;
            case 9,  10,  11,  13,  14,  15,  16,  17,  
                 18,  19 -> 2;
        }];
        switch (n) {
            default: {
                args[0] = "containingDeclaration";
                break;
            }
            case 1: {
                args[0] = "name";
                break;
            }
            case 2: {
                args[0] = "modality";
                break;
            }
            case 3: {
                args[0] = "kind";
                break;
            }
            case 4: {
                args[0] = "supertypes";
                break;
            }
            case 5: {
                args[0] = "source";
                break;
            }
            case 6: {
                args[0] = "storageManager";
                break;
            }
            case 7: {
                args[0] = "unsubstitutedMemberScope";
                break;
            }
            case 8: {
                args[0] = "constructors";
                break;
            }
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19: {
                args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            }
            case 12: {
                args[0] = "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner";
                break;
            }
        }
        switch (n) {
            default: {
                args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/descriptors/impl/ClassDescriptorImpl";
                break;
            }
            case 9: {
                args[1] = "getAnnotations";
                break;
            }
            case 10: {
                args[1] = "getTypeConstructor";
                break;
            }
            case 11: {
                args[1] = "getConstructors";
                break;
            }
            case 13: {
                args[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 14: {
                args[1] = "getStaticScope";
                break;
            }
            case 15: {
                args[1] = "getKind";
                break;
            }
            case 16: {
                args[1] = "getModality";
                break;
            }
            case 17: {
                args[1] = "getVisibility";
                break;
            }
            case 18: {
                args[1] = "getDeclaredTypeParameters";
                break;
            }
            case 19: {
                args[1] = "getSealedSubclasses";
                break;
            }
        }
        switch (n) {
            default: {
                args[2] = "<init>";
                break;
            }
            case 7:
            case 8: {
                args[2] = "initialize";
                break;
            }
            case 9:
            case 10:
            case 11:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19: {
                break;
            }
            case 12: {
                args[2] = "getUnsubstitutedMemberScope";
                break;
            }
        }
        final String format2 = String.format(switch (n) {
            default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            case 9,  10,  11,  13,  14,  15,  16,  17,  
                 18,  19 -> "@NotNull method %s.%s must not return null";
        }, args);
        throw switch (n) {
            default -> new IllegalArgumentException(format2);
            case 9,  10,  11,  13,  14,  15,  16,  17,  
                 18,  19 -> new IllegalStateException(format2);
        };
    }
}
