// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api;

public interface MigrationInfoService
{
    MigrationInfo[] all();
    
    MigrationInfo current();
    
    MigrationInfo[] pending();
    
    MigrationInfo[] applied();
}
