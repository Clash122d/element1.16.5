// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api;

import net.skinsrestorer.api.semver.SemanticVersion;

public class VersionProvider
{
    private static final String VERSION;
    private static final String COMMIT;
    private static final String COMMIT_SHORT;
    private static final String VERSION_INFO;
    private static final SemanticVersion SEMANTIC_VERSION;
    
    public static boolean isCompatibleWith(final String version) {
        final SemanticVersion semVer = SemanticVersion.fromString(version);
        final int[] versionParts = semVer.getVersion();
        if (versionParts.length < 1) {
            throw new IllegalArgumentException("Version must have at least one part");
        }
        return versionParts[0] == VersionProvider.SEMANTIC_VERSION.getVersion()[0];
    }
    
    public static String getVersionInfo() {
        return VersionProvider.VERSION_INFO;
    }
    
    public static int[] getSemanticVersion() {
        return VersionProvider.SEMANTIC_VERSION.getVersion();
    }
    
    public static String getVersion() {
        return VersionProvider.VERSION;
    }
    
    public static String getCommit() {
        return VersionProvider.COMMIT;
    }
    
    static {
        VERSION = SkinsRestorerProvider.get().getVersion();
        COMMIT = SkinsRestorerProvider.get().getCommit();
        COMMIT_SHORT = SkinsRestorerProvider.get().getCommitShort();
        VERSION_INFO = String.format("SkinsRestorer %s (%s)", VersionProvider.VERSION, VersionProvider.COMMIT_SHORT);
        SEMANTIC_VERSION = SemanticVersion.fromString(VersionProvider.VERSION);
    }
}
