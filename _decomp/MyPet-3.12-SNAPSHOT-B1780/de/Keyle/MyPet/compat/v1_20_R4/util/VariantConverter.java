// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R4.util;

import net.minecraft.core.registries.BuiltInRegistries;
import org.bukkit.entity.Frog;
import net.minecraft.world.entity.animal.FrogVariant;
import net.minecraft.world.entity.animal.CatVariant;

public class VariantConverter
{
    public static CatVariant convertCatVariant(final int varId) {
        return CatVariants.values()[varId].variant;
    }
    
    public static FrogVariant convertFrogVariant(final int varId) {
        return FrogVariants.values()[varId].variant;
    }
    
    public static Frog.Variant getBukkitFrogVariant(final int varId) {
        return FrogVariants.values()[varId].bukkitVariant;
    }
    
    private enum CatVariants
    {
        TABBY((CatVariant)BuiltInRegistries.ak.f(CatVariant.a)), 
        BLACK((CatVariant)BuiltInRegistries.ak.f(CatVariant.b)), 
        RED((CatVariant)BuiltInRegistries.ak.f(CatVariant.c)), 
        SIAMESE((CatVariant)BuiltInRegistries.ak.f(CatVariant.d)), 
        BRITISH_SHORTHAIR((CatVariant)BuiltInRegistries.ak.f(CatVariant.e)), 
        CALICO((CatVariant)BuiltInRegistries.ak.f(CatVariant.f)), 
        PERSIAN((CatVariant)BuiltInRegistries.ak.f(CatVariant.g)), 
        RAGDOLL((CatVariant)BuiltInRegistries.ak.f(CatVariant.h)), 
        WHITE((CatVariant)BuiltInRegistries.ak.f(CatVariant.i)), 
        JELLIE((CatVariant)BuiltInRegistries.ak.f(CatVariant.j)), 
        ALL_BLACK((CatVariant)BuiltInRegistries.ak.f(CatVariant.k));
        
        CatVariant variant;
        
        private CatVariants(final CatVariant cV) {
            this.variant = cV;
        }
    }
    
    private enum FrogVariants
    {
        TEMPERATE((FrogVariant)BuiltInRegistries.al.f(FrogVariant.a), Frog.Variant.TEMPERATE), 
        WARM((FrogVariant)BuiltInRegistries.al.f(FrogVariant.b), Frog.Variant.WARM), 
        COLD((FrogVariant)BuiltInRegistries.al.f(FrogVariant.c), Frog.Variant.COLD);
        
        FrogVariant variant;
        Frog.Variant bukkitVariant;
        
        private FrogVariants(final FrogVariant fV, final Frog.Variant fV2) {
            this.variant = fV;
            this.bukkitVariant = fV2;
        }
    }
}
