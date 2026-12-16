// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.internal.flywaydb.core.api;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public final class MigrationVersion implements Comparable<MigrationVersion>
{
    public static final MigrationVersion EMPTY;
    public static final MigrationVersion LATEST;
    private static Pattern splitPattern;
    private final List<Long> versionParts;
    private final String displayText;
    
    public static MigrationVersion fromVersion(final String version) {
        if (MigrationVersion.LATEST.getVersion().equals(version)) {
            return MigrationVersion.LATEST;
        }
        if (version == null) {
            return MigrationVersion.EMPTY;
        }
        return new MigrationVersion(version);
    }
    
    private MigrationVersion(final String version) {
        final String normalizedVersion = version.replace('_', '.');
        this.versionParts = this.tokenizeToLongs(normalizedVersion);
        this.displayText = normalizedVersion;
    }
    
    private MigrationVersion(final Long version, final String displayText) {
        (this.versionParts = new ArrayList<Long>()).add(version);
        this.displayText = displayText;
    }
    
    @Override
    public String toString() {
        return this.displayText;
    }
    
    public String getVersion() {
        if (this.equals(MigrationVersion.EMPTY)) {
            return null;
        }
        if (this.equals(MigrationVersion.LATEST)) {
            return Long.toString(Long.MAX_VALUE);
        }
        return this.displayText;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final MigrationVersion version1 = (MigrationVersion)o;
        return this.compareTo(version1) == 0;
    }
    
    @Override
    public int hashCode() {
        return (this.versionParts == null) ? 0 : this.versionParts.hashCode();
    }
    
    @Override
    public int compareTo(final MigrationVersion o) {
        if (o == null) {
            return 1;
        }
        if (this == MigrationVersion.EMPTY) {
            return (o == MigrationVersion.EMPTY) ? 0 : Integer.MIN_VALUE;
        }
        if (this == MigrationVersion.LATEST) {
            return (o == MigrationVersion.LATEST) ? 0 : Integer.MAX_VALUE;
        }
        if (o == MigrationVersion.EMPTY) {
            return Integer.MAX_VALUE;
        }
        if (o == MigrationVersion.LATEST) {
            return Integer.MIN_VALUE;
        }
        final List<Long> elements1 = this.versionParts;
        final List<Long> elements2 = o.versionParts;
        for (int largestNumberOfElements = Math.max(elements1.size(), elements2.size()), i = 0; i < largestNumberOfElements; ++i) {
            final int compared = this.getOrZero(elements1, i).compareTo(this.getOrZero(elements2, i));
            if (compared != 0) {
                return compared;
            }
        }
        return 0;
    }
    
    private Long getOrZero(final List<Long> elements, final int i) {
        return (i < elements.size()) ? elements.get(i) : 0L;
    }
    
    private List<Long> tokenizeToLongs(final String str) {
        final List<Long> numbers = new ArrayList<Long>();
        for (final String number : MigrationVersion.splitPattern.split(str)) {
            try {
                numbers.add(Long.valueOf(number));
            }
            catch (final NumberFormatException e) {
                throw new FlywayException("Invalid version containing non-numeric characters. Only 0..9 and . are allowed. Invalid version: " + str);
            }
        }
        for (int i = numbers.size() - 1; i > 0 && numbers.get(i) == 0L; --i) {
            numbers.remove(i);
        }
        return numbers;
    }
    
    static {
        EMPTY = new MigrationVersion(null, "<< Empty Schema >>");
        LATEST = new MigrationVersion(Long.MAX_VALUE, "<< Latest Version >>");
        MigrationVersion.splitPattern = Pattern.compile("\\.(?=\\d)");
    }
}
