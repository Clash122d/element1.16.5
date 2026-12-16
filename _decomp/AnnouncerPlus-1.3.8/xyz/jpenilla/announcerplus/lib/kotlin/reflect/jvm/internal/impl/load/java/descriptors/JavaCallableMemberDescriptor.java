// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import org.jetbrains.annotations.NotNull;
import java.util.List;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;

public interface JavaCallableMemberDescriptor extends CallableMemberDescriptor
{
    @NotNull
    JavaCallableMemberDescriptor enhance(@Nullable final KotlinType p0, @NotNull final List<KotlinType> p1, @NotNull final KotlinType p2, @Nullable final Pair<CallableDescriptor.UserDataKey<?>, ?> p3);
}
