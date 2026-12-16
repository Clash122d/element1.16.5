// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.permissions;

import java.util.Collection;
import com.sekwah.advancedportals.shadowed.guava.collect.ImmutableList;
import com.sekwah.advancedportals.core.connector.containers.HasPermission;
import java.util.ArrayList;
import java.util.List;

public class PermissionBuilder
{
    private final String permissionTag;
    private final PermissionDefault permissionDefault;
    private final PermissionBuilder parent;
    private final List<PermissionBuilder> children;
    private final List<PermissionBuilder> grantChildren;
    private String description;
    private boolean doNotExport;
    
    PermissionBuilder(final String permissionTag) {
        this.children = new ArrayList<PermissionBuilder>();
        this.grantChildren = new ArrayList<PermissionBuilder>();
        this.doNotExport = false;
        this.permissionTag = permissionTag;
        this.parent = null;
        this.permissionDefault = PermissionDefault.FALSE;
    }
    
    PermissionBuilder(final String permissionTag, final PermissionBuilder parent) {
        this.children = new ArrayList<PermissionBuilder>();
        this.grantChildren = new ArrayList<PermissionBuilder>();
        this.doNotExport = false;
        this.permissionTag = permissionTag;
        this.parent = parent;
        this.permissionDefault = parent.permissionDefault;
    }
    
    PermissionBuilder(final String permissionTag, final PermissionBuilder parent, final PermissionDefault permissionDefault) {
        this.children = new ArrayList<PermissionBuilder>();
        this.grantChildren = new ArrayList<PermissionBuilder>();
        this.doNotExport = false;
        this.permissionTag = permissionTag;
        this.parent = parent;
        this.permissionDefault = permissionDefault;
    }
    
    PermissionBuilder(final String permissionTag, final PermissionDefault permissionDefault) {
        this.children = new ArrayList<PermissionBuilder>();
        this.grantChildren = new ArrayList<PermissionBuilder>();
        this.doNotExport = false;
        this.permissionTag = permissionTag;
        this.parent = null;
        this.permissionDefault = permissionDefault;
    }
    
    public PermissionDefault getPermissionDefault() {
        return this.permissionDefault;
    }
    
    public PermissionBuilder createChild(final String permissionTag) {
        final PermissionBuilder child = new PermissionBuilder(permissionTag, this);
        this.children.add(child);
        return child;
    }
    
    public PermissionBuilder createChild(final String permissionTag, final PermissionDefault permissionDefault) {
        final PermissionBuilder child = new PermissionBuilder(permissionTag, this, permissionDefault);
        this.children.add(child);
        return child;
    }
    
    public PermissionBuilder addGrantChild(final PermissionBuilder child) {
        this.grantChildren.add(child);
        return this;
    }
    
    public PermissionBuilder doNotExport() {
        this.doNotExport = true;
        return this;
    }
    
    @Override
    public String toString() {
        if (this.parent != null) {
            return this.parent + "." + this.permissionTag;
        }
        return this.permissionTag;
    }
    
    public boolean hasPermission(final HasPermission sender) {
        if (sender == null) {
            return true;
        }
        if (Permissions.hasPermissionManager) {
            return sender.hasPermission(this.toString());
        }
        return switch (this.permissionDefault) {
            case TRUE -> true;
            case FALSE -> false;
            case OP -> sender.isOp();
            case NOT_OP -> !sender.isOp();
            default -> throw new IncompatibleClassChangeError();
        };
    }
    
    public List<PermissionBuilder> getChildren() {
        return (List<PermissionBuilder>)ImmutableList.copyOf((Collection<?>)this.children);
    }
    
    public List<PermissionBuilder> getGrantChildren() {
        return (List<PermissionBuilder>)ImmutableList.copyOf((Collection<?>)this.grantChildren);
    }
    
    public String getDescription() {
        return this.description;
    }
    
    public boolean isDoNotExport() {
        return this.doNotExport;
    }
    
    public PermissionBuilder description(final String description) {
        this.description = description;
        return this;
    }
    
    public enum PermissionDefault
    {
        TRUE, 
        FALSE, 
        OP, 
        NOT_OP;
    }
}
