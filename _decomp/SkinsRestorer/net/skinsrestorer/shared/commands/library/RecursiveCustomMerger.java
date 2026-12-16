// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.commands.library;

import java.util.Iterator;
import net.skinsrestorer.shadow.brigadier.tree.ArgumentCommandNode;
import net.skinsrestorer.shadow.brigadier.tree.LiteralCommandNode;
import java.util.Map;
import java.lang.reflect.Field;
import net.skinsrestorer.shadow.brigadier.tree.RootCommandNode;
import net.skinsrestorer.shadow.brigadier.tree.CommandNode;
import net.skinsrestorer.shadow.brigadier.builder.ArgumentBuilder;

public class RecursiveCustomMerger
{
    public static <T> void mergeThen(final ArgumentBuilder<T, ?> builder, final CommandNode<T> other) {
        try {
            final Field argumentsField = ArgumentBuilder.class.getDeclaredField("arguments");
            argumentsField.setAccessible(true);
            final RootCommandNode<T> arguments = (RootCommandNode<T>)argumentsField.get(builder);
            addChild(arguments, other);
        }
        catch (final ReflectiveOperationException e) {
            throw new RuntimeException(e);
        }
    }
    
    private static <T> void addChild(final CommandNode<T> base, final CommandNode<T> other) throws ReflectiveOperationException {
        if (other instanceof RootCommandNode) {
            throw new UnsupportedOperationException("Cannot add a RootCommandNode as a child to any other CommandNode");
        }
        final Field childrenField = CommandNode.class.getDeclaredField("children");
        childrenField.setAccessible(true);
        final Map<String, CommandNode<T>> children = (Map<String, CommandNode<T>>)childrenField.get(base);
        final CommandNode<T> child = children.get(other.getName());
        if (child != null) {
            if (other.getCommand() != null) {
                final Field commandField = CommandNode.class.getDeclaredField("command");
                commandField.setAccessible(true);
                commandField.set(child, other.getCommand());
            }
            if (other.getRequirement() != null) {
                final Field requirementField = CommandNode.class.getDeclaredField("requirement");
                requirementField.setAccessible(true);
                final PermissionPredicate<?> requirement = (PermissionPredicate<?>)requirementField.get(child);
                if (requirement != null) {
                    requirement.setPermission(((PermissionPredicate)other.getRequirement()).getPermission());
                }
            }
            for (final CommandNode<T> grandchild : other.getChildren()) {
                addChild((CommandNode<Object>)child, (CommandNode<Object>)grandchild);
            }
        }
        else {
            final Field literalsField = CommandNode.class.getDeclaredField("literals");
            literalsField.setAccessible(true);
            final Field argumentsField = CommandNode.class.getDeclaredField("arguments");
            argumentsField.setAccessible(true);
            final Map<String, LiteralCommandNode<T>> literals = (Map<String, LiteralCommandNode<T>>)literalsField.get(base);
            final Map<String, ArgumentCommandNode<T, ?>> arguments = (Map<String, ArgumentCommandNode<T, ?>>)argumentsField.get(base);
            children.put(other.getName(), other);
            if (other instanceof LiteralCommandNode) {
                final LiteralCommandNode<T> literalCommandNode = (LiteralCommandNode)other;
                literals.put(other.getName(), literalCommandNode);
            }
            else if (other instanceof ArgumentCommandNode) {
                final ArgumentCommandNode<T, ?> argumentCommandNode = (ArgumentCommandNode)other;
                arguments.put(other.getName(), argumentCommandNode);
            }
        }
    }
}
