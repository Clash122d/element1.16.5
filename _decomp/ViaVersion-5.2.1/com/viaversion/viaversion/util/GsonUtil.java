// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.util;

import com.viaversion.viaversion.libs.gson.GsonBuilder;
import com.viaversion.viaversion.libs.mcstructs.text.utils.JsonUtils;
import java.util.Comparator;
import com.viaversion.viaversion.libs.gson.JsonElement;
import com.viaversion.viaversion.libs.gson.Gson;

public final class GsonUtil
{
    private static final Gson GSON;
    
    public static Gson getGson() {
        return GsonUtil.GSON;
    }
    
    public static JsonElement sort(final JsonElement object) {
        return JsonUtils.sort(object, Comparator.naturalOrder());
    }
    
    static {
        GSON = new GsonBuilder().create();
    }
}
