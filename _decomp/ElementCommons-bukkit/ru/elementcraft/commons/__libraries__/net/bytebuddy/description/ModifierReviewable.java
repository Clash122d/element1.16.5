// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.net.bytebuddy.description;

import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ProvisioningState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.ParameterManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.MethodStrictness;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.MethodManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.SynchronizationState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldPersistence;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.FieldManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.TypeManifestation;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.EnumerationState;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Ownership;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.Visibility;
import ru.elementcraft.commons.__libraries__.net.bytebuddy.description.modifier.SyntheticState;

public interface ModifierReviewable
{
    public static final int EMPTY_MASK = 0;
    
    int getModifiers();
    
    boolean isFinal();
    
    boolean isSynthetic();
    
    SyntheticState getSyntheticState();
    
    public abstract static class AbstractBase implements ForTypeDefinition, ForFieldDescription, ForMethodDescription, ForParameterDescription
    {
        public boolean isAbstract() {
            return this.matchesMask(1024);
        }
        
        public boolean isFinal() {
            return this.matchesMask(16);
        }
        
        public boolean isStatic() {
            return this.matchesMask(8);
        }
        
        public boolean isPublic() {
            return this.matchesMask(1);
        }
        
        public boolean isProtected() {
            return this.matchesMask(4);
        }
        
        public boolean isPackagePrivate() {
            return !this.isPublic() && !this.isProtected() && !this.isPrivate();
        }
        
        public boolean isPrivate() {
            return this.matchesMask(2);
        }
        
        public boolean isNative() {
            return this.matchesMask(256);
        }
        
        public boolean isSynchronized() {
            return this.matchesMask(32);
        }
        
        public boolean isStrict() {
            return this.matchesMask(2048);
        }
        
        public boolean isMandated() {
            return this.matchesMask(32768);
        }
        
        public boolean isSynthetic() {
            return this.matchesMask(4096);
        }
        
        public boolean isBridge() {
            return this.matchesMask(64);
        }
        
        public boolean isDeprecated() {
            return this.matchesMask(131072);
        }
        
        public boolean isAnnotation() {
            return this.matchesMask(8192);
        }
        
        public boolean isEnum() {
            return this.matchesMask(16384);
        }
        
        public boolean isInterface() {
            return this.matchesMask(512);
        }
        
        public boolean isTransient() {
            return this.matchesMask(128);
        }
        
        public boolean isVolatile() {
            return this.matchesMask(64);
        }
        
        public boolean isVarArgs() {
            return this.matchesMask(128);
        }
        
        public SyntheticState getSyntheticState() {
            return this.isSynthetic() ? SyntheticState.SYNTHETIC : SyntheticState.PLAIN;
        }
        
        public Visibility getVisibility() {
            final int modifiers = this.getModifiers();
            switch (modifiers & 0x7) {
                case 1: {
                    return Visibility.PUBLIC;
                }
                case 4: {
                    return Visibility.PROTECTED;
                }
                case 0: {
                    return Visibility.PACKAGE_PRIVATE;
                }
                case 2: {
                    return Visibility.PRIVATE;
                }
                default: {
                    throw new IllegalStateException("Unexpected modifiers: " + modifiers);
                }
            }
        }
        
        public Ownership getOwnership() {
            return this.isStatic() ? Ownership.STATIC : Ownership.MEMBER;
        }
        
        public EnumerationState getEnumerationState() {
            return this.isEnum() ? EnumerationState.ENUMERATION : EnumerationState.PLAIN;
        }
        
        public TypeManifestation getTypeManifestation() {
            final int modifiers = this.getModifiers();
            switch (modifiers & 0x2610) {
                case 16: {
                    return TypeManifestation.FINAL;
                }
                case 1024: {
                    return TypeManifestation.ABSTRACT;
                }
                case 1536: {
                    return TypeManifestation.INTERFACE;
                }
                case 9728: {
                    return TypeManifestation.ANNOTATION;
                }
                case 0: {
                    return TypeManifestation.PLAIN;
                }
                default: {
                    throw new IllegalStateException("Unexpected modifiers: " + modifiers);
                }
            }
        }
        
        public FieldManifestation getFieldManifestation() {
            final int modifiers = this.getModifiers();
            switch (modifiers & 0x50) {
                case 16: {
                    return FieldManifestation.FINAL;
                }
                case 64: {
                    return FieldManifestation.VOLATILE;
                }
                case 0: {
                    return FieldManifestation.PLAIN;
                }
                default: {
                    throw new IllegalStateException("Unexpected modifiers: " + modifiers);
                }
            }
        }
        
        public FieldPersistence getFieldPersistence() {
            final int modifiers = this.getModifiers();
            switch (modifiers & 0x80) {
                case 128: {
                    return FieldPersistence.TRANSIENT;
                }
                case 0: {
                    return FieldPersistence.PLAIN;
                }
                default: {
                    throw new IllegalStateException("Unexpected modifiers: " + modifiers);
                }
            }
        }
        
        public SynchronizationState getSynchronizationState() {
            return this.isSynchronized() ? SynchronizationState.SYNCHRONIZED : SynchronizationState.PLAIN;
        }
        
        public MethodManifestation getMethodManifestation() {
            final int modifiers = this.getModifiers();
            switch (modifiers & 0x550) {
                case 272: {
                    return MethodManifestation.FINAL_NATIVE;
                }
                case 256: {
                    return MethodManifestation.NATIVE;
                }
                case 16: {
                    return MethodManifestation.FINAL;
                }
                case 64: {
                    return MethodManifestation.BRIDGE;
                }
                case 80: {
                    return MethodManifestation.FINAL_BRIDGE;
                }
                case 1024: {
                    return MethodManifestation.ABSTRACT;
                }
                case 0: {
                    return MethodManifestation.PLAIN;
                }
                default: {
                    throw new IllegalStateException("Unexpected modifiers: " + modifiers);
                }
            }
        }
        
        public MethodStrictness getMethodStrictness() {
            return this.isStrict() ? MethodStrictness.STRICT : MethodStrictness.PLAIN;
        }
        
        public ParameterManifestation getParameterManifestation() {
            return this.isFinal() ? ParameterManifestation.FINAL : ParameterManifestation.PLAIN;
        }
        
        public ProvisioningState getProvisioningState() {
            return this.isMandated() ? ProvisioningState.MANDATED : ProvisioningState.PLAIN;
        }
        
        private boolean matchesMask(final int mask) {
            return (this.getModifiers() & mask) == mask;
        }
    }
    
    public interface ForTypeDefinition extends OfAbstraction, OfEnumeration
    {
        boolean isInterface();
        
        boolean isAnnotation();
        
        TypeManifestation getTypeManifestation();
    }
    
    public interface OfAbstraction extends OfByteCodeElement
    {
        boolean isAbstract();
    }
    
    public interface OfByteCodeElement extends ModifierReviewable
    {
        boolean isPublic();
        
        boolean isProtected();
        
        boolean isPackagePrivate();
        
        boolean isPrivate();
        
        boolean isStatic();
        
        boolean isDeprecated();
        
        Ownership getOwnership();
        
        Visibility getVisibility();
    }
    
    public interface OfEnumeration extends OfByteCodeElement
    {
        boolean isEnum();
        
        EnumerationState getEnumerationState();
    }
    
    public interface ForFieldDescription extends OfEnumeration
    {
        boolean isVolatile();
        
        boolean isTransient();
        
        FieldManifestation getFieldManifestation();
        
        FieldPersistence getFieldPersistence();
    }
    
    public interface ForMethodDescription extends OfAbstraction
    {
        boolean isSynchronized();
        
        boolean isVarArgs();
        
        boolean isNative();
        
        boolean isBridge();
        
        boolean isStrict();
        
        SynchronizationState getSynchronizationState();
        
        MethodStrictness getMethodStrictness();
        
        MethodManifestation getMethodManifestation();
    }
    
    public interface ForParameterDescription extends ModifierReviewable
    {
        boolean isMandated();
        
        ParameterManifestation getParameterManifestation();
        
        ProvisioningState getProvisioningState();
    }
}
