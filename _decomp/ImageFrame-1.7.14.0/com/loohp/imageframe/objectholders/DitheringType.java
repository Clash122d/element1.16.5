// 
// Decompiled by Procyon v0.6.0
// 

package com.loohp.imageframe.objectholders;

import java.util.LinkedHashMap;
import java.awt.Image;
import org.bukkit.map.MapPalette;
import com.loohp.imageframe.utils.dithering.FloydSteinbergDithering;
import java.util.Collections;
import java.awt.image.BufferedImage;
import java.util.function.Function;
import java.util.Map;

public class DitheringType
{
    private static final Map<String, DitheringType> REGISTERED_TYPES;
    public static final DitheringType NEAREST_COLOR;
    public static final DitheringType FLOYD_STEINBERG;
    private final String name;
    private final Function<BufferedImage, byte[]> applyDithering;
    
    public static DitheringType register(final DitheringType ditheringType) {
        DitheringType.REGISTERED_TYPES.put(ditheringType.getName(), ditheringType);
        return ditheringType;
    }
    
    public static Map<String, DitheringType> values() {
        return Collections.unmodifiableMap((Map<? extends String, ? extends DitheringType>)DitheringType.REGISTERED_TYPES);
    }
    
    public static DitheringType fromName(final String name) {
        return DitheringType.REGISTERED_TYPES.getOrDefault(name, DitheringType.NEAREST_COLOR);
    }
    
    public static DitheringType fromNameOrNull(final String name) {
        return DitheringType.REGISTERED_TYPES.get(name);
    }
    
    public DitheringType(final String name, final Function<BufferedImage, byte[]> applyDithering) {
        this.name = name;
        this.applyDithering = applyDithering;
    }
    
    public String getName() {
        return this.name;
    }
    
    public byte[] applyDithering(final BufferedImage image) {
        return this.applyDithering.apply(image);
    }
    
    static {
        REGISTERED_TYPES = new LinkedHashMap<String, DitheringType>();
        NEAREST_COLOR = register(new DitheringType("nearest-color", image -> MapPalette.imageToBytes((Image)image)));
        FLOYD_STEINBERG = register(new DitheringType("floyd-steinberg", image -> FloydSteinbergDithering.floydSteinbergDithering(image)));
    }
}
