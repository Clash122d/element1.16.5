// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.internal.resolver;

import com.sk89q.worldguard.internal.flywaydb.core.api.resolver.ResolvedMigration;
import java.util.Comparator;

public class ResolvedMigrationComparator implements Comparator<ResolvedMigration>
{
    @Override
    public int compare(final ResolvedMigration o1, final ResolvedMigration o2) {
        return o1.getVersion().compareTo(o2.getVersion());
    }
}
