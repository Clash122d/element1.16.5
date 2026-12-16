// 
// Decompiled by Procyon v0.6.0
// 

package com.dbsoftwares.djp.spigot.slots;

import be.dieterblancke.configuration.api.ISection;

public class SlotLimit
{
    private static int idCounter;
    private final int id;
    private final String name;
    private int limit;
    private String permission;
    
    public SlotLimit(final ISection section) {
        this(section.getString("name"), section.getInteger("additional"), section.getString("permission"));
    }
    
    public SlotLimit(final String name, final int limit, final String permission) {
        this.id = SlotLimit.idCounter++;
        this.name = name;
        this.limit = limit;
        this.permission = permission;
    }
    
    public static void resetCounter() {
        SlotLimit.idCounter = 0;
    }
    
    public int getId() {
        return this.id;
    }
    
    public String getName() {
        return this.name;
    }
    
    public int getLimit() {
        return this.limit;
    }
    
    public String getPermission() {
        return this.permission;
    }
    
    public void setLimit(final int limit) {
        this.limit = limit;
    }
    
    public void setPermission(final String permission) {
        this.permission = permission;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SlotLimit)) {
            return false;
        }
        final SlotLimit other = (SlotLimit)o;
        if (!other.canEqual(this)) {
            return false;
        }
        if (this.getId() != other.getId()) {
            return false;
        }
        if (this.getLimit() != other.getLimit()) {
            return false;
        }
        final Object this$name = this.getName();
        final Object other$name = other.getName();
        Label_0091: {
            if (this$name == null) {
                if (other$name == null) {
                    break Label_0091;
                }
            }
            else if (this$name.equals(other$name)) {
                break Label_0091;
            }
            return false;
        }
        final Object this$permission = this.getPermission();
        final Object other$permission = other.getPermission();
        if (this$permission == null) {
            if (other$permission == null) {
                return true;
            }
        }
        else if (this$permission.equals(other$permission)) {
            return true;
        }
        return false;
    }
    
    protected boolean canEqual(final Object other) {
        return other instanceof SlotLimit;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + this.getId();
        result = result * 59 + this.getLimit();
        final Object $name = this.getName();
        result = result * 59 + (($name == null) ? 43 : $name.hashCode());
        final Object $permission = this.getPermission();
        result = result * 59 + (($permission == null) ? 43 : $permission.hashCode());
        return result;
    }
    
    @Override
    public String toString() {
        return "SlotLimit(id=" + this.getId() + ", name=" + this.getName() + ", limit=" + this.getLimit() + ", permission=" + this.getPermission();
    }
    
    static {
        SlotLimit.idCounter = 0;
    }
}
