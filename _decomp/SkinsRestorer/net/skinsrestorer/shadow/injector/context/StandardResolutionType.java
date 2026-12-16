// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector.context;

public enum StandardResolutionType implements ResolutionType
{
    SINGLETON, 
    REQUEST_SCOPED, 
    REQUEST_SCOPED_IF_HAS_DEPENDENCIES;
}
