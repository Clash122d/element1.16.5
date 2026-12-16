// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_20_R2.util;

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
        TABBY((CatVariant)BuiltInRegistries.aj.e(CatVariant.a)), 
        BLACK((CatVariant)BuiltInRegistries.aj.e(CatVariant.b)), 
        RED((CatVariant)BuiltInRegistries.aj.e(CatVariant.c)), 
        SIAMESE((CatVariant)BuiltInRegistries.aj.e(CatVariant.d)), 
        BRITISH_SHORTHAIR((CatVariant)BuiltInRegistries.aj.e(CatVariant.e)), 
        CALICO((CatVariant)BuiltInRegistries.aj.e(CatVariant.f)), 
        PERSIAN((CatVariant)BuiltInRegistries.aj.e(CatVariant.g)), 
        RAGDOLL((CatVariant)BuiltInRegistries.aj.e(CatVariant.h)), 
        WHITE((CatVariant)BuiltInRegistries.aj.e(CatVariant.i)), 
        JELLIE((CatVariant)BuiltInRegistries.aj.e(CatVariant.j)), 
        ALL_BLACK((CatVariant)BuiltInRegistries.aj.e(CatVariant.k));
        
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
