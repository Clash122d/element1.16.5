// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.util;

import java.util.Set;
import net.citizensnpcs.util.NMS;
import java.util.Map;
import java.util.Iterator;
import net.minecraft.advancements.AdvancementProgress;
import net.minecraft.advancements.Advancement;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.server.level.EntityPlayer;
import java.io.File;
import net.minecraft.server.AdvancementDataWorld;
import net.minecraft.server.players.PlayerList;
import com.mojang.datafixers.DataFixer;
import java.util.List;
import java.lang.invoke.MethodHandle;
import net.minecraft.server.AdvancementDataPlayer;

public class EmptyAdvancementDataPlayer extends AdvancementDataPlayer
{
    private static final MethodHandle PROGRESS;
    private static final List<MethodHandle> SETS;
    
    public EmptyAdvancementDataPlayer(final DataFixer datafixer, final PlayerList playerlist, final AdvancementDataWorld advancementdataworld, final File file, final EntityPlayer entityplayer) {
        super(datafixer, playerlist, advancementdataworld, CitizensAPI.getDataFolder().toPath(), entityplayer);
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
        try {
            EmptyAdvancementDataPlayer.PROGRESS.invoke(data).clear();
            for (final MethodHandle handle : EmptyAdvancementDataPlayer.SETS) {
                handle.invoke(data).clear();
            }
        }
        catch (final Throwable e) {
            e.printStackTrace();
        }
    }
    
    static {
        PROGRESS = NMS.getFirstGetter(AdvancementDataPlayer.class, Map.class);
        SETS = NMS.getFieldsOfType(AdvancementDataPlayer.class, Set.class);
    }
}
