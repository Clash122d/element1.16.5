// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.util;

import net.citizensnpcs.util.NMS;
import net.minecraft.server.v1_16_R3.AdvancementProgress;
import net.minecraft.server.v1_16_R3.Advancement;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import java.io.File;
import net.minecraft.server.v1_16_R3.AdvancementDataWorld;
import net.minecraft.server.v1_16_R3.PlayerList;
import com.mojang.datafixers.DataFixer;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.v1_16_R3.AdvancementDataPlayer;

public class EmptyAdvancementDataPlayer extends AdvancementDataPlayer
{
    private static final MethodHandle H;
    private static final MethodHandle I;
    private static final MethodHandle J;
    
    public EmptyAdvancementDataPlayer(final DataFixer datafixer, final PlayerList playerlist, final AdvancementDataWorld advancementdataworld, final File file, final EntityPlayer entityplayer) {
        super(datafixer, playerlist, advancementdataworld, CitizensAPI.getDataFolder(), entityplayer);
        this.b();
    }
    
    public void a() {
    }
    
    public void a(final Advancement advancement) {
    }
    
    public void a(final EntityPlayer entityplayer) {
    }
    
    public void b() {
        clear(this);
    }
    
    public void b(final EntityPlayer entityplayer) {
    }
    
    public AdvancementProgress getProgress(final Advancement advancement) {
        return new AdvancementProgress();
    }
    
    public boolean grantCriteria(final Advancement advancement, final String s) {
        return false;
    }
    
    public boolean revokeCritera(final Advancement advancement, final String s) {
        return false;
    }
    
    public static void clear(final AdvancementDataPlayer data) {
        data.a();
        data.data.clear();
        try {
            EmptyAdvancementDataPlayer.H.invoke(data).clear();
            EmptyAdvancementDataPlayer.I.invoke(data).clear();
            EmptyAdvancementDataPlayer.J.invoke(data).clear();
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    static {
        H = NMS.getGetter(AdvancementDataPlayer.class, "h");
        I = NMS.getGetter(AdvancementDataPlayer.class, "i");
        J = NMS.getGetter(AdvancementDataPlayer.class, "j");
    }
}
