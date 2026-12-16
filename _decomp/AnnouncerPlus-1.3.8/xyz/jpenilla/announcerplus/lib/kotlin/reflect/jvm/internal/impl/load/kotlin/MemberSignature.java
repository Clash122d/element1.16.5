// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.load.kotlin;

import xyz.jpenilla.announcerplus.lib.kotlin.NoWhenBranchMatchedException;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.JvmStatic;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;

public final class MemberSignature
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String signature;
    
    private MemberSignature(final String signature) {
        this.signature = signature;
    }
    
    @NotNull
    public final String getSignature() {
        return this.signature;
    }
    
    @NotNull
    @Override
    public String toString() {
        return "MemberSignature(signature=" + this.signature + ')';
    }
    
    @Override
    public int hashCode() {
        return this.signature.hashCode();
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        return this == other || (other instanceof MemberSignature && Intrinsics.areEqual(this.signature, ((MemberSignature)other).signature));
    }
    
    static {
        Companion = new Companion(null);
    }
    
    public static final class Companion
    {
        private Companion() {
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethod(@NotNull final NameResolver nameResolver, @NotNull final JvmProtoBuf.JvmMethodSignature signature) {
            Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
            Intrinsics.checkNotNullParameter(signature, "signature");
            return this.fromMethodNameAndDesc(nameResolver.getString(signature.getName()), nameResolver.getString(signature.getDesc()));
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodNameAndDesc(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new MemberSignature(name + desc, null);
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromFieldNameAndDesc(@NotNull final String name, @NotNull final String desc) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromJvmMemberSignature(@NotNull final JvmMemberSignature signature) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            MemberSignature memberSignature;
            if (signature instanceof JvmMemberSignature.Method) {
                memberSignature = this.fromMethodNameAndDesc(((JvmMemberSignature.Method)signature).getName(), ((JvmMemberSignature.Method)signature).getDesc());
            }
            else {
                if (!(signature instanceof JvmMemberSignature.Field)) {
                    throw new NoWhenBranchMatchedException();
                }
                memberSignature = this.fromFieldNameAndDesc(((JvmMemberSignature.Field)signature).getName(), ((JvmMemberSignature.Field)signature).getDesc());
            }
            return memberSignature;
        }
        
        @JvmStatic
        @NotNull
        public final MemberSignature fromMethodSignatureAndParameterIndex(@NotNull final MemberSignature signature, final int index) {
            Intrinsics.checkNotNullParameter(signature, "signature");
            return new MemberSignature(signature.getSignature() + '@' + index, null);
        }
    }
}
