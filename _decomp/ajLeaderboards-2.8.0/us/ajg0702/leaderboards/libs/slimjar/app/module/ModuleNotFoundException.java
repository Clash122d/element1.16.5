// 
// Decompiled by Procyon v0.6.0
// 

package us.ajg0702.leaderboards.libs.slimjar.app.module;

public final class ModuleNotFoundException extends RuntimeException
{
    public ModuleNotFoundException(final String moduleName) {
        super("Could not find module in jar: " + moduleName);
    }
}
