// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.Pair;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import org.jetbrains.annotations.NotNull;

public interface ContractDeserializer
{
    @NotNull
    public static final Companion Companion = ContractDeserializer.Companion.$$INSTANCE;
    
    @Nullable
    Pair<CallableDescriptor.UserDataKey<?>, Object> deserializeContractFromFunction(@NotNull final ProtoBuf.Function p0, @NotNull final FunctionDescriptor p1, @NotNull final TypeTable p2, @NotNull final TypeDeserializer p3);
    
    public static final class Companion
    {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        private static final ContractDeserializer DEFAULT;
        
        private Companion() {
        }
        
        @NotNull
        public final ContractDeserializer getDEFAULT() {
            return Companion.DEFAULT;
        }
        
        static {
            $$INSTANCE = new Companion();
            DEFAULT = (ContractDeserializer)new ContractDeserializer$Companion$DEFAULT.ContractDeserializer$Companion$DEFAULT$1();
        }
    }
}
