// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_19_R3.network;

import net.minecraft.network.protocol.Packet;
import net.minecraft.server.level.EntityPlayer;
import net.minecraft.network.NetworkManager;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.network.PlayerConnection;

public class EmptyNetHandler extends PlayerConnection
{
    public EmptyNetHandler(final MinecraftServer minecraftServer, final NetworkManager networkManager, final EntityPlayer entityPlayer) {
        super(minecraftServer, networkManager, entityPlayer);
    }
    
    public void a(final Packet<?> packet) {
    }
}
