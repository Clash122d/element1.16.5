// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.a;

import eu.nononitas.plhidepro.api.group.GroupMode;
import eu.nononitas.plhidepro.api.event.EventManager;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.event.SetGroupEvent;
import eu.nononitas.plhidepro.api.PlHideAPI;
import eu.nononitas.plhidepro.api.group.Group;
import org.bukkit.entity.Player;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public class a implements PlHidePlayer
{
    private final Player a;
    private Group b;
    
    public a(final Player a) {
        this.a = a;
        final EventManager eventManager = PlHideAPI.getEventManager();
        final SetGroupEvent setGroupEvent = new SetGroupEvent(this, eu.nononitas.plhidepro.spigot.a.b.a(this));
        eventManager.executeEvent(setGroupEvent);
        this.b = setGroupEvent.getGroup();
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
        final SetGroupEvent setGroupEvent = new SetGroupEvent(this, eu.nononitas.plhidepro.spigot.a.b.a(this));
        eventManager.executeEvent(setGroupEvent);
        this.b = setGroupEvent.getGroup();
        this.a.updateCommands();
    }
    
    @Override
    public GroupMode getGroupModeCommands() {
        return this.a.hasPermission("plhide.blacklist.commands") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
    }
    
    @Override
    public GroupMode getGroupModeTabcomplete() {
        return this.a.hasPermission("plhide.blacklist.tabcomplete") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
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
