// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.configuration;

import java.util.stream.Collector;
import java.util.function.Function;
import java.util.stream.Collectors;
import io.github.gonalez.znpcs.utility.GuavaCollectors;
import java.util.Arrays;
import io.github.gonalez.znpcs.npc.conversation.Conversation;
import io.github.gonalez.znpcs.npc.NamingType;
import io.github.gonalez.znpcs.npc.NPCModel;
import java.util.ArrayList;
import com.google.common.collect.ImmutableSet;
import java.util.Map;

public enum ConfigurationValue
{
    NPC_LIST("data", (Object)new ArrayList(), (Class<?>)NPCModel.class), 
    VIEW_DISTANCE("config", (Object)32, (Class<?>)Integer.class), 
    REPLACE_SYMBOL("config", (Object)"-", (Class<?>)String.class), 
    SAVE_NPCS_DELAY_SECONDS("config", (Object)600, (Class<?>)Integer.class), 
    MAX_PATH_LOCATIONS("config", (Object)500, (Class<?>)Integer.class), 
    NAMING_METHOD("config", (Object)NamingType.DEFAULT, (Class<?>)NamingType.class), 
    DEBUG_ENABLED("config", (Object)Boolean.TRUE, (Class<?>)Boolean.class), 
    LINE_SPACING("config", (Object)0.3, (Class<?>)Double.class), 
    ANIMATION_RGB("config", (Object)Boolean.FALSE, (Class<?>)Boolean.class), 
    NO_PERMISSION("messages", (Object)"&cYou do not have permission to execute this command.", (Class<?>)String.class), 
    SUCCESS("messages", (Object)"&aDone...", (Class<?>)String.class), 
    INCORRECT_USAGE("messages", (Object)"&cIncorrect use of command.", (Class<?>)String.class), 
    COMMAND_NOT_FOUND("messages", (Object)"&cThis command was not found.", (Class<?>)String.class), 
    COMMAND_ERROR("messages", (Object)"&cThere was an error executing the command, see the console for more information.", (Class<?>)String.class), 
    INVALID_NUMBER("messages", (Object)"&cHey!, The inserted number/id does not look like a number..", (Class<?>)String.class), 
    NPC_NOT_FOUND("messages", (Object)"&cHey!, I couldnt find a npc with this id.", (Class<?>)String.class), 
    TOO_FEW_ARGUMENTS("messages", (Object)"&cToo few arguments.", (Class<?>)String.class), 
    PATH_START("messages", (Object)"&aDone, now walk where you want the npc to, when u finish type /znpcs path exit.", (Class<?>)String.class), 
    EXIT_PATH("messages", (Object)"&cYou have exited the waypoint creation.", (Class<?>)String.class), 
    PATH_FOUND("messages", (Object)"&cThere is already a path with this name.", (Class<?>)String.class), 
    NPC_FOUND("messages", (Object)"&cThere is already a npc with this id.", (Class<?>)String.class), 
    NO_PATH_FOUND("messages", (Object)"&cNo path found.", (Class<?>)String.class), 
    NO_SKIN_FOUND("messages", (Object)"&cSkin not found.", (Class<?>)String.class), 
    NO_NPC_FOUND("messages", (Object)"&cNo npc found.", (Class<?>)String.class), 
    NO_ACTION_FOUND("messages", (Object)"&cNo action found.", (Class<?>)String.class), 
    NO_LINE_FOUND("messages", (Object)"&cNo line found.", (Class<?>)String.class), 
    METHOD_NOT_FOUND("messages", (Object)"&cNo method found.", (Class<?>)String.class), 
    INVALID_NAME_LENGTH("messages", (Object)"&cThe name is too short or long, it must be in the range of (3 to 16) characters.", (Class<?>)String.class), 
    UNSUPPORTED_ENTITY("messages", (Object)"&cEntity type not available for your current version.", (Class<?>)String.class), 
    PATH_SET_INCORRECT_USAGE("messages", (Object)"&eUsage: &aset <npc_id> <path_name>", (Class<?>)String.class), 
    ACTION_ADD_INCORRECT_USAGE("messages", (Object)"&eUsage: &a<SERVER:CMD:MESSAGE:CONSOLE> <actionValue>", (Class<?>)String.class), 
    ACTION_DELAY_INCORRECT_USAGE("messages", (Object)"&eUsage: &a<action_id> <delay>", (Class<?>)String.class), 
    CONVERSATION_SET_INCORRECT_USAGE("messages", (Object)"&cUsage: <npc_id> <conversation_name> <RADIUS:CLICK>", (Class<?>)String.class), 
    NO_CONVERSATION_FOUND("messages", (Object)"&cNo conversation found.", (Class<?>)String.class), 
    CONVERSATION_FOUND("messages", (Object)"&cThere is already a conversation with this name.", (Class<?>)String.class), 
    INVALID_SIZE("messages", (Object)"&cThe position cannot exceed the limit.", (Class<?>)String.class), 
    FETCHING_SKIN("messages", (Object)"&aFetching skin for name: &f%s&a, wait...", (Class<?>)String.class), 
    CANT_GET_SKIN("messages", (Object)"&ccan't fetch skin with name: %s.", (Class<?>)String.class), 
    GET_SKIN("messages", (Object)"&aSkin fetched.", (Class<?>)String.class), 
    CONVERSATION_LIST("conversations", (Object)new ArrayList(), (Class<?>)Conversation.class);
    
    private final String configName;
    private final Object value;
    private final Class<?> primitiveType;
    public static final Map<String, ImmutableSet<ConfigurationValue>> VALUES_BY_NAME;
    
    private ConfigurationValue(final String configName, final Object value, final Class<?> primitiveType) {
        this.configName = configName;
        this.value = value;
        this.primitiveType = primitiveType;
    }
    
    public String getConfigName() {
        return this.configName;
    }
    
    public Object getValue() {
        return this.value;
    }
    
    public Class<?> getPrimitiveType() {
        return this.primitiveType;
    }
    
    static {
        VALUES_BY_NAME = Arrays.stream(values()).collect(Collectors.groupingBy((Function<? super ConfigurationValue, ? extends String>)ConfigurationValue::getConfigName, (Collector<? super ConfigurationValue, ?, ImmutableSet<ConfigurationValue>>)GuavaCollectors.toImmutableSet()));
    }
}
