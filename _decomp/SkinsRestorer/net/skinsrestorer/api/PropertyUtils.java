// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import net.skinsrestorer.api.model.MojangProfileResponse;
import net.skinsrestorer.api.model.MojangProfileTextureMeta;
import net.skinsrestorer.api.property.SkinVariant;
import net.skinsrestorer.shadow.jbannotations.NotNull;
import net.skinsrestorer.api.property.SkinProperty;
import net.skinsrestorer.shadow.google.gson.Gson;

public class PropertyUtils
{
    private static final Gson GSON;
    
    public static String getSkinTextureUrl(@NotNull final SkinProperty property) {
        return getSkinProfileData(property).getTextures().getSKIN().getUrl();
    }
    
    public static SkinVariant getSkinVariant(@NotNull final SkinProperty property) {
        final MojangProfileTextureMeta meta = getSkinProfileData(property).getTextures().getSKIN().getMetadata();
        if (meta == null) {
            return SkinVariant.CLASSIC;
        }
        return meta.getModel().equalsIgnoreCase("slim") ? SkinVariant.SLIM : SkinVariant.CLASSIC;
    }
    
    public static String getSkinTextureUrlStripped(@NotNull final SkinProperty property) {
        return getSkinProfileData(property).getTextures().getSKIN().getStrippedUrl();
    }
    
    public static MojangProfileResponse getSkinProfileData(@NotNull final SkinProperty property) {
        final String decodedString = new String(Base64.getDecoder().decode(property.getValue()), StandardCharsets.UTF_8);
        return PropertyUtils.GSON.fromJson(decodedString, MojangProfileResponse.class);
    }
    
    static {
        GSON = new Gson();
    }
}
