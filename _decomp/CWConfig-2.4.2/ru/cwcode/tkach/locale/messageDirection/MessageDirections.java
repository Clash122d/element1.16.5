// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.locale.messageDirection;

import java.util.Map;

public class MessageDirections
{
    public static ChatDirection CHAT;
    public static TitleDirection TITLE;
    public static SubtitleDirection SUBTITLE;
    public static ActionBarDirection ACTIONBAR;
    static final Map<String, MessageDirection> VALUES;
    
    public static Map<String, MessageDirection> values() {
        return MessageDirections.VALUES;
    }
    
    static {
        MessageDirections.CHAT = ChatDirection.INSTANCE;
        MessageDirections.TITLE = TitleDirection.INSTANCE;
        MessageDirections.SUBTITLE = SubtitleDirection.INSTANCE;
        MessageDirections.ACTIONBAR = ActionBarDirection.INSTANCE;
        VALUES = Map.of("CHAT", MessageDirections.CHAT, "TITLE", MessageDirections.TITLE, "SUBTITLE", MessageDirections.SUBTITLE, "ACTIONBAR", MessageDirections.ACTIONBAR);
    }
}
