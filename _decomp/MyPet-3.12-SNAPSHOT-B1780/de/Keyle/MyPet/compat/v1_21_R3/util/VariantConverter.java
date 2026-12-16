// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.compat.v1_21_R3.util;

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
        TABBY((CatVariant)BuiltInRegistries.ai.b(CatVariant.b).a()), 
        BLACK((CatVariant)BuiltInRegistries.ai.b(CatVariant.c).a()), 
        RED((CatVariant)BuiltInRegistries.ai.b(CatVariant.d).a()), 
        SIAMESE((CatVariant)BuiltInRegistries.ai.b(CatVariant.e).a()), 
        BRITISH_SHORTHAIR((CatVariant)BuiltInRegistries.ai.b(CatVariant.f).a()), 
        CALICO((CatVariant)BuiltInRegistries.ai.b(CatVariant.g).a()), 
        PERSIAN((CatVariant)BuiltInRegistries.ai.b(CatVariant.h).a()), 
        RAGDOLL((CatVariant)BuiltInRegistries.ai.b(CatVariant.i).a()), 
        WHITE((CatVariant)BuiltInRegistries.ai.b(CatVariant.j).a()), 
        JELLIE((CatVariant)BuiltInRegistries.ai.b(CatVariant.k).a()), 
        ALL_BLACK((CatVariant)BuiltInRegistries.ai.b(CatVariant.l).a());
        
        CatVariant variant;
        
        private CatVariants(final CatVariant cV) {
            this.variant = cV;
        }
    }
    
    private enum FrogVariants
    {
        TEMPERATE((FrogVariant)BuiltInRegistries.aj.b(FrogVariant.b).a(), Frog.Variant.TEMPERATE), 
        WARM((FrogVariant)BuiltInRegistries.aj.b(FrogVariant.c).a(), Frog.Variant.WARM), 
        COLD((FrogVariant)BuiltInRegistries.aj.b(FrogVariant.d).a(), Frog.Variant.COLD);
        
        FrogVariant variant;
        Frog.Variant bukkitVariant;
        
        private FrogVariants(final FrogVariant fV, final Frog.Variant fV2) {
            this.variant = fV;
            this.bukkitVariant = fV2;
        }
    }
}
