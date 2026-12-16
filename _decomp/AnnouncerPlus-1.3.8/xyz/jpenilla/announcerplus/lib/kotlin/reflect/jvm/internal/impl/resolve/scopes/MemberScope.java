// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import java.util.Set;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import java.util.Collection;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

public interface MemberScope extends ResolutionScope
{
    @NotNull
    public static final Companion Companion = MemberScope.Companion.$$INSTANCE;
    
    @NotNull
    Collection<? extends PropertyDescriptor> getContributedVariables(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Collection<? extends SimpleFunctionDescriptor> getContributedFunctions(@NotNull final Name p0, @NotNull final LookupLocation p1);
    
    @NotNull
    Set<Name> getFunctionNames();
    
    @NotNull
    Set<Name> getVariableNames();
    
    @Nullable
    Set<Name> getClassifierNames();
    
    public static final class DefaultImpls
    {
        public static void recordLookup(@NotNull final MemberScope $this, @NotNull final Name name, @NotNull final LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            ResolutionScope.DefaultImpls.recordLookup($this, name, location);
        }
    }
    
    public static final class Empty extends MemberScopeImpl
    {
        @NotNull
        public static final Empty INSTANCE;
        
        private Empty() {
        }
        
        @NotNull
        @Override
        public Set<Name> getFunctionNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @NotNull
        @Override
        public Set<Name> getVariableNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        @NotNull
        @Override
        public Set<Name> getClassifierNames() {
            return SetsKt__SetsKt.emptySet();
        }
        
        static {
            INSTANCE = new Empty();
        }
    }
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final Function1<Name, Boolean> ALL_NAME_FILTER;
        
        private Companion() {
        }
        
        @NotNull
        public final Function1<Name, Boolean> getALL_NAME_FILTER() {
            return Companion.ALL_NAME_FILTER;
        }
        
        private static final boolean ALL_NAME_FILTER$lambda$0(final Name it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return true;
        }
        
        static {
            $$INSTANCE = new Companion();
            ALL_NAME_FILTER = MemberScope$Companion$$Lambda$0.INSTANCE;
        }
    }
}
