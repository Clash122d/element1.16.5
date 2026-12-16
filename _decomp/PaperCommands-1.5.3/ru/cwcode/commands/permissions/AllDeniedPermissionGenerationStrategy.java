// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.permissions;

public class AllDeniedPermissionGenerationStrategy implements PermissionGenerationStrategy
{
    final ProcessResult result;
    
    public AllDeniedPermissionGenerationStrategy() {
        this.result = new ProcessResult("*", "*");
    }
    
    @Override
    public ProcessResult processCommand(final String currentPermission, final String commandName) {
        return this.result;
    }
    
    @Override
    public ProcessResult processSubCommand(final String previousPermission, final String currentPermission, final String subcommandName) {
        return this.result;
    }
    
    @Override
    public String processArgumentSet(final String previousPermission, final String argumentPermission, final String subcommandPermission) {
        return "*";
    }
}
