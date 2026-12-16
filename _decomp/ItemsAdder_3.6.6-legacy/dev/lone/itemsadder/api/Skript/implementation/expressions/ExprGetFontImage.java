// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api.Skript.implementation.expressions;

import ch.njol.skript.Skript;
import ch.njol.skript.lang.ExpressionType;
import dev.lone.itemsadder.api.FontImages.FontImageWrapper;
import javax.annotation.Nullable;
import org.bukkit.event.Event;
import ch.njol.skript.lang.SkriptParser$ParseResult;
import ch.njol.util.Kleenean;
import org.jetbrains.annotations.NotNull;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.util.SimpleExpression;

public class ExprGetFontImage extends SimpleExpression<String>
{
    private Expression<String> fontImageName;
    
    @NotNull
    public Class<? extends String> getReturnType() {
        return String.class;
    }
    
    public boolean isSingle() {
        return true;
    }
    
    public boolean init(final Expression<?>[] array, final int n, @NotNull final Kleenean kleenean, @NotNull final SkriptParser$ParseResult skriptParser$ParseResult) {
        this.fontImageName = (Expression<String>)array[0];
        return true;
    }
    
    @NotNull
    public String toString(@Nullable final Event event, final boolean b) {
        return "fontimage " + this.fontImageName.toString(event, b);
    }
    
    @Nullable
    protected String[] get(@NotNull final Event event) {
        final FontImageWrapper fontImageWrapper = new FontImageWrapper((String)this.fontImageName.getSingle(event));
        if (!fontImageWrapper.exists()) {
            return null;
        }
        return new String[] { fontImageWrapper.getString() };
    }
    
    static {
        Skript.registerExpression((Class)ExprGetFontImage.class, (Class)String.class, ExpressionType.PROPERTY, new String[] { "fontimage %string%" });
    }
}
