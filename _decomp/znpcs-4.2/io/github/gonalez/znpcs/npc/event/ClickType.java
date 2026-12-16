// 
// Decompiled by Procyon v0.6.0
// 

package io.github.gonalez.znpcs.npc.event;

public enum ClickType
{
    RIGHT, 
    LEFT, 
    DEFAULT;
    
    public static ClickType forName(final String clickName) {
        if (clickName.startsWith("INTERACT")) {
            return ClickType.RIGHT;
        }
        if (clickName.startsWith("ATTACK")) {
            return ClickType.LEFT;
        }
        return ClickType.DEFAULT;
    }
}
