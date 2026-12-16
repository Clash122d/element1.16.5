// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.hover;

public enum HoverEventAction
{
    SHOW_TEXT("show_text", true), 
    SHOW_ACHIEVEMENT("show_achievement", true), 
    SHOW_ITEM("show_item", true), 
    SHOW_ENTITY("show_entity", true);
    
    private final String name;
    private final boolean userDefinable;
    
    public static HoverEventAction getByName(final String name) {
        for (final HoverEventAction hoverEventAction : values()) {
            if (hoverEventAction.getName().equalsIgnoreCase(name)) {
                return hoverEventAction;
            }
        }
        return null;
    }
    
    public static HoverEventAction getByName(final String name, final boolean ignoreCase) {
        for (final HoverEventAction hoverEventAction : values()) {
            if (ignoreCase) {
                if (hoverEventAction.getName().equalsIgnoreCase(name)) {
                    return hoverEventAction;
                }
            }
            else if (hoverEventAction.getName().equals(name)) {
                return hoverEventAction;
            }
        }
        return null;
    }
    
    private HoverEventAction(final String name, final boolean userDefinable) {
        this.name = name;
        this.userDefinable = userDefinable;
    }
    
    public String getName() {
        return this.name;
    }
    
    public boolean isUserDefinable() {
        return this.userDefinable;
    }
}
