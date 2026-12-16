// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.fastasyncworldedit.core.util.StringMan;
import java.util.Locale;

public class FaweVersion
{
    public final int year;
    public final int month;
    public final int day;
    public final int hash;
    public final int build;
    public final int[] semver;
    public final boolean snapshot;
    
    public FaweVersion(final int year, final int month, final int day, final int[] semver, final boolean snapshot, final int hash, final int build) {
        this.year = year;
        this.month = month;
        this.day = day;
        this.hash = hash;
        this.build = build;
        this.semver = semver;
        this.snapshot = snapshot;
    }
    
    public FaweVersion(final String version, final String commit, final String date) {
        final String[] split = version.substring(version.indexOf(61) + 1).split("-");
        final String[] split2 = split[0].split("\\.");
        final int[] ver = new int[3];
        for (int i = 0; i < 3; ++i) {
            ver[i] = Integer.parseInt(split2[i]);
        }
        this.semver = ver;
        this.snapshot = (split.length > 1 && split[1].toLowerCase(Locale.ROOT).contains("snapshot"));
        final int buildIndex = this.snapshot ? 2 : 1;
        this.build = ((split.length == buildIndex + 1) ? Integer.parseInt(split[buildIndex]) : 0);
        this.hash = Integer.parseInt(commit.substring(commit.indexOf(61) + 1), 16);
        final String[] split3 = date.substring(date.indexOf(61) + 1).split("\\.");
        this.year = Integer.parseInt(split3[0]);
        this.month = Integer.parseInt(split3[1]);
        this.day = Integer.parseInt(split3[2]);
    }
    
    public static FaweVersion tryParse(final String version, final String commit, final String date) {
        try {
            return new FaweVersion(version, commit, date);
        }
        catch (final Exception exception) {
            exception.printStackTrace();
            return new FaweVersion(0, 0, 0, null, true, 0, 0);
        }
    }
    
    @Override
    public String toString() {
        if (this.semver == null) {
            return "FastAsyncWorldEdit-NoVer-SNAPSHOT";
        }
        final String snapshot = this.snapshot ? "-SNAPSHOT" : "";
        final String build = (this.build > 0) ? ("-" + this.build) : "";
        return "FastAsyncWorldEdit-" + StringMan.join(this.semver, ".") + snapshot + build;
    }
    
    public boolean isNewer(final FaweVersion other) {
        if (other.semver == null) {
            return other.build > this.build;
        }
        if (this.semver == null) {
            return true;
        }
        if (other.semver[0] != this.semver[0]) {
            return other.semver[0] > this.semver[0];
        }
        if (other.semver[1] != this.semver[1]) {
            return other.semver[1] > this.semver[1];
        }
        if (other.semver[2] != this.semver[2]) {
            return other.semver[2] > this.semver[2];
        }
        if (other.snapshot == this.snapshot) {
            return other.build > this.build;
        }
        return !other.snapshot;
    }
}
