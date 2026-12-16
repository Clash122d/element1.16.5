// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;

public final class JavaForKotlinOverridePropertyDescriptor extends JavaPropertyDescriptor
{
    @NotNull
    private final SimpleFunctionDescriptor getterMethod;
    @Nullable
    private final SimpleFunctionDescriptor setterMethod;
    @NotNull
    private final PropertyDescriptor overriddenProperty;
    
    public JavaForKotlinOverridePropertyDescriptor(@NotNull final ClassDescriptor ownerDescriptor, @NotNull final SimpleFunctionDescriptor getterMethod, @Nullable final SimpleFunctionDescriptor setterMethod, @NotNull final PropertyDescriptor overriddenProperty) {
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(getterMethod, "getterMethod");
        Intrinsics.checkNotNullParameter(overriddenProperty, "overriddenProperty");
        super(ownerDescriptor, Annotations.Companion.getEMPTY(), getterMethod.getModality(), getterMethod.getVisibility(), setterMethod != null, overriddenProperty.getName(), getterMethod.getSource(), null, CallableMemberDescriptor.Kind.DECLARATION, false, null);
        this.getterMethod = getterMethod;
        this.setterMethod = setterMethod;
        this.overriddenProperty = overriddenProperty;
    }
}
