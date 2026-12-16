// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Skript.implementation.expressions;

import ch.njol.skript.Skript;
import ia.m.eL;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import ch.njol.skript.lang.SkriptParser$ParseResult;
import org.jetbrains.annotations.NotNull;
import ch.njol.util.Kleenean;
import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.doc.Name;
import ch.njol.skript.lang.Condition;

@Name("Is a customitem")
public class ExprIsCustomItem extends Condition
{
    Expression<ItemType> itemType;
    
    public boolean init(final Expression<?>[] array, final int n, @NotNull final Kleenean kleenean, @NotNull final SkriptParser$ParseResult skriptParser$ParseResult) {
        this.itemType = (Expression<ItemType>)array[0];
        this.setNegated(n < 1);
        return true;
    }
    
    @NotNull
    public String toString(@Nullable final Event event, final boolean b) {
        return "Entity is customitem " + this.itemType.toString(event, b);
    }
    
    public boolean check(@NotNull final Event event) {
        final ItemType itemType = (ItemType)this.itemType.getSingle(event);
        if (itemType == null) {
            return this.isNegated();
        }
        return eL.isCustomItem(itemType.getRandom()) == this.isNegated();
    }
    
    static {
        Skript.registerCondition((Class)ExprIsCustomItem.class, new String[] { "%itemtypes% (is|are) [(a|the) ](c|C)ustom[ ](i|I)tem" });
    }
}
