// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.api.semver;

import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.function.IntFunction;
import java.util.function.ToIntFunction;
import java.util.Arrays;
import net.skinsrestorer.shadow.jbannotations.ApiStatus;

@ApiStatus.Internal
public class SemanticVersion
{
    private final int[] version;
    
    public SemanticVersion(final int major, final int minor, final int patch) {
        this(new int[] { major, minor, patch });
    }
    
    public static SemanticVersion fromString(String version) {
        version = version.replace("v", "");
        version = version.replace("-SNAPSHOT", "");
        final String[] split = version.split("\\.");
        return new SemanticVersion(Arrays.stream(split).mapToInt(Integer::parseInt).toArray());
    }
    
    public boolean isNewerThan(final SemanticVersion otherVersion) {
        int i = 0;
        for (final int version : this.version) {
            if (i == otherVersion.version.length) {
                return true;
            }
            final int otherVersionPart = otherVersion.version[i];
            if (version > otherVersionPart) {
                return true;
            }
            if (version < otherVersionPart) {
                return false;
            }
            ++i;
        }
        return false;
    }
    
    @Override
    public String toString() {
        return String.join(".", (CharSequence[])Arrays.stream(this.version).mapToObj((IntFunction<?>)String::valueOf).toArray(String[]::new));
    }
    
    public int[] getVersion() {
        return this.version;
    }
    
    public SemanticVersion(final int[] version) {
        this.version = version;
    }
    
    @Override
    public boolean equals(@Nullable final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof SemanticVersion)) {
            return false;
        }
        final SemanticVersion other = (SemanticVersion)o;
        return other.canEqual(this) && Arrays.equals(this.getVersion(), other.getVersion());
    }
    
    protected boolean canEqual(@Nullable final Object other) {
        return other instanceof SemanticVersion;
    }
    
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        result = result * 59 + Arrays.hashCode(this.getVersion());
        return result;
    }
}
