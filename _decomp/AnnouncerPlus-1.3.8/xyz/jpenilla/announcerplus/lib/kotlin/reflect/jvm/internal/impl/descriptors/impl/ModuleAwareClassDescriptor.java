// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.impl;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;

public abstract class ModuleAwareClassDescriptor implements ClassDescriptor
{
    @NotNull
    public static final Companion Companion;
    
    @NotNull
    protected abstract MemberScope getUnsubstitutedMemberScope(@NotNull final KotlinTypeRefiner p0);
    
    @NotNull
    protected abstract MemberScope getMemberScope(@NotNull final TypeSubstitution p0, @NotNull final KotlinTypeRefiner p1);
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final MemberScope getRefinedUnsubstitutedMemberScopeIfPossible$descriptors(@NotNull final ClassDescriptor $this$getRefinedUnsubstitutedMemberScopeIfPossible, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter($this$getRefinedUnsubstitutedMemberScopeIfPossible, "<this>");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
            final ModuleAwareClassDescriptor moduleAwareClassDescriptor = ($this$getRefinedUnsubstitutedMemberScopeIfPossible instanceof ModuleAwareClassDescriptor) ? ((ModuleAwareClassDescriptor)$this$getRefinedUnsubstitutedMemberScopeIfPossible) : null;
            MemberScope memberScope;
            if (moduleAwareClassDescriptor == null || (memberScope = moduleAwareClassDescriptor.getUnsubstitutedMemberScope(kotlinTypeRefiner)) == null) {
                Intrinsics.checkNotNullExpressionValue(memberScope = $this$getRefinedUnsubstitutedMemberScopeIfPossible.getUnsubstitutedMemberScope(), "getUnsubstitutedMemberScope(...)");
            }
            return memberScope;
        }
        
        @NotNull
        public final MemberScope getRefinedMemberScopeIfPossible$descriptors(@NotNull final ClassDescriptor $this$getRefinedMemberScopeIfPossible, @NotNull final TypeSubstitution typeSubstitution, @NotNull final KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter($this$getRefinedMemberScopeIfPossible, "<this>");
            Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "xyz.jpenilla.announcerplus.lib.kotlinTypeRefiner");
            final ModuleAwareClassDescriptor moduleAwareClassDescriptor = ($this$getRefinedMemberScopeIfPossible instanceof ModuleAwareClassDescriptor) ? ((ModuleAwareClassDescriptor)$this$getRefinedMemberScopeIfPossible) : null;
            MemberScope memberScope;
            if (moduleAwareClassDescriptor == null || (memberScope = moduleAwareClassDescriptor.getMemberScope(typeSubstitution, kotlinTypeRefiner)) == null) {
                Intrinsics.checkNotNullExpressionValue(memberScope = $this$getRefinedMemberScopeIfPossible.getMemberScope(typeSubstitution), "getMemberScope(...)");
            }
            return memberScope;
        }
    }
}
