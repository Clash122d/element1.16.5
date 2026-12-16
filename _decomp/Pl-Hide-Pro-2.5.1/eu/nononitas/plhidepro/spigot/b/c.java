// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import com.mojang.brigadier.tree.RootCommandNode;
import com.comphenix.protocol.events.PacketContainer;
import com.comphenix.protocol.PacketType;
import eu.nononitas.plhidepro.b.b;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.core.IRegistryCustom;
import net.minecraft.network.protocol.game.PacketPlayOutCommands;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import com.comphenix.protocol.events.PacketEvent;

public class c
{
    public void a(final PacketEvent packetEvent, final PlHidePlayer plHidePlayer) {
        final RootCommandNode a = ((PacketPlayOutCommands)packetEvent.getPacket().getHandle()).a(new CommandBuildContext((IRegistryCustom)IRegistryCustom.d.get()));
        b.a(a, plHidePlayer);
        packetEvent.setPacket(new PacketContainer(PacketType.Play.Server.COMMANDS, (Object)new PacketPlayOutCommands(a)));
    }
}
