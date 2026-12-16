// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R1.util;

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
        TABBY((CatVariant)BuiltInRegistries.ai.f(CatVariant.b)), 
        BLACK((CatVariant)BuiltInRegistries.ai.f(CatVariant.c)), 
        RED((CatVariant)BuiltInRegistries.ai.f(CatVariant.d)), 
        SIAMESE((CatVariant)BuiltInRegistries.ai.f(CatVariant.e)), 
        BRITISH_SHORTHAIR((CatVariant)BuiltInRegistries.ai.f(CatVariant.f)), 
        CALICO((CatVariant)BuiltInRegistries.ai.f(CatVariant.g)), 
        PERSIAN((CatVariant)BuiltInRegistries.ai.f(CatVariant.h)), 
        RAGDOLL((CatVariant)BuiltInRegistries.ai.f(CatVariant.i)), 
        WHITE((CatVariant)BuiltInRegistries.ai.f(CatVariant.j)), 
        JELLIE((CatVariant)BuiltInRegistries.ai.f(CatVariant.k)), 
        ALL_BLACK((CatVariant)BuiltInRegistries.ai.f(CatVariant.l));
        
        CatVariant variant;
        
        private CatVariants(final CatVariant cV) {
            this.variant = cV;
        }
    }
    
    private enum FrogVariants
    {
        TEMPERATE((FrogVariant)BuiltInRegistries.aj.f(FrogVariant.b), Frog.Variant.TEMPERATE), 
        WARM((FrogVariant)BuiltInRegistries.aj.f(FrogVariant.c), Frog.Variant.WARM), 
        COLD((FrogVariant)BuiltInRegistries.aj.f(FrogVariant.d), Frog.Variant.COLD);
        
        FrogVariant variant;
        Frog.Variant bukkitVariant;
        
        private FrogVariants(final FrogVariant fV, final Frog.Variant fV2) {
            this.variant = fV;
            this.bukkitVariant = fV2;
        }
    }
}
