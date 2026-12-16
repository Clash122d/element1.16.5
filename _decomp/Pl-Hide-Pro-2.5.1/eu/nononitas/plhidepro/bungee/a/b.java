// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.bungee.a;

import eu.nononitas.plhidepro.api.group.GroupMode;
import eu.nononitas.plhidepro.api.event.EventManager;
import net.md_5.bungee.protocol.packet.Commands;
import dev.simplix.protocolize.api.Protocolize;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.event.SetGroupEvent;
import eu.nononitas.plhidepro.api.PlHideAPI;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.api.group.Group;
import net.md_5.bungee.api.connection.ProxiedPlayer;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public class b implements PlHidePlayer
{
    private final ProxiedPlayer a;
    private Group b;
    private RootCommandNode<?> c;
    
    public b(final ProxiedPlayer a) {
        this.a = a;
        this.updateGroup();
    }
    
    @Override
    public <P> P getHandle() {
        return (P)this.a;
    }
    
    @Override
    public Group getGroup() {
        return this.b;
    }
    
    @Override
    public void updateGroup() {
        final EventManager eventManager = PlHideAPI.getEventManager();
        final SetGroupEvent setGroupEvent = new SetGroupEvent(this, eu.nononitas.plhidepro.bungee.a.a.a(this));
        eventManager.executeEvent(setGroupEvent);
        this.b = setGroupEvent.getGroup();
        if (this.c != null) {
            Protocolize.playerProvider().player(this.a.getUniqueId()).sendPacket((Object)new Commands((RootCommandNode)this.c));
        }
    }
    
    @Override
    public GroupMode getGroupModeCommands() {
        return this.a.hasPermission("plhide.blacklist.commands") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
    }
    
    @Override
    public GroupMode getGroupModeTabcomplete() {
        return this.a.hasPermission("plhide.blacklist.tabcomplete") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
    }
    
    public void a(final RootCommandNode<?> c) {
        this.c = c;
    }
    
    public RootCommandNode<?> a() {
        return this.c;
    }
    
    @Override
    public boolean unblockPluginNamedCommandsExecution() {
        return this.a.hasPermission("plhide.unblock-plugin-named-commands.execution");
    }
    
    @Override
    public boolean unblockPluginNamedCommandsTabcomplete() {
        return this.a.hasPermission("plhide.unblock-plugin-named-commands.tabcomplete");
    }
}
