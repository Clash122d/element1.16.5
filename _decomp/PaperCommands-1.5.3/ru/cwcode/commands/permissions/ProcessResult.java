// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.permissions;

public class ProcessResult
{
    String permission;
    String nextPermissions;
    
    public ProcessResult(final String permission, final String nextPermissions) {
        this.permission = permission;
        this.nextPermissions = nextPermissions;
    }
    
    public ProcessResult(final String permission) {
        this.permission = permission;
        this.nextPermissions = permission;
    }
    
    public ProcessResult() {
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    public String getNextPermissions() {
        return this.nextPermissions;
    }
    
    public void setNextPermissions(final String nextPermissions) {
        this.nextPermissions = nextPermissions;
    }
}
