// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.util.formatting.text;

import com.sk89q.worldedit.util.formatting.text.util.ShadyPines;
import java.util.Map;
import java.util.Objects;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import com.sk89q.worldedit.util.formatting.text.format.Style;
import java.util.List;

public abstract class AbstractComponent implements Component
{
    protected static final List<Component> EMPTY_COMPONENT_LIST;
    protected final List<Component> children;
    protected final Style style;
    
    static List<Component> unmodifiableCopy(final List<? extends Component> list) {
        return list.isEmpty() ? AbstractComponent.EMPTY_COMPONENT_LIST : Collections.unmodifiableList((List<? extends Component>)new ArrayList<Component>(list));
    }
    
    protected AbstractComponent(final List<Component> children, final Style style) {
        this.children = unmodifiableCopy(children);
        this.style = style;
    }
    
    @Override
    public List<Component> children() {
        return this.children;
    }
    
    @Override
    public Style style() {
        return this.style;
    }
    
    @Override
    public boolean equals(final Object other) {
        return this == other || (other instanceof AbstractComponent && this.equals((AbstractComponent)other));
    }
    
    protected boolean equals(final AbstractComponent that) {
        return Objects.equals(this.children, that.children) && Objects.equals(this.style, that.style);
    }
    
    @Override
    public int hashCode() {
        int result = this.children.hashCode();
        result = 31 * result + this.style.hashCode();
        return result;
    }
    
    @Override
    public String toString() {
        return ShadyPines.toString(this, map -> {
            this.populateToString(map);
            map.put("children", this.children);
            map.put("style", this.style);
        });
    }
    
    protected void populateToString(final Map<String, Object> builder) {
    }
    
    static {
        EMPTY_COMPONENT_LIST = Collections.emptyList();
    }
}
