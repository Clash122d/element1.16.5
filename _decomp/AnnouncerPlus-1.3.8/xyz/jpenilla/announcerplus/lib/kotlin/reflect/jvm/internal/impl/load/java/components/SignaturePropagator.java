// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.components;

import java.util.Collections;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;

public interface SignaturePropagator
{
    public static final SignaturePropagator DO_NOTHING = new SignaturePropagator() {
        @NotNull
        @Override
        public PropagatedSignature resolvePropagatedSignature(@NotNull final JavaMethod method, @NotNull final ClassDescriptor owner, @NotNull final KotlinType returnType, @Nullable final KotlinType receiverType, @NotNull final List<ValueParameterDescriptor> valueParameters, @NotNull final List<TypeParameterDescriptor> typeParameters) {
            if (method == null) {
                $$$reportNull$$$0(0);
            }
            if (owner == null) {
                $$$reportNull$$$0(1);
            }
            if (returnType == null) {
                $$$reportNull$$$0(2);
            }
            if (valueParameters == null) {
                $$$reportNull$$$0(3);
            }
            if (typeParameters == null) {
                $$$reportNull$$$0(4);
            }
            return new PropagatedSignature(returnType, receiverType, valueParameters, typeParameters, Collections.emptyList(), false);
        }
        
        @Override
        public void reportSignatureErrors(@NotNull final CallableMemberDescriptor descriptor, @NotNull final List<String> signatureErrors) {
            if (descriptor == null) {
                $$$reportNull$$$0(5);
            }
            if (signatureErrors == null) {
                $$$reportNull$$$0(6);
            }
            throw new UnsupportedOperationException("Should not be called");
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final String format = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            final Object[] args = new Object[3];
            switch (n) {
                default: {
                    args[0] = "method";
                    break;
                }
                case 1: {
                    args[0] = "owner";
                    break;
                }
                case 2: {
                    args[0] = "returnType";
                    break;
                }
                case 3: {
                    args[0] = "valueParameters";
                    break;
                }
                case 4: {
                    args[0] = "typeParameters";
                    break;
                }
                case 5: {
                    args[0] = "descriptor";
                    break;
                }
                case 6: {
                    args[0] = "signatureErrors";
                    break;
                }
            }
            args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1";
            switch (n) {
                default: {
                    args[2] = "resolvePropagatedSignature";
                    break;
                }
                case 5:
                case 6: {
                    args[2] = "reportSignatureErrors";
                    break;
                }
            }
            throw new IllegalArgumentException(String.format(format, args));
        }
    };
    
    @NotNull
    PropagatedSignature resolvePropagatedSignature(@NotNull final JavaMethod p0, @NotNull final ClassDescriptor p1, @NotNull final KotlinType p2, @Nullable final KotlinType p3, @NotNull final List<ValueParameterDescriptor> p4, @NotNull final List<TypeParameterDescriptor> p5);
    
    void reportSignatureErrors(@NotNull final CallableMemberDescriptor p0, @NotNull final List<String> p1);
    
    public static class PropagatedSignature
    {
        private final KotlinType returnType;
        private final KotlinType receiverType;
        private final List<ValueParameterDescriptor> valueParameters;
        private final List<TypeParameterDescriptor> typeParameters;
        private final List<String> signatureErrors;
        private final boolean hasStableParameterNames;
        
        public PropagatedSignature(@NotNull final KotlinType returnType, @Nullable final KotlinType receiverType, @NotNull final List<ValueParameterDescriptor> valueParameters, @NotNull final List<TypeParameterDescriptor> typeParameters, @NotNull final List<String> signatureErrors, final boolean hasStableParameterNames) {
            if (returnType == null) {
                $$$reportNull$$$0(0);
            }
            if (valueParameters == null) {
                $$$reportNull$$$0(1);
            }
            if (typeParameters == null) {
                $$$reportNull$$$0(2);
            }
            if (signatureErrors == null) {
                $$$reportNull$$$0(3);
            }
            this.returnType = returnType;
            this.receiverType = receiverType;
            this.valueParameters = valueParameters;
            this.typeParameters = typeParameters;
            this.signatureErrors = signatureErrors;
            this.hasStableParameterNames = hasStableParameterNames;
        }
        
        @NotNull
        public KotlinType getReturnType() {
            final KotlinType returnType = this.returnType;
            if (returnType == null) {
                $$$reportNull$$$0(4);
            }
            return returnType;
        }
        
        @Nullable
        public KotlinType getReceiverType() {
            return this.receiverType;
        }
        
        @NotNull
        public List<ValueParameterDescriptor> getValueParameters() {
            final List<ValueParameterDescriptor> valueParameters = this.valueParameters;
            if (valueParameters == null) {
                $$$reportNull$$$0(5);
            }
            return valueParameters;
        }
        
        @NotNull
        public List<TypeParameterDescriptor> getTypeParameters() {
            final List<TypeParameterDescriptor> typeParameters = this.typeParameters;
            if (typeParameters == null) {
                $$$reportNull$$$0(6);
            }
            return typeParameters;
        }
        
        public boolean hasStableParameterNames() {
            return this.hasStableParameterNames;
        }
        
        @NotNull
        public List<String> getErrors() {
            final List<String> signatureErrors = this.signatureErrors;
            if (signatureErrors == null) {
                $$$reportNull$$$0(7);
            }
            return signatureErrors;
        }
        
        private static /* synthetic */ void $$$reportNull$$$0(final int n) {
            final Object[] args = new Object[switch (n) {
                default -> 3;
                case 4,  5,  6,  7 -> 2;
            }];
            switch (n) {
                default: {
                    args[0] = "returnType";
                    break;
                }
                case 1: {
                    args[0] = "valueParameters";
                    break;
                }
                case 2: {
                    args[0] = "typeParameters";
                    break;
                }
                case 3: {
                    args[0] = "signatureErrors";
                    break;
                }
                case 4:
                case 5:
                case 6:
                case 7: {
                    args[0] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[1] = "xyz/jpenilla/announcerplus/lib/kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature";
                    break;
                }
                case 4: {
                    args[1] = "getReturnType";
                    break;
                }
                case 5: {
                    args[1] = "getValueParameters";
                    break;
                }
                case 6: {
                    args[1] = "getTypeParameters";
                    break;
                }
                case 7: {
                    args[1] = "getErrors";
                    break;
                }
            }
            switch (n) {
                default: {
                    args[2] = "<init>";
                    break;
                }
                case 4:
                case 5:
                case 6:
                case 7: {
                    break;
                }
            }
            final String format2 = String.format(switch (n) {
                default -> "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                case 4,  5,  6,  7 -> "@NotNull method %s.%s must not return null";
            }, args);
            throw switch (n) {
                default -> new IllegalArgumentException(format2);
                case 4,  5,  6,  7 -> new IllegalStateException(format2);
            };
        }
    }
}
