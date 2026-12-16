// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.util;

import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.SimpleType;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.internal.Intrinsics;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.types.KotlinType;
import xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import xyz.jpenilla.announcerplus.lib.kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

public abstract class ReturnsCheck implements Check
{
    @NotNull
    private final String name;
    @NotNull
    private final Function1<KotlinBuiltIns, KotlinType> type;
    @NotNull
    private final String description;
    
    private ReturnsCheck(final String name, final Function1<? super KotlinBuiltIns, ? extends KotlinType> type) {
        this.name = name;
        this.type = (Function1<KotlinBuiltIns, KotlinType>)type;
        this.description = "must return " + this.name;
    }
    
    @NotNull
    @Override
    public String getDescription() {
        return this.description;
    }
    
    @Override
    public boolean check(@NotNull final FunctionDescriptor functionDescriptor) {
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        return Intrinsics.areEqual(functionDescriptor.getReturnType(), this.type.invoke(DescriptorUtilsKt.getBuiltIns(functionDescriptor)));
    }
    
    @Nullable
    @Override
    public String invoke(@NotNull final FunctionDescriptor functionDescriptor) {
        return DefaultImpls.invoke(this, functionDescriptor);
    }
    
    public static final class ReturnsBoolean extends ReturnsCheck
    {
        @NotNull
        public static final ReturnsBoolean INSTANCE;
        
        private ReturnsBoolean() {
            super("Boolean", ReturnsCheck$ReturnsBoolean$$Lambda$0.INSTANCE, null);
        }
        
        private static final KotlinType _init_$lambda$0(final KotlinBuiltIns <this>) {
            Intrinsics.checkNotNullParameter(<this>, "<this>");
            final SimpleType booleanType = <this>.getBooleanType();
            Intrinsics.checkNotNullExpressionValue(booleanType, "getBooleanType(...)");
            return booleanType;
        }
        
        static {
            INSTANCE = new ReturnsBoolean();
        }
    }
    
    public static final class ReturnsInt extends ReturnsCheck
    {
        @NotNull
        public static final ReturnsInt INSTANCE;
        
        private ReturnsInt() {
            super("Int", ReturnsCheck$ReturnsInt$$Lambda$0.INSTANCE, null);
        }
        
        private static final KotlinType _init_$lambda$0(final KotlinBuiltIns <this>) {
            Intrinsics.checkNotNullParameter(<this>, "<this>");
            final SimpleType intType = <this>.getIntType();
            Intrinsics.checkNotNullExpressionValue(intType, "getIntType(...)");
            return intType;
        }
        
        static {
            INSTANCE = new ReturnsInt();
        }
    }
    
    public static final class ReturnsUnit extends ReturnsCheck
    {
        @NotNull
        public static final ReturnsUnit INSTANCE;
        
        private ReturnsUnit() {
            super("Unit", ReturnsCheck$ReturnsUnit$$Lambda$0.INSTANCE, null);
        }
        
        private static final KotlinType _init_$lambda$0(final KotlinBuiltIns <this>) {
            Intrinsics.checkNotNullParameter(<this>, "<this>");
            final SimpleType unitType = <this>.getUnitType();
            Intrinsics.checkNotNullExpressionValue(unitType, "getUnitType(...)");
            return unitType;
        }
        
        static {
            INSTANCE = new ReturnsUnit();
        }
    }
}
