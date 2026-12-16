// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.permissions;

public interface PermissionGenerationStrategy
{
    public static final PermissionGenerationStrategy ALL_ALLOWED = new AllAllowedPermissionGenerationStrategy();
    public static final PermissionGenerationStrategy ALL_DENIED = new AllDeniedPermissionGenerationStrategy();
    
    ProcessResult processCommand(final String p0, final String p1);
    
    ProcessResult processSubCommand(final String p0, final String p1, final String p2);
    
    String processArgumentSet(final String p0, final String p1, final String p2);
}
