// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.flags;

import com.sk89q.worldguard.protection.flags.BooleanFlag;
import com.sk89q.worldguard.protection.flags.CommandStringFlag;
import com.sk89q.worldguard.protection.flags.Flag;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\f
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005""" }, d2 = { "Lru/elementcraft/wgaddons/flags/Flags;", "", "<init>", "()V", "Companion", "element-wg-addons" })
public final class Flags
{
    @NotNull
    public static final Companion Companion;
    @NotNull
    private static final CustomSetFlag<String> CONSOLE_COMMAND_ON_ENTRY;
    @NotNull
    private static final CustomSetFlag<Boolean> BLOCK_CHORUS;
    
    public static final /* synthetic */ CustomSetFlag access$getCONSOLE_COMMAND_ON_ENTRY$cp() {
        return Flags.CONSOLE_COMMAND_ON_ENTRY;
    }
    
    public static final /* synthetic */ CustomSetFlag access$getBLOCK_CHORUS$cp() {
        return Flags.BLOCK_CHORUS;
    }
    
    static {
        Companion = new Companion(null);
        CONSOLE_COMMAND_ON_ENTRY = new CustomSetFlag<String>("console-command-on-entry", (com.sk89q.worldguard.protection.flags.Flag<String>)new CommandStringFlag((String)null));
        BLOCK_CHORUS = new CustomSetFlag<Boolean>("block-chorus", (com.sk89q.worldguard.protection.flags.Flag<Boolean>)new BooleanFlag((String)null));
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u000e
                                                       \u0002\b\u0004
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B	\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0004\u001a\u0010\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u00060\u00060\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\b\u0010	R\u001f\u0010
                                                       \u001a\u0010\u0012\f\u0012
                                                        \u0007*\u0004\u0018\u00010\u000b0\u000b0\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010	¨\u0006""" }, d2 = { "Lru/elementcraft/wgaddons/flags/Flags$Companion;", "", "<init>", "()V", "CONSOLE_COMMAND_ON_ENTRY", "Lru/elementcraft/wgaddons/flags/CustomSetFlag;", "", "kotlin.jvm.PlatformType", "getCONSOLE_COMMAND_ON_ENTRY", "()Lru/elementcraft/wgaddons/flags/CustomSetFlag;", "BLOCK_CHORUS", "", "getBLOCK_CHORUS", "element-wg-addons" })
    public static final class Companion
    {
        private Companion() {
        }
        
        @NotNull
        public final CustomSetFlag<String> getCONSOLE_COMMAND_ON_ENTRY() {
            return Flags.access$getCONSOLE_COMMAND_ON_ENTRY$cp();
        }
        
        @NotNull
        public final CustomSetFlag<Boolean> getBLOCK_CHORUS() {
            return Flags.access$getBLOCK_CHORUS$cp();
        }
    }
}
