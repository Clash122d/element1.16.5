// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.velocity.a;

import eu.nononitas.plhidepro.api.group.GroupMode;
import java.lang.reflect.Field;
import eu.nononitas.plhidepro.api.event.EventManager;
import com.velocitypowered.proxy.protocol.packet.AvailableCommands;
import com.velocitypowered.proxy.connection.client.ConnectedPlayer;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.api.event.Event;
import eu.nononitas.plhidepro.api.event.SetGroupEvent;
import eu.nononitas.plhidepro.api.PlHideAPI;
import eu.nononitas.plhidepro.velocity.PlHideProVelocity;
import com.mojang.brigadier.tree.RootCommandNode;
import eu.nononitas.plhidepro.velocity.c.c;
import eu.nononitas.plhidepro.api.group.Group;
import com.velocitypowered.api.proxy.Player;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;

public class a implements PlHidePlayer
{
    private final Player a;
    private Group b;
    private final boolean c;
    private c d;
    private RootCommandNode<?> e;
    
    public a(final Player a) {
        this.c = PlHideProVelocity.b().getPluginManager().isLoaded("luckperms");
        this.a = a;
        if (this.c) {
            this.d = new c(a);
        }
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
        final SetGroupEvent setGroupEvent = new SetGroupEvent(this, eu.nononitas.plhidepro.velocity.a.b.a(this));
        eventManager.executeEvent(setGroupEvent);
        this.b = setGroupEvent.getGroup();
        if (this.e != null) {
            final RootCommandNode<?> a = PlHidePro.a(this.e);
            eu.nononitas.plhidepro.b.b.a(a, this);
            final ConnectedPlayer connectedPlayer = (ConnectedPlayer)this.a;
            final AvailableCommands obj = new AvailableCommands();
            try {
                final Field declaredField = obj.getClass().getDeclaredField("rootNode");
                declaredField.setAccessible(true);
                declaredField.set(obj, a);
            }
            catch (final NoSuchFieldException | IllegalAccessException ex) {
                ((Throwable)ex).printStackTrace();
            }
            connectedPlayer.getConnection().write((Object)obj);
        }
    }
    
    @Override
    public GroupMode getGroupModeCommands() {
        return this.a("plhide.blacklist.commands") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
    }
    
    @Override
    public GroupMode getGroupModeTabcomplete() {
        return this.a("plhide.blacklist.tabcomplete") ? GroupMode.BLACKLIST : GroupMode.WHITELIST;
    }
    
    public void a(final RootCommandNode<?> e) {
        this.e = e;
    }
    
    public RootCommandNode<?> a() {
        return this.e;
    }
    
    @Override
    public boolean unblockPluginNamedCommandsExecution() {
        return this.a("plhide.unblock-plugin-named-commands.execution");
    }
    
    @Override
    public boolean unblockPluginNamedCommandsTabcomplete() {
        return this.a("plhide.unblock-plugin-named-commands.tabcomplete");
    }
    
    public boolean a(final String s) {
        if (!this.c) {
            return this.a.hasPermission(s);
        }
        return this.d.a(s);
    }
}
