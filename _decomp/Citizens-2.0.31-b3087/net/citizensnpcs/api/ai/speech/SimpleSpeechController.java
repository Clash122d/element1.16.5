// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai.speech;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.ai.speech.event.NPCSpeechEvent;
import net.citizensnpcs.api.npc.NPC;

public class SimpleSpeechController implements SpeechController
{
    NPC npc;
    
    public SimpleSpeechController(final NPC npc) {
        this.npc = npc;
    }
    
    @Override
    public void speak(final SpeechContext context) {
        context.setTalker(this.npc.getEntity());
        final NPCSpeechEvent event = new NPCSpeechEvent(context);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        CitizensAPI.talk(context);
    }
}
