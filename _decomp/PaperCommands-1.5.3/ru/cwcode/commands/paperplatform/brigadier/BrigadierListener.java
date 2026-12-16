// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.paperplatform.brigadier;

import io.papermc.paper.command.brigadier.CommandSourceStack;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.Collections;
import java.util.Collection;
import com.mojang.brigadier.context.CommandContext;
import ru.cwcode.commands.Command;
import java.util.Map;
import com.mojang.brigadier.tree.RootCommandNode;
import org.bukkit.event.EventHandler;
import com.mojang.brigadier.tree.CommandNode;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.destroystokyo.paper.event.brigadier.AsyncPlayerSendCommandsEvent;
import java.lang.reflect.Field;
import ru.cwcode.commands.paperplatform.paper.PaperPlatform;
import org.bukkit.event.Listener;

public class BrigadierListener implements Listener
{
    final PaperPlatform paperPlatform;
    protected static final Field CHILDREN_FIELD;
    protected static final Field LITERALS_FIELD;
    protected static final Field ARGUMENTS_FIELD;
    protected static final Field[] CHILDREN_FIELDS;
    
    public BrigadierListener(final PaperPlatform paperPlatform) {
        this.paperPlatform = paperPlatform;
    }
    
    @EventHandler
    public void onCommand(final AsyncPlayerSendCommandsEvent<?> event) {
        if (event.isAsynchronous() || !event.hasFiredAsync()) {
            this.paperPlatform.registeredCommands().forEach((alias, command) -> {
                removeChild(event.getCommandNode(), alias);
                event.getCommandNode().addChild((CommandNode)new LiteralCommandNode(alias, context -> 1, object -> true, (CommandNode)null, context -> Collections.emptyList(), false));
            });
        }
    }
    
    protected static void removeChild(final RootCommandNode root, final String name) {
        try {
            for (final Field field : BrigadierListener.CHILDREN_FIELDS) {
                final Map<String, ?> children = (Map<String, ?>)field.get(root);
                children.remove(name);
            }
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    static {
        try {
            CHILDREN_FIELD = CommandNode.class.getDeclaredField("children");
            LITERALS_FIELD = CommandNode.class.getDeclaredField("literals");
            ARGUMENTS_FIELD = CommandNode.class.getDeclaredField("arguments");
            CHILDREN_FIELDS = new Field[] { BrigadierListener.CHILDREN_FIELD, BrigadierListener.LITERALS_FIELD, BrigadierListener.ARGUMENTS_FIELD };
            for (final Field field : BrigadierListener.CHILDREN_FIELDS) {
                field.setAccessible(true);
            }
        }
        catch (final NoSuchFieldException e) {
            throw new RuntimeException(e);
        }
    }
}
