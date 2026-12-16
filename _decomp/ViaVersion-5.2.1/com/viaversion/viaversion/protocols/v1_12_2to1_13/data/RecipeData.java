// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.protocols.v1_12_2to1_13.data;

import com.viaversion.viaversion.api.minecraft.item.DataItem;
import java.io.InputStream;
import java.io.IOException;
import java.io.Reader;
import com.viaversion.viaversion.libs.gson.reflect.TypeToken;
import com.viaversion.viaversion.util.GsonUtil;
import java.io.InputStreamReader;
import java.util.Map;

public final class RecipeData
{
    public static Map<String, Recipe> recipes;
    
    public static void init() {
        final InputStream stream = MappingData1_13.class.getClassLoader().getResourceAsStream("assets/viaversion/data/itemrecipes1_12_2to1_13.json");
        try (final InputStreamReader reader = new InputStreamReader(stream)) {
            RecipeData.recipes = GsonUtil.getGson().fromJson(reader, new TypeToken<Map<String, Recipe>>() {}.getType());
        }
        catch (final IOException e) {
            throw new RuntimeException(e);
        }
    }
    
    record Recipe(String type, String group, int width, int height, float experience, int cookingTime, DataItem[] ingredient, DataItem[][] ingredients, DataItem result) {}
}
