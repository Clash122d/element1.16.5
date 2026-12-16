// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait.waypoint.triggers;

import com.google.common.collect.Maps;
import com.google.common.base.Joiner;
import java.util.Iterator;
import net.citizensnpcs.api.persistence.PersistenceLoader;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.conversations.Prompt;
import java.util.Map;
import net.citizensnpcs.api.persistence.Persister;

public class WaypointTriggerRegistry implements Persister<WaypointTrigger>
{
    private static final Map<String, Class<? extends Prompt>> TRIGGER_PROMPTS;
    private static final Map<String, Class<? extends WaypointTrigger>> TRIGGERS;
    
    @Override
    public WaypointTrigger create(final DataKey root) {
        final String type = root.getString("type");
        final Class<? extends WaypointTrigger> clazz = WaypointTriggerRegistry.TRIGGERS.get(type);
        return (clazz == null) ? null : PersistenceLoader.load(clazz, root);
    }
    
    @Override
    public void save(final WaypointTrigger instance, final DataKey root) {
        PersistenceLoader.save(instance, root);
        for (final Map.Entry<String, Class<? extends WaypointTrigger>> entry : WaypointTriggerRegistry.TRIGGERS.entrySet()) {
            if (entry.getValue() == instance.getClass()) {
                root.setString("type", entry.getKey());
                break;
            }
        }
    }
    
    public static void addTrigger(final String name, final Class<? extends WaypointTrigger> triggerClass, final Class<? extends WaypointTriggerPrompt> promptClass) {
        WaypointTriggerRegistry.TRIGGERS.put(name, triggerClass);
        WaypointTriggerRegistry.TRIGGER_PROMPTS.put(name, (Class<? extends Prompt>)promptClass);
    }
    
    public static String describeValidTriggerNames() {
        return Joiner.on(", ").join((Iterable)WaypointTriggerRegistry.TRIGGER_PROMPTS.keySet());
    }
    
    public static Prompt getTriggerPromptFrom(final String input) {
        final Class<? extends Prompt> promptClass = WaypointTriggerRegistry.TRIGGER_PROMPTS.get(input);
        if (promptClass == null) {
            return null;
        }
        try {
            return (Prompt)promptClass.newInstance();
        }
        catch (final Exception e) {
            return null;
        }
    }
    
    static {
        TRIGGER_PROMPTS = Maps.newHashMap();
        TRIGGERS = Maps.newHashMap();
        addTrigger("animation", AnimationTrigger.class, AnimationTriggerPrompt.class);
        addTrigger("chat", ChatTrigger.class, ChatTriggerPrompt.class);
        addTrigger("delay", DelayTrigger.class, DelayTriggerPrompt.class);
        addTrigger("teleport", TeleportTrigger.class, TeleportTriggerPrompt.class);
        addTrigger("speed", SpeedTrigger.class, SpeedTriggerPrompt.class);
    }
}
