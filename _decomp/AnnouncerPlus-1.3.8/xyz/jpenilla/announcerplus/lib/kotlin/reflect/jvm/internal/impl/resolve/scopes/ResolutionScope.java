// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.SourceDebugExtension;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import java.util.Collection;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;

public interface ResolutionScope
{
    @Nullable
    ClassifierDescriptor getContributedClassifier(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<? extends FunctionDescriptor> getContributedFunctions(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<DeclarationDescriptor> getContributedDescriptors(@NotNull final DescriptorKindFilter p0, @NotNull final Function1<? super Name, Boolean> p1);
    
    void recordLookup(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @SourceDebugExtension({ "SMAP\nResolutionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResolutionScope.kt\norg/jetbrains/kotlin/resolve/scopes/ResolutionScope$DefaultImpls\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,61:1\n1#2:62\n*E\n" })
    public static final class DefaultImpls
    {
        public static void recordLookup(@NotNull final ResolutionScope $this, @NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            $this.getContributedFunctions(name, location);
        }
    }
}
