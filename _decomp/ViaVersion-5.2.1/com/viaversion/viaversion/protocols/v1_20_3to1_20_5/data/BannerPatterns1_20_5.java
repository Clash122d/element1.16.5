// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_20_3to1_20_5.data;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import com.viaversion.viaversion.util.KeyMappings;

public final class BannerPatterns1_20_5
{
    public static final KeyMappings PATTERNS;
    private static final Map<String, String> PATTERN_IDS;
    
    public static String idToKey(final int id) {
        return BannerPatterns1_20_5.PATTERNS.idToKey(id);
    }
    
    public static int keyToId(final String pattern) {
        return BannerPatterns1_20_5.PATTERNS.keyToId(pattern);
    }
    
    public static String compactToFullId(final String compactId) {
        return BannerPatterns1_20_5.PATTERN_IDS.get(compactId);
    }
    
    public static String fullIdToCompact(final String fullId) {
        for (final Map.Entry<String, String> entry : BannerPatterns1_20_5.PATTERN_IDS.entrySet()) {
            if (entry.getValue().equals(fullId)) {
                return entry.getKey();
            }
        }
        return null;
    }
    
    public static String[] keys() {
        return BannerPatterns1_20_5.PATTERNS.keys();
    }
    
    static {
        PATTERNS = new KeyMappings(new String[] { "base", "square_bottom_left", "square_bottom_right", "square_top_left", "square_top_right", "stripe_bottom", "stripe_top", "stripe_left", "stripe_right", "stripe_center", "stripe_middle", "stripe_downright", "stripe_downleft", "small_stripes", "cross", "straight_cross", "triangle_bottom", "triangle_top", "triangles_bottom", "triangles_top", "diagonal_left", "diagonal_up_right", "diagonal_up_left", "diagonal_right", "circle", "rhombus", "half_vertical", "half_horizontal", "half_vertical_right", "half_horizontal_bottom", "border", "curly_border", "gradient", "gradient_up", "bricks", "globe", "creeper", "skull", "flower", "mojang", "piglin", "flow", "guster" });
        (PATTERN_IDS = new HashMap<String, String>()).put("b", "base");
        BannerPatterns1_20_5.PATTERN_IDS.put("bl", "square_bottom_left");
        BannerPatterns1_20_5.PATTERN_IDS.put("br", "square_bottom_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("tl", "square_top_left");
        BannerPatterns1_20_5.PATTERN_IDS.put("tr", "square_top_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("bs", "stripe_bottom");
        BannerPatterns1_20_5.PATTERN_IDS.put("ts", "stripe_top");
        BannerPatterns1_20_5.PATTERN_IDS.put("ls", "stripe_left");
        BannerPatterns1_20_5.PATTERN_IDS.put("rs", "stripe_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("cs", "stripe_center");
        BannerPatterns1_20_5.PATTERN_IDS.put("ms", "stripe_middle");
        BannerPatterns1_20_5.PATTERN_IDS.put("drs", "stripe_downright");
        BannerPatterns1_20_5.PATTERN_IDS.put("dls", "stripe_downleft");
        BannerPatterns1_20_5.PATTERN_IDS.put("ss", "small_stripes");
        BannerPatterns1_20_5.PATTERN_IDS.put("cr", "cross");
        BannerPatterns1_20_5.PATTERN_IDS.put("sc", "straight_cross");
        BannerPatterns1_20_5.PATTERN_IDS.put("bt", "triangle_bottom");
        BannerPatterns1_20_5.PATTERN_IDS.put("tt", "triangle_top");
        BannerPatterns1_20_5.PATTERN_IDS.put("bts", "triangles_bottom");
        BannerPatterns1_20_5.PATTERN_IDS.put("tts", "triangles_top");
        BannerPatterns1_20_5.PATTERN_IDS.put("ld", "diagonal_left");
        BannerPatterns1_20_5.PATTERN_IDS.put("rd", "diagonal_up_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("lud", "diagonal_up_left");
        BannerPatterns1_20_5.PATTERN_IDS.put("rud", "diagonal_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("mc", "circle");
        BannerPatterns1_20_5.PATTERN_IDS.put("mr", "rhombus");
        BannerPatterns1_20_5.PATTERN_IDS.put("vh", "half_vertical");
        BannerPatterns1_20_5.PATTERN_IDS.put("hh", "half_horizontal");
        BannerPatterns1_20_5.PATTERN_IDS.put("vhr", "half_vertical_right");
        BannerPatterns1_20_5.PATTERN_IDS.put("hhb", "half_horizontal_bottom");
        BannerPatterns1_20_5.PATTERN_IDS.put("bo", "border");
        BannerPatterns1_20_5.PATTERN_IDS.put("cbo", "curly_border");
        BannerPatterns1_20_5.PATTERN_IDS.put("gra", "gradient");
        BannerPatterns1_20_5.PATTERN_IDS.put("gru", "gradient_up");
        BannerPatterns1_20_5.PATTERN_IDS.put("bri", "bricks");
        BannerPatterns1_20_5.PATTERN_IDS.put("glb", "globe");
        BannerPatterns1_20_5.PATTERN_IDS.put("cre", "creeper");
        BannerPatterns1_20_5.PATTERN_IDS.put("sku", "skull");
        BannerPatterns1_20_5.PATTERN_IDS.put("flo", "flower");
        BannerPatterns1_20_5.PATTERN_IDS.put("moj", "mojang");
        BannerPatterns1_20_5.PATTERN_IDS.put("pig", "piglin");
    }
}
