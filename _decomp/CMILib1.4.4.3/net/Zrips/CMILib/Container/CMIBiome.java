// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Container;

import net.Zrips.CMILib.Messages.CMIMessages;
import net.Zrips.CMILib.CMILib;
import java.util.function.Function;
import java.util.Arrays;
import org.bukkit.block.Biome;
import java.util.LinkedHashMap;

public class CMIBiome
{
    private static LinkedHashMap<Biome, CMIBiome> biomeNames;
    private Biome biome;
    private String name;
    
    public static void initialize() {
        Arrays.stream(Biome.values()).map((Function<? super Biome, ?>)Enum::toString).sorted().filter(name -> name != null).forEach(name -> {
            try {
                Biome biome = null;
                Biome.values();
                final Biome[] array;
                final int length = array.length;
                int i = 0;
                while (i < length) {
                    final Biome bio = array[i];
                    if (bio.toString().equalsIgnoreCase(name)) {
                        biome = bio;
                        break;
                    }
                    else {
                        ++i;
                    }
                }
                if (biome != null) {
                    final LinkedHashMap<Biome, CMIBiome> biomeNames = CMIBiome.biomeNames;
                    new CMIBiome(biome, CMILib.getInstance().getConfigManager().getLocaleConfig().get("info.Biomes." + biome.toString(), CMIText.firstToUpperCase(biome.toString())));
                    final CMIBiome value;
                    final Object key;
                    biomeNames.put((Biome)key, value);
                }
            }
            catch (final Exception e) {
                CMIMessages.consoleMessage("&4Failed to recognize biome by (" + name + ") name. Skipping.");
            }
        });
    }
    
    public CMIBiome(final Biome biome) {
        this.name = null;
        this.biome = biome;
        final CMIBiome n = CMIBiome.biomeNames.get(biome);
        if (n != null) {
            this.name = n.getBiomeName();
        }
    }
    
    public CMIBiome(final Biome biome, final String name) {
        this.name = null;
        this.biome = biome;
        this.name = name;
    }
    
    public CMIBiome getBiome(final Biome biome) {
        return CMIBiome.biomeNames.get(biome);
    }
    
    public Biome getBiome() {
        return this.biome;
    }
    
    public String getBiomeName() {
        if (this.name == null) {
            this.name = CMIText.firstToUpperCase(this.biome.toString());
        }
        return this.name;
    }
    
    static {
        CMIBiome.biomeNames = new LinkedHashMap<Biome, CMIBiome>();
    }
}
