// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.util;

import net.citizensnpcs.util.NMS;
import java.util.Set;
import net.minecraft.server.v1_12_R1.AdvancementProgress;
import net.minecraft.server.v1_12_R1.Advancement;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import java.io.File;
import net.minecraft.server.v1_12_R1.MinecraftServer;
import java.lang.reflect.Field;
import net.minecraft.server.v1_12_R1.AdvancementDataPlayer;

public class EmptyAdvancementDataPlayer extends AdvancementDataPlayer
{
    private static final Field G;
    private static final Field H;
    private static final Field I;
    
    public EmptyAdvancementDataPlayer(final MinecraftServer minecraftserver, final File file, final EntityPlayer entityplayer) {
        super(minecraftserver, CitizensAPI.getDataFolder(), entityplayer);
        this.b();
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
    
    public void c() {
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
            ((Set)EmptyAdvancementDataPlayer.G.get(data)).clear();
            ((Set)EmptyAdvancementDataPlayer.H.get(data)).clear();
            ((Set)EmptyAdvancementDataPlayer.I.get(data)).clear();
        }
        catch (final IllegalArgumentException e) {
            e.printStackTrace();
        }
        catch (final IllegalAccessException e2) {
            e2.printStackTrace();
        }
    }
    
    static {
        G = NMS.getField(AdvancementDataPlayer.class, "g");
        H = NMS.getField(AdvancementDataPlayer.class, "h");
        I = NMS.getField(AdvancementDataPlayer.class, "i");
    }
}
