// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.citizensnpcs.util.NMS;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.level.EntityPlayer;
import java.io.File;
import net.minecraft.server.AdvancementDataWorld;
import net.minecraft.server.players.PlayerList;
import com.mojang.datafixers.DataFixer;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.AdvancementDataPlayer;

public class EmptyAdvancementDataPlayer extends AdvancementDataPlayer
{
    private static final MethodHandle I;
    private static final MethodHandle J;
    private static final MethodHandle K;
    
    public EmptyAdvancementDataPlayer(final DataFixer datafixer, final PlayerList playerlist, final AdvancementDataWorld advancementdataworld, final File file, final EntityPlayer entityplayer) {
        super(datafixer, playerlist, advancementdataworld, CitizensAPI.getDataFolder(), entityplayer);
        this.b();
    }
    
    public boolean a(final Advancement advancement, final String s) {
        return false;
    }
    
    public void b(final EntityPlayer entityplayer) {
    }
    
    public AdvancementProgress b(final Advancement advancement) {
        return new AdvancementProgress();
    }
    
    public boolean b(final Advancement advancement, final String s) {
        return false;
    }
    
    public void b() {
        clear(this);
    }
    
    public void a(final EntityPlayer entityplayer) {
    }
    
    public void a(final Advancement advancement) {
    }
    
    public void a() {
    }
    
    public static void clear(final AdvancementDataPlayer data) {
        data.a();
        data.h.clear();
        try {
            EmptyAdvancementDataPlayer.I.invoke(data).clear();
            EmptyAdvancementDataPlayer.J.invoke(data).clear();
            EmptyAdvancementDataPlayer.K.invoke(data).clear();
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    static {
        I = NMS.getGetter(AdvancementDataPlayer.class, "i");
        J = NMS.getGetter(AdvancementDataPlayer.class, "j");
        K = NMS.getGetter(AdvancementDataPlayer.class, "k");
    }
}
