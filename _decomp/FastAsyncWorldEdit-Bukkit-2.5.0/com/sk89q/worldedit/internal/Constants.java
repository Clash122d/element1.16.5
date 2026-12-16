// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal;

import java.util.Collections;
import java.util.Arrays;
import java.util.List;

public final class Constants
{
    public static final List<String> NO_COPY_ENTITY_NBT_FIELDS;
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static final int DATA_VERSION_MC_1_13 = 1519;
    @Deprecated(forRemoval = true, since = "2.0.0")
    public static final int DATA_VERSION_MC_1_13_2 = 1631;
    public static final int DATA_VERSION_MC_1_15 = 2225;
    public static final int DATA_VERSION_MC_1_16 = 2566;
    public static final int DATA_VERSION_MC_1_17 = 2724;
    public static final int DATA_VERSION_MC_1_18 = 2860;
    public static final int DATA_VERSION_MC_1_19 = 3105;
    
    private Constants() {
    }
    
    static {
        NO_COPY_ENTITY_NBT_FIELDS = Collections.unmodifiableList((List<? extends String>)Arrays.asList("UUIDLeast", "UUIDMost", "UUID", "WorldUUIDLeast", "WorldUUIDMost", "PersistentIDMSB", "PersistentIDLSB"));
    }
}
