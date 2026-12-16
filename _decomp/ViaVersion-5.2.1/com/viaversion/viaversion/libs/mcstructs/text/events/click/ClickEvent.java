// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.events.click;

import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;

public class ClickEvent
{
    private ClickEventAction action;
    private String value;
    
    public ClickEvent(final ClickEventAction action, final String value) {
        this.action = action;
        this.value = value;
    }
    
    public ClickEventAction getAction() {
        return this.action;
    }
    
    public ClickEvent setAction(final ClickEventAction action) {
        this.action = action;
        return this;
    }
    
    public String getValue() {
        return this.value;
    }
    
    public ClickEvent setValue(final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ClickEvent that = (ClickEvent)o;
        return this.action == that.action && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.action, this.value);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("action", this.action).add("value", this.value).toString();
    }
}
