// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.info;

import com.sk89q.worldguard.internal.flywaydb.core.api.MigrationVersion;

public class MigrationInfoContext
{
    public boolean outOfOrder;
    public boolean pending;
    public MigrationVersion target;
    public MigrationVersion schema;
    public MigrationVersion init;
    public MigrationVersion lastResolved;
    public MigrationVersion lastApplied;
    
    public MigrationInfoContext() {
        this.lastResolved = MigrationVersion.EMPTY;
        this.lastApplied = MigrationVersion.EMPTY;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MigrationInfoContext context = (MigrationInfoContext)o;
        if (this.outOfOrder != context.outOfOrder) {
            return false;
        }
        if (this.pending != context.pending) {
            return false;
        }
        Label_0088: {
            if (this.schema != null) {
                if (this.schema.equals(context.schema)) {
                    break Label_0088;
                }
            }
            else if (context.schema == null) {
                break Label_0088;
            }
            return false;
        }
        if (this.init != null) {
            if (this.init.equals(context.init)) {
                return this.lastApplied.equals(context.lastApplied) && this.lastResolved.equals(context.lastResolved) && this.target.equals(context.target);
            }
        }
        else if (context.init == null) {
            return this.lastApplied.equals(context.lastApplied) && this.lastResolved.equals(context.lastResolved) && this.target.equals(context.target);
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int result = this.outOfOrder ? 1 : 0;
        result = 31 * result + (this.pending ? 1 : 0);
        result = 31 * result + this.target.hashCode();
        result = 31 * result + ((this.schema != null) ? this.schema.hashCode() : 0);
        result = 31 * result + ((this.init != null) ? this.init.hashCode() : 0);
        result = 31 * result + this.lastResolved.hashCode();
        result = 31 * result + this.lastApplied.hashCode();
        return result;
    }
}
