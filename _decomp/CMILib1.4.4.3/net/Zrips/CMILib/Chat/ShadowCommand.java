// 
// Decompiled by Procyon v0.6.0
// 

package net.Zrips.CMILib.Chat;

import java.util.Iterator;
import java.util.Map;
import java.util.HashMap;

public class ShadowCommand
{
    HashMap<String, ShadowCommandInfo> map;
    
    public ShadowCommand() {
        this.map = new HashMap<String, ShadowCommandInfo>();
    }
    
    public String add(String id, final String consoleCommand, final ShadowCommandType type) {
        final ShadowCommandInfo cmd = new ShadowCommandInfo(type, consoleCommand);
        if (!id.contains("!")) {
            for (final Map.Entry<String, ShadowCommandInfo> one : this.map.entrySet()) {
                if (!one.getValue().getCmd().equals(consoleCommand)) {
                    continue;
                }
                id = one.getKey();
            }
        }
        this.map.put(id, cmd);
        return id;
    }
    
    public ShadowCommandInfo get(final String id) {
        final ShadowCommandInfo cmd = this.map.get(id);
        if (cmd != null && !id.endsWith("i")) {
            return this.map.remove(id);
        }
        return cmd;
    }
}
