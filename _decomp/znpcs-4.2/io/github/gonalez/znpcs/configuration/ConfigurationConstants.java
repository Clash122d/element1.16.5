// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.configuration;

import java.util.function.Consumer;
import io.github.gonalez.znpcs.npc.task.NPCLoadTask;
import java.util.function.Function;
import io.github.gonalez.znpcs.npc.NPC;
import io.github.gonalez.znpcs.npc.conversation.Conversation;
import io.github.gonalez.znpcs.npc.NPCModel;
import java.util.List;

public final class ConfigurationConstants
{
    public static final String SPACE_SYMBOL;
    public static final int VIEW_DISTANCE;
    public static final int SAVE_DELAY;
    public static final boolean RGB_ANIMATION;
    public static final List<NPCModel> NPC_LIST;
    public static final List<Conversation> NPC_CONVERSATIONS;
    
    static {
        SPACE_SYMBOL = Configuration.CONFIGURATION.getValue(ConfigurationValue.REPLACE_SYMBOL);
        VIEW_DISTANCE = Configuration.CONFIGURATION.getValue(ConfigurationValue.VIEW_DISTANCE);
        SAVE_DELAY = Configuration.CONFIGURATION.getValue(ConfigurationValue.SAVE_NPCS_DELAY_SECONDS);
        RGB_ANIMATION = Configuration.CONFIGURATION.getValue(ConfigurationValue.ANIMATION_RGB);
        NPC_LIST = Configuration.DATA.getValue(ConfigurationValue.NPC_LIST);
        NPC_CONVERSATIONS = Configuration.CONVERSATIONS.getValue(ConfigurationValue.CONVERSATION_LIST);
        ConfigurationConstants.NPC_LIST.stream().map((Function<? super Object, ?>)NPC::new).forEach((Consumer<? super Object>)NPCLoadTask::new);
    }
}
