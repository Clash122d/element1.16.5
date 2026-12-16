// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.permissions;

import org.jetbrains.annotations.NotNull;

public class DefaultPermissionGenerationStrategy implements PermissionGenerationStrategy
{
    @Override
    public ProcessResult processCommand(final String currentPermission, final String commandName) {
        if (currentPermission == null) {
            return new ProcessResult(commandName);
        }
        if (isStatic(currentPermission)) {
            return new ProcessResult(parseStatic(currentPermission), currentPermission);
        }
        if (!currentPermission.isEmpty()) {
            return new ProcessResult(currentPermission);
        }
        return new ProcessResult("");
    }
    
    @Override
    public ProcessResult processSubCommand(final String previousPermissions, final String currentPermission, final String commandName) {
        if (isStatic(currentPermission)) {
            return new ProcessResult(parseStatic(currentPermission), currentPermission);
        }
        if (isStatic(previousPermissions)) {
            return new ProcessResult(parseStatic(previousPermissions), previousPermissions);
        }
        return new ProcessResult(previousPermissions + "." + currentPermission);
    }
    
    @Override
    public String processArgumentSet(final String previousPermissions, final String argumentPermission, final String subCommandPermission) {
        if (isStatic(argumentPermission)) {
            return parseStatic(argumentPermission);
        }
        if (isStatic(previousPermissions)) {
            return parseStatic(previousPermissions);
        }
        if (notEmpty(argumentPermission)) {
            if (notEmpty(previousPermissions)) {
                return previousPermissions + "." + argumentPermission;
            }
            return argumentPermission;
        }
        else {
            if (notEmpty(previousPermissions)) {
                return previousPermissions;
            }
            return "";
        }
    }
    
    @NotNull
    private static String parseStatic(final String staticPermission) {
        return staticPermission.substring(1);
    }
    
    private static boolean isStatic(final String permission) {
        return permission != null && permission.startsWith("$");
    }
    
    private static boolean notEmpty(final String permission) {
        return permission != null && !permission.isEmpty();
    }
}
