// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.nbt;

import org.by1337.blib.nms.V1_21_4.nbt.ParseCompoundTagV214;
import org.by1337.blib.nms.V1_21_3.nbt.ParseCompoundTagV213;
import org.by1337.blib.nms.V1_21.nbt.ParseCompoundTagV211;
import org.by1337.blib.nms.V1_21.nbt.ParseCompoundTagV21;
import org.by1337.blib.nms.V1_20_6.nbt.ParseCompoundTagV206;
import org.by1337.blib.nms.v1_20_4.nbt.ParseCompoundTagV204;
import org.by1337.blib.nms.v1_20_2.nbt.ParseCompoundTagV202;
import org.by1337.blib.nms.v1_20_1.nbt.ParseCompoundTagV201;
import org.by1337.blib.nms.v1_19_4.nbt.ParseCompoundTagV194;
import org.by1337.blib.nms.v1_18_2.nbt.ParseCompoundTagV182;
import org.by1337.blib.nms.v1_17_1.nbt.ParseCompoundTagV171;
import org.by1337.blib.nms.v1_16_5.nbt.ParseCompoundTagV165;
import org.by1337.blib.util.Version;
import org.by1337.blib.nbt.ParseCompoundTag;

public class ParseCompoundTagManager
{
    private static final ParseCompoundTag parseCompoundTag;
    
    public static ParseCompoundTag get() {
        return ParseCompoundTagManager.parseCompoundTag;
    }
    
    static {
        parseCompoundTag = switch (Version.VERSION) {
            case V1_16_5 -> new ParseCompoundTagV165();
            case V1_17_1 -> new ParseCompoundTagV171();
            case V1_18_2 -> new ParseCompoundTagV182();
            case V1_19_4 -> new ParseCompoundTagV194();
            case V1_20_1 -> new ParseCompoundTagV201();
            case V1_20_2 -> new ParseCompoundTagV202();
            case V1_20_4,  V1_20_3 -> new ParseCompoundTagV204();
            case V1_20_5,  V1_20_6 -> new ParseCompoundTagV206();
            case V1_21 -> new ParseCompoundTagV21();
            case V1_21_1 -> new ParseCompoundTagV211();
            case V1_21_3 -> new ParseCompoundTagV213();
            case V1_21_4 -> new ParseCompoundTagV214();
            default -> throw new IllegalStateException("Unsupported version! use 1.16.5, 1.17.1, 1.18.2, 1.19.4, 1.20.x, 1.21.x. Version: '" + Version.VERSION.getVer() + "', GameVersion: '" + String.valueOf(Version.getGameVersion()));
        };
    }
}
