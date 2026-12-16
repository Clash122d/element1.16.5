// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import org.intellij.lang.annotations.Pattern;
import org.intellij.lang.annotations.Subst;

public class ExtraStateBuilder extends AbstractExtraBuilder<ExtraState, ExtraStateBuilder>
{
    ExtraState state;
    
    public ExtraStateBuilder() {
        this.state = new ExtraState();
    }
    
    public ExtraStateBuilder addState(@Subst("state:value") @Pattern("^[^:]+:[^:]+$") final String state, final Ingredient display) {
        this.state.addState(state, display);
        return ((AbstractExtraBuilder<E, ExtraStateBuilder>)this).getThis();
    }
    
    @Override
    public ExtraState build() {
        final ExtraState extraState = this.state;
        this.state = null;
        return extraState;
    }
}
