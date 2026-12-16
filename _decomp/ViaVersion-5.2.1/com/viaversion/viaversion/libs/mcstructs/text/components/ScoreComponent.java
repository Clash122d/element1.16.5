// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.libs.mcstructs.text.components;

import java.util.List;
import com.viaversion.viaversion.libs.mcstructs.text.Style;
import com.viaversion.viaversion.libs.mcstructs.core.utils.ToString;
import java.util.Objects;
import javax.annotation.Nullable;
import com.viaversion.viaversion.libs.mcstructs.text.ATextComponent;

public class ScoreComponent extends ATextComponent
{
    private String name;
    private String objective;
    @Nullable
    private String value;
    
    public ScoreComponent(final String name, final String objective) {
        this(name, objective, null);
    }
    
    public ScoreComponent(final String name, final String objective, @Nullable final String value) {
        this.name = name;
        this.objective = objective;
        this.value = value;
    }
    
    public String getName() {
        return this.name;
    }
    
    public ScoreComponent setName(final String name) {
        this.name = name;
        return this;
    }
    
    public String getObjective() {
        return this.objective;
    }
    
    public ScoreComponent setObjective(@Nullable final String objective) {
        this.objective = objective;
        return this;
    }
    
    @Nullable
    public String getValue() {
        return this.value;
    }
    
    public ScoreComponent setValue(@Nullable final String value) {
        this.value = value;
        return this;
    }
    
    @Override
    public String asSingleString() {
        return this.value;
    }
    
    @Override
    public ATextComponent copy() {
        return this.putMetaCopy(this.shallowCopy());
    }
    
    @Override
    public ATextComponent shallowCopy() {
        final ScoreComponent copy = new ScoreComponent(this.name, this.objective);
        copy.value = this.value;
        return copy.setStyle(this.getStyle().copy());
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final ScoreComponent that = (ScoreComponent)o;
        return Objects.equals(this.getSiblings(), that.getSiblings()) && Objects.equals(this.getStyle(), that.getStyle()) && Objects.equals(this.name, that.name) && Objects.equals(this.objective, that.objective) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getSiblings(), this.getStyle(), this.name, this.objective, this.value);
    }
    
    @Override
    public String toString() {
        return ToString.of(this).add("siblings", this.getSiblings(), siblings -> !siblings.isEmpty()).add("style", this.getStyle(), style -> !style.isEmpty()).add("name", this.name).add("objective", this.objective).add("value", this.value, Objects::nonNull).toString();
    }
}
