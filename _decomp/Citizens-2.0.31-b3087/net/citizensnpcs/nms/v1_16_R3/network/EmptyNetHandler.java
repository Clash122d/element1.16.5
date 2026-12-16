// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_16_R3.network;

import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.NetworkManager;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.PlayerConnection;

public class EmptyNetHandler extends PlayerConnection
{
    public EmptyNetHandler(final MinecraftServer minecraftServer, final NetworkManager networkManager, final EntityPlayer entityPlayer) {
        super(minecraftServer, networkManager, entityPlayer);
    }
    
    public void sendPacket(final Packet<?> packet) {
    }
}
