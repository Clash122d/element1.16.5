// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R2.util;

import net.minecraft.core.registries.BuiltInRegistries;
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
    
    private enum CatVariants
    {
        TABBY((CatVariant)BuiltInRegistries.ai.e(CatVariant.a)), 
        BLACK((CatVariant)BuiltInRegistries.ai.e(CatVariant.b)), 
        RED((CatVariant)BuiltInRegistries.ai.e(CatVariant.c)), 
        SIAMESE((CatVariant)BuiltInRegistries.ai.e(CatVariant.d)), 
        BRITISH_SHORTHAIR((CatVariant)BuiltInRegistries.ai.e(CatVariant.e)), 
        CALICO((CatVariant)BuiltInRegistries.ai.e(CatVariant.f)), 
        PERSIAN((CatVariant)BuiltInRegistries.ai.e(CatVariant.g)), 
        RAGDOLL((CatVariant)BuiltInRegistries.ai.e(CatVariant.h)), 
        WHITE((CatVariant)BuiltInRegistries.ai.e(CatVariant.i)), 
        JELLIE((CatVariant)BuiltInRegistries.ai.e(CatVariant.j)), 
        ALL_BLACK((CatVariant)BuiltInRegistries.ai.e(CatVariant.k));
        
        CatVariant variant;
        
        private CatVariants(final CatVariant cV) {
            this.variant = cV;
        }
    }
    
    private enum FrogVariants
    {
        TEMPERATE(FrogVariant.a), 
        WARM(FrogVariant.b), 
        COLD(FrogVariant.c);
        
        FrogVariant variant;
        
        private FrogVariants(final FrogVariant fV) {
            this.variant = fV;
        }
    }
}
