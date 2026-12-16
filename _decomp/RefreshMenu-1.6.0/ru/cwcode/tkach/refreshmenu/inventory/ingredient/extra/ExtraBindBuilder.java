// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.action.Action;
import org.bukkit.event.inventory.ClickType;

public class ExtraBindBuilder extends AbstractExtraBuilder<ExtraBind, ExtraBindBuilder>
{
    ExtraBind extraBind;
    
    public ExtraBindBuilder() {
        this.extraBind = new ExtraBind();
    }
    
    public ExtraBindBuilder bind(final ClickType clickType, final Action action) {
        this.extraBind.bind(clickType, action);
        return ((AbstractExtraBuilder<E, ExtraBindBuilder>)this).getThis();
    }
    
    @Override
    public ExtraBind build() {
        final ExtraBind extraBind = this.extraBind;
        this.extraBind = null;
        return extraBind;
    }
}
