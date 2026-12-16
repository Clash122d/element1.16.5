// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.nms.v1_12_R1.network;

import net.minecraft.server.v1_12_R1.Packet;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.NetworkManager;
import net.minecraft.server.v1_12_R1.MinecraftServer;
import net.minecraft.server.v1_12_R1.PlayerConnection;

public class EmptyNetHandler extends PlayerConnection
{
    public EmptyNetHandler(final MinecraftServer minecraftServer, final NetworkManager networkManager, final EntityPlayer entityPlayer) {
        super(minecraftServer, networkManager, entityPlayer);
    }
    
    public void sendPacket(final Packet<?> packet) {
    }
}
