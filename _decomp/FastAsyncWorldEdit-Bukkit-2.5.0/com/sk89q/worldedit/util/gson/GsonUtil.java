// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.gson;

import com.sk89q.worldedit.math.BlockVector3;
import java.lang.reflect.Type;
import com.sk89q.worldedit.math.Vector3;
import com.google.gson.GsonBuilder;
import com.google.gson.Gson;

public final class GsonUtil
{
    private static final Gson gson;
    
    private GsonUtil() {
    }
    
    public static GsonBuilder createBuilder() {
        final GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter((Type)Vector3.class, (Object)new VectorAdapter());
        gsonBuilder.registerTypeAdapter((Type)BlockVector3.class, (Object)new BlockVectorAdapter());
        return gsonBuilder;
    }
    
    public static String stringValue(final String s) {
        return GsonUtil.gson.toJson((Object)s);
    }
    
    static {
        gson = new Gson();
    }
}
