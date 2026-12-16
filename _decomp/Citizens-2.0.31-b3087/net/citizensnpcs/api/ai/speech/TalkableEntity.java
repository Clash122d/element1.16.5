// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech;

import net.citizensnpcs.api.ai.speech.event.SpeechTargetedEvent;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.ai.speech.event.SpeechBystanderEvent;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.entity.Entity;

public class TalkableEntity implements Talkable
{
    private final Entity entity;
    
    public TalkableEntity(final Entity entity) {
        this.entity = entity;
    }
    
    public TalkableEntity(final NPC npc) {
        this.entity = npc.getEntity();
    }
    
    @Override
    public int compareTo(final Object o) {
        if (!(o instanceof Entity)) {
            return -1;
        }
        if (CitizensAPI.getNPCRegistry().isNPC((Entity)o) && CitizensAPI.getNPCRegistry().isNPC(this.entity) && CitizensAPI.getNPCRegistry().getNPC((Entity)o).getUniqueId().equals(CitizensAPI.getNPCRegistry().getNPC(this.entity).getUniqueId())) {
            return 0;
        }
        if (this.entity.equals(o)) {
            return 0;
        }
        return 1;
    }
    
    @Override
    public Entity getEntity() {
        return this.entity;
    }
    
    @Override
    public String getName() {
        if (CitizensAPI.getNPCRegistry().isNPC(this.entity)) {
            return CitizensAPI.getNPCRegistry().getNPC(this.entity).getFullName();
        }
        if (this.entity instanceof Player) {
            return ((Player)this.entity).getName();
        }
        return this.entity.getType().name().replace("_", " ");
    }
    
    private void talk(final NPC npc, final String message) {
        if (!CitizensAPI.getNPCRegistry().isNPC(this.entity)) {
            Messaging.sendWithNPCColorless((CommandSender)this.entity, message, npc);
        }
    }
    
    @Override
    public void talkNear(final SpeechContext context, final String text) {
        final SpeechBystanderEvent event = new SpeechBystanderEvent(this, context, text);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getContext().getTalker().getEntity());
        this.talk(npc, event.getMessage());
    }
    
    @Override
    public void talkTo(final SpeechContext context, final String text) {
        final SpeechTargetedEvent event = new SpeechTargetedEvent(this, context, text);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        final NPC npc = CitizensAPI.getNPCRegistry().getNPC(event.getContext().getTalker().getEntity());
        this.talk(npc, event.getMessage());
    }
}
