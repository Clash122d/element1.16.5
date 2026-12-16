// 
// Decompiled by Procyon v0.6.0
// 

package net.minelink.ctplus.v1_16_R3;

import net.minecraft.server.v1_16_R3.PacketPlayInCustomPayload;
import net.minecraft.server.v1_16_R3.PacketPlayInSettings;
import net.minecraft.server.v1_16_R3.PacketPlayInTabComplete;
import net.minecraft.server.v1_16_R3.PacketPlayInAbilities;
import net.minecraft.server.v1_16_R3.PacketPlayInKeepAlive;
import net.minecraft.server.v1_16_R3.PacketPlayInUpdateSign;
import net.minecraft.server.v1_16_R3.PacketPlayInTransaction;
import net.minecraft.server.v1_16_R3.PacketPlayInSetCreativeSlot;
import net.minecraft.server.v1_16_R3.PacketPlayInEnchantItem;
import net.minecraft.server.v1_16_R3.PacketPlayInWindowClick;
import net.minecraft.server.v1_16_R3.PacketPlayInCloseWindow;
import net.minecraft.server.v1_16_R3.PacketPlayInClientCommand;
import net.minecraft.server.v1_16_R3.PacketPlayInUseEntity;
import net.minecraft.server.v1_16_R3.PacketPlayInEntityAction;
import net.minecraft.server.v1_16_R3.PacketPlayInArmAnimation;
import net.minecraft.server.v1_16_R3.PacketPlayInChat;
import net.minecraft.server.v1_16_R3.PacketPlayInHeldItemSlot;
import net.minecraft.server.v1_16_R3.Packet;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import net.minecraft.server.v1_16_R3.PacketPlayInResourcePackStatus;
import net.minecraft.server.v1_16_R3.PacketPlayInSpectate;
import net.minecraft.server.v1_16_R3.PacketPlayInBlockPlace;
import net.minecraft.server.v1_16_R3.PacketPlayInBlockDig;
import net.minecraft.server.v1_16_R3.PacketPlayInFlying;
import net.minecraft.server.v1_16_R3.PacketPlayInSteerVehicle;
import net.minecraft.server.v1_16_R3.NetworkManager;
import net.minecraft.server.v1_16_R3.MinecraftServer;
import net.minecraft.server.v1_16_R3.EntityPlayer;
import net.minecraft.server.v1_16_R3.PlayerConnection;

public final class NpcPlayerConnection extends PlayerConnection
{
    public NpcPlayerConnection(final EntityPlayer entityplayer) {
        super(MinecraftServer.getServer(), (NetworkManager)new NpcNetworkManager(), entityplayer);
    }
    
    public void disconnect(final String s) {
    }
    
    public void a(final PacketPlayInSteerVehicle packetplayinsteervehicle) {
    }
    
    public void a(final PacketPlayInFlying packetplayinflying) {
    }
    
    public void a(final PacketPlayInBlockDig packetplayinblockdig) {
    }
    
    public void a(final PacketPlayInBlockPlace packetplayinblockplace) {
    }
    
    public void a(final PacketPlayInSpectate packetplayinspectate) {
    }
    
    public void a(final PacketPlayInResourcePackStatus packetplayinresourcepackstatus) {
    }
    
    public void a(final IChatBaseComponent ichatbasecomponent) {
    }
    
    public void sendPacket(final Packet packet) {
    }
    
    public void a(final PacketPlayInHeldItemSlot packetplayinhelditemslot) {
    }
    
    public void a(final PacketPlayInChat packetplayinchat) {
    }
    
    public void chat(final String s, final boolean async) {
    }
    
    public void a(final PacketPlayInArmAnimation packetplayinarmanimation) {
    }
    
    public void a(final PacketPlayInEntityAction packetplayinentityaction) {
    }
    
    public void a(final PacketPlayInUseEntity packetplayinuseentity) {
    }
    
    public void a(final PacketPlayInClientCommand packetplayinclientcommand) {
    }
    
    public void a(final PacketPlayInCloseWindow packetplayinclosewindow) {
    }
    
    public void a(final PacketPlayInWindowClick packetplayinwindowclick) {
    }
    
    public void a(final PacketPlayInEnchantItem packetplayinenchantitem) {
    }
    
    public void a(final PacketPlayInSetCreativeSlot packetplayinsetcreativeslot) {
    }
    
    public void a(final PacketPlayInTransaction packetplayintransaction) {
    }
    
    public void a(final PacketPlayInUpdateSign packetplayinupdatesign) {
    }
    
    public void a(final PacketPlayInKeepAlive packetplayinkeepalive) {
    }
    
    public void a(final PacketPlayInAbilities packetplayinabilities) {
    }
    
    public void a(final PacketPlayInTabComplete packetplayintabcomplete) {
    }
    
    public void a(final PacketPlayInSettings packetplayinsettings) {
    }
    
    public void a(final PacketPlayInCustomPayload packetplayincustompayload) {
    }
}
