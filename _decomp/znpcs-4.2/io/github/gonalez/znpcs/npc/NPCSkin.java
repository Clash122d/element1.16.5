// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc;

import io.github.gonalez.znpcs.utility.Utils;
import io.github.gonalez.znpcs.skin.SkinFetcherBuilder;
import io.github.gonalez.znpcs.skin.SkinFetcherResult;

public class NPCSkin
{
    private static final String[] EMPTY_ARRAY;
    private static final int LAYER_INDEX;
    private final String texture;
    private final String signature;
    
    protected NPCSkin(final String... values) {
        if (values.length < 1) {
            throw new IllegalArgumentException("Length cannot be zero or negative.");
        }
        this.texture = values[0];
        this.signature = values[1];
    }
    
    public String getTexture() {
        return this.texture;
    }
    
    public String getSignature() {
        return this.signature;
    }
    
    public int getLayerIndex() {
        return NPCSkin.LAYER_INDEX;
    }
    
    public static NPCSkin forValues(final String... values) {
        return new NPCSkin((values.length > 0) ? values : NPCSkin.EMPTY_ARRAY);
    }
    
    public static void forName(final String skin, final SkinFetcherResult skinFetcherResult) {
        SkinFetcherBuilder.withName(skin).toSkinFetcher().doReadSkin(skinFetcherResult);
    }
    
    static {
        EMPTY_ARRAY = new String[] { "", "" };
        LAYER_INDEX = SkinLayerValues.findLayerByVersion();
    }
    
    enum SkinLayerValues
    {
        V8(8, 12), 
        V9(10, 13), 
        V14(14, 15), 
        V16(15, 16), 
        V17(17, 17), 
        V18(18, 17);
        
        final int minVersion;
        final int layerValue;
        
        private SkinLayerValues(final int minVersion, final int layerValue) {
            this.minVersion = minVersion;
            this.layerValue = layerValue;
        }
        
        static int findLayerByVersion() {
            int value = SkinLayerValues.V8.layerValue;
            for (final SkinLayerValues skinLayerValue : values()) {
                if (Utils.BUKKIT_VERSION >= skinLayerValue.minVersion) {
                    value = skinLayerValue.layerValue;
                }
            }
            return value;
        }
    }
}
