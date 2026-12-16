// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Skript.implementation.expressions;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.ExpressionType;
import javax.annotation.Nullable;
import ia.m.eL;
import ia.m.G;
import org.bukkit.event.Event;
import ch.njol.skript.lang.SkriptParser$ParseResult;
import org.jetbrains.annotations.NotNull;
import ch.njol.util.Kleenean;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.doc.Examples;
import ch.njol.skript.doc.Description;
import ch.njol.skript.doc.Name;
import ch.njol.skript.aliases.ItemType;
import ch.njol.skript.expressions.base.PropertyExpression;

@Name("ItemsAdderItem")
@Description({ "Get an ItemsAdder item by NamespacedID" })
@Examples({ "give player a customitem itemsadder:ruby", "set slot 1 of inventory of player to customitem ruby" })
public class ExprGetCustomItem extends PropertyExpression<String, ItemType>
{
    private Expression<String> itemName;
    
    public boolean init(final Expression<?>[] array, final int n, @NotNull final Kleenean kleenean, @NotNull final SkriptParser$ParseResult skriptParser$ParseResult) {
        this.setExpr((Expression)array[0]);
        this.itemName = (Expression<String>)array[0];
        return true;
    }
    
    @NotNull
    protected ItemType[] get(@NotNull final Event event, @NotNull final String[] array) {
        final eL n = G.k().n((String)this.itemName.getSingle(event));
        if (n == null) {
            return null;
        }
        return new ItemType[] { new ItemType(n.clone()) };
    }
    
    @NotNull
    public Class<? extends ItemType> getReturnType() {
        return ItemType.class;
    }
    
    @NotNull
    public String toString(@Nullable final Event event, final boolean b) {
        return "customitem" + (String)this.itemName.getSingle(event);
    }
    
    static {
        Skript.registerExpression((Class)ExprGetCustomItem.class, (Class)ItemType.class, ExpressionType.SIMPLE, new String[] { "customitem %string%" });
    }
}
