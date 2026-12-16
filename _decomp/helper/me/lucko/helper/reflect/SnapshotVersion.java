// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.reflect;

import java.util.function.Function;
import java.util.Objects;
import java.util.Calendar;
import java.util.Locale;
import java.text.SimpleDateFormat;
import java.util.regex.Matcher;
import java.text.ParseException;
import javax.annotation.Nonnull;
import java.util.Date;
import java.util.regex.Pattern;
import java.util.Comparator;

public class SnapshotVersion implements Comparable<SnapshotVersion>
{
    public static final Comparator<SnapshotVersion> COMPARATOR;
    private static final Pattern SNAPSHOT_PATTERN;
    private final Date snapshotDate;
    private final int snapshotWeekVersion;
    private transient String rawString;
    
    @Nonnull
    public static SnapshotVersion parse(final String version) throws IllegalArgumentException {
        return new SnapshotVersion(version);
    }
    
    private SnapshotVersion(final String version) {
        final Matcher matcher = SnapshotVersion.SNAPSHOT_PATTERN.matcher(version.trim());
        if (matcher.matches()) {
            try {
                this.snapshotDate = getDateFormat().parse(matcher.group(1));
                this.snapshotWeekVersion = matcher.group(2).charAt(0) - 'a';
                this.rawString = version;
                return;
            }
            catch (final ParseException e) {
                throw new IllegalArgumentException("Date implied by snapshot version is invalid.", e);
            }
            throw new IllegalArgumentException("Cannot parse " + version + " as a snapshot version.");
        }
        throw new IllegalArgumentException("Cannot parse " + version + " as a snapshot version.");
    }
    
    private static SimpleDateFormat getDateFormat() {
        final SimpleDateFormat format = new SimpleDateFormat("yy'w'ww", Locale.US);
        format.setLenient(false);
        return format;
    }
    
    public int getSnapshotWeekVersion() {
        return this.snapshotWeekVersion;
    }
    
    public Date getSnapshotDate() {
        return this.snapshotDate;
    }
    
    public String getSnapshotString() {
        if (this.rawString == null) {
            final Calendar current = Calendar.getInstance(Locale.US);
            current.setTime(this.snapshotDate);
            this.rawString = String.format("%02dw%02d%s", current.get(1) % 100, current.get(3), (char)(97 + this.snapshotWeekVersion));
        }
        return this.rawString;
    }
    
    @Override
    public int compareTo(final SnapshotVersion that) {
        return SnapshotVersion.COMPARATOR.compare(this, that);
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SnapshotVersion)) {
            return false;
        }
        final SnapshotVersion other = (SnapshotVersion)obj;
        return Objects.equals(this.snapshotDate, other.getSnapshotDate()) && this.snapshotWeekVersion == other.getSnapshotWeekVersion();
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.snapshotDate, this.snapshotWeekVersion);
    }
    
    @Override
    public String toString() {
        return this.getSnapshotString();
    }
    
    static {
        COMPARATOR = Comparator.nullsFirst((Comparator<? super SnapshotVersion>)Comparator.comparing((Function<? super Object, ? extends Comparable>)SnapshotVersion::getSnapshotDate).thenComparing((Function<? super Object, ? extends Comparable>)SnapshotVersion::getSnapshotWeekVersion));
        SNAPSHOT_PATTERN = Pattern.compile("(\\d{2}w\\d{2})([a-z])");
    }
}
