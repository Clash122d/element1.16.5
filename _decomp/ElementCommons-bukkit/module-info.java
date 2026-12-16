// 
// Decompiled by Procyon v0.6.0
// 

module kotlin.reflect {
    requires java.base mandated;
    requires transitive kotlin.stdlib;
    
    exports kotlin.reflect.full;
    exports kotlin.reflect.jvm;
    
    opens kotlin.reflect.jvm.internal to kotlin.stdlib;
    
    uses kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader;
    uses kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
    uses kotlin.reflect.jvm.internal.impl.util.ModuleVisibilityHelper;
    
    provides kotlin.reflect.jvm.internal.impl.builtins.BuiltInsLoader with kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsLoaderImpl;
    
    provides kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition with kotlin.reflect.jvm.internal.impl.load.java.FieldOverridabilityCondition,
                                                                                           kotlin.reflect.jvm.internal.impl.load.java.ErasedOverridabilityCondition,
                                                                                           kotlin.reflect.jvm.internal.impl.load.java.JavaIncompatibilityRulesOverridabilityCondition;
}
