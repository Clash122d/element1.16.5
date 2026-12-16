// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import org.jetbrains.annotations.NotNull;

public abstract class ValueParameterCountCheck implements Check
{
    @NotNull
    private final String description;
    
    private ValueParameterCountCheck(final String description) {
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
    
    public static final class NoValueParameters extends ValueParameterCountCheck
    {
        @NotNull
        public static final NoValueParameters INSTANCE;
        
        private NoValueParameters() {
            super("must have no value parameters", null);
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().isEmpty();
        }
        
        static {
            INSTANCE = new NoValueParameters();
        }
    }
    
    public static final class SingleValueParameter extends ValueParameterCountCheck
    {
        @NotNull
        public static final SingleValueParameter INSTANCE;
        
        private SingleValueParameter() {
            super("must have a single value parameter", null);
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == 1;
        }
        
        static {
            INSTANCE = new SingleValueParameter();
        }
    }
    
    public static final class AtLeast extends ValueParameterCountCheck
    {
        private final int n;
        
        public AtLeast(final int n) {
            super("must have at least " + n + " value parameter" + ((n > 1) ? "s" : ""), null);
            this.n = n;
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() >= this.n;
        }
    }
    
    public static final class Equals extends ValueParameterCountCheck
    {
        private final int n;
        
        public Equals(final int n) {
            super("must have exactly " + n + " value parameters", null);
            this.n = n;
        }
        
        @Override
        public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
            Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
            return functionDescriptor.getValueParameters().size() == this.n;
        }
    }
}
