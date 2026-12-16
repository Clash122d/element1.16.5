// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.plugin.lib.updater;

import com.google.common.primitives.Ints;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class PluginVersion
{
    private static Pattern VERSION_PATTERN;
    private int[] versionNumbers;
    private boolean isDevBuild;
    
    protected PluginVersion(final String input) throws InvalidVersionException {
        if (input == null) {
            throw new InvalidVersionException("input was null");
        }
        final Matcher matcher = PluginVersion.VERSION_PATTERN.matcher(input);
        if (!matcher.find()) {
            throw new InvalidVersionException("version pattern not found in \"" + input + "\"");
        }
        final String version = matcher.group(1);
        final String[] versionParts = version.replaceAll("[\\.]{2,}", ".").split("\\.");
        this.versionNumbers = new int[versionParts.length];
        for (int i = 0; i < versionParts.length; ++i) {
            try {
                this.versionNumbers[i] = Integer.parseInt(versionParts[i]);
            }
            catch (final NumberFormatException e) {
                throw new InvalidVersionException("invalid number in \"" + input + "\"");
            }
        }
        this.isDevBuild = input.contains("SNAPSHOT");
    }
    
    protected boolean isNewerThan(final PluginVersion other) {
        for (int longest = Math.max(this.versionNumbers.length, other.versionNumbers.length), i = 0; i < longest; ++i) {
            final int thisVersionPart = (i < this.versionNumbers.length) ? this.versionNumbers[i] : 0;
            final int otherVersionPart = (i < other.versionNumbers.length) ? other.versionNumbers[i] : 0;
            final int diff = thisVersionPart - otherVersionPart;
            if (diff > 0) {
                return true;
            }
            if (diff < 0) {
                return false;
            }
        }
        return other.isDevBuild && !this.isDevBuild;
    }
    
    protected String getFormattedVersion() {
        return "v" + Ints.join(".", this.versionNumbers);
    }
    
    static {
        PluginVersion.VERSION_PATTERN = Pattern.compile("v?([0-9\\.]+)");
    }
}
