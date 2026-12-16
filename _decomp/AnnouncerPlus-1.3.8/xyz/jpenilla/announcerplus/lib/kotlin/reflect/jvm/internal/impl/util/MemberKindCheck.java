// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

public abstract class MemberKindCheck implements Check
{
    @NotNull
    private final String description;
    
    private MemberKindCheck(final String description) {
        this.description = description;
    }
    
    @NotNull
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    public static final class MemberOrExtension extends MemberKindCheck
    {
        @NotNull
        public static final MemberOrExtension INSTANCE;
        
        private MemberOrExtension() {
            super("must be a member or an extension function", null);
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getDispatchReceiverParameter() != null || functionDescriptor.getExtensionReceiverParameter() != null;
        }
        
        static {
            INSTANCE = new MemberOrExtension();
        }
    }
    
    public static final class Member extends MemberKindCheck
    {
        @NotNull
        public static final Member INSTANCE;
        
        private Member() {
            super("must be a member function", null);
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getDispatchReceiverParameter() != null;
        }
        
        static {
            INSTANCE = new Member();
        }
    }
}
