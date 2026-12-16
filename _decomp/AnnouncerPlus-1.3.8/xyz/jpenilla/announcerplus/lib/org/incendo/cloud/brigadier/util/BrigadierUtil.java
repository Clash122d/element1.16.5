// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.util;

import java.util.Iterator;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.mojang.brigadier.tree.CommandNode;
import org.apiguardian.api.API;

@API(status = API.Status.INTERNAL)
public final class BrigadierUtil
{
    private BrigadierUtil() {
    }
    
    public static <S> LiteralCommandNode<S> buildRedirect(final String alias, final CommandNode<S> destination) {
        final LiteralArgumentBuilder<S> builder = (LiteralArgumentBuilder<S>)((LiteralArgumentBuilder)((LiteralArgumentBuilder)LiteralArgumentBuilder.literal(alias).requires(destination.getRequirement())).forward(destination.getRedirect(), destination.getRedirectModifier(), destination.isFork())).executes(destination.getCommand());
        for (final CommandNode<S> child : destination.getChildren()) {
            builder.then((CommandNode)child);
        }
        return (LiteralCommandNode<S>)builder.build();
    }
}
