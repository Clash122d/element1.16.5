// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_18_R2.util;

import net.minecraft.SharedConstants;
import net.minecraft.stats.Statistic;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.server.level.EntityPlayer;
import com.mojang.datafixers.DataFixer;
import net.minecraft.server.MinecraftServer;
import net.citizensnpcs.api.CitizensAPI;
import net.minecraft.stats.ServerStatisticManager;

public class EmptyServerStatsCounter extends ServerStatisticManager
{
    public EmptyServerStatsCounter() {
        super((MinecraftServer)null, CitizensAPI.getDataFolder());
    }
    
    public void c() {
    }
    
    public void a(final DataFixer datafixer, final String s) {
    }
    
    public void a() {
    }
    
    public void a(final EntityPlayer entityplayer) {
    }
    
    public void a(final EntityHuman entityhuman, final Statistic<?> statistic, final int i) {
    }
    
    protected String b() {
        return "{\"stats\":{},\"DataVersion\":" + (Object)SharedConstants.b().getWorldVersion() + "}";
    }
}
