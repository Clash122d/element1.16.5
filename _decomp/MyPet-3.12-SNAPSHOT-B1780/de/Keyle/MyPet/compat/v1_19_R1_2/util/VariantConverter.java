// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_19_R1_2.util;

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
        TABBY(CatVariant.a), 
        BLACK(CatVariant.b), 
        RED(CatVariant.c), 
        SIAMESE(CatVariant.d), 
        BRITISH_SHORTHAIR(CatVariant.e), 
        CALICO(CatVariant.f), 
        PERSIAN(CatVariant.g), 
        RAGDOLL(CatVariant.h), 
        WHITE(CatVariant.i), 
        JELLIE(CatVariant.j), 
        ALL_BLACK(CatVariant.k);
        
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
