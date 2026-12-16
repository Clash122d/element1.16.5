// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.protocol.version;

import java.util.Objects;
import java.util.Iterator;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import com.google.common.collect.Range;
import java.util.List;

public class ProtocolVersionRange
{
    private List<Range<ProtocolVersion>> ranges;
    
    private ProtocolVersionRange(final List<Range<ProtocolVersion>> ranges) {
        if (ranges != null) {
            this.ranges = new ArrayList<Range<ProtocolVersion>>(ranges);
        }
    }
    
    public static ProtocolVersionRange all() {
        return new ProtocolVersionRange(null);
    }
    
    public static ProtocolVersionRange of(final ProtocolVersion min, final ProtocolVersion max) {
        return new ProtocolVersionRange(Collections.singletonList(Range.open((Comparable)min, (Comparable)max)));
    }
    
    public static ProtocolVersionRange of(final Range<ProtocolVersion> range) {
        return new ProtocolVersionRange(Collections.singletonList(range));
    }
    
    public static ProtocolVersionRange of(final List<Range<ProtocolVersion>> ranges) {
        return new ProtocolVersionRange(ranges);
    }
    
    public ProtocolVersionRange add(final Range<ProtocolVersion> range) {
        if (this.ranges == null) {
            throw new UnsupportedOperationException("Range already contains all versions. Cannot add a new range.");
        }
        this.ranges.add(range);
        return this;
    }
    
    public boolean contains(final ProtocolVersion version) {
        if (this.ranges == null) {
            return true;
        }
        for (final Range<ProtocolVersion> range : this.ranges) {
            if (range.contains((Comparable)version)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String toString() {
        if (this.ranges != null) {
            final StringBuilder rangeString = new StringBuilder();
            int i = 0;
            for (final Range<ProtocolVersion> range : this.ranges) {
                ++i;
                final ProtocolVersion min = range.hasLowerBound() ? ((ProtocolVersion)range.lowerEndpoint()) : null;
                final ProtocolVersion max = range.hasUpperBound() ? ((ProtocolVersion)range.upperEndpoint()) : null;
                if (min == null) {
                    rangeString.append("<= ").append(max.getName());
                }
                else if (max == null) {
                    rangeString.append(">= ").append(min.getName());
                }
                else if (Objects.equals(min, max)) {
                    rangeString.append(min.getName());
                }
                else {
                    rangeString.append(min.getName()).append(" - ").append(max.getName());
                }
                if (i != this.ranges.size()) {
                    rangeString.append(", ");
                }
            }
            return rangeString.toString();
        }
        return "*";
    }
    
    @Override
    public boolean equals(final Object object) {
        if (this == object) {
            return true;
        }
        if (object == null || this.getClass() != object.getClass()) {
            return false;
        }
        final ProtocolVersionRange that = (ProtocolVersionRange)object;
        return Objects.equals(this.ranges, that.ranges);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.ranges);
    }
    
    public static ProtocolVersionRange fromString(final String str) {
        if ("*".equals(str)) {
            return all();
        }
        if (str.contains(",")) {
            final String[] rangeParts = str.split(", ");
            ProtocolVersionRange versionRange = null;
            for (final String part : rangeParts) {
                if (versionRange == null) {
                    versionRange = of(parseSinglePart(part));
                }
                else {
                    versionRange.add(parseSinglePart(part));
                }
            }
            return versionRange;
        }
        return of(parseSinglePart(str));
    }
    
    private static Range<ProtocolVersion> parseSinglePart(final String part) {
        if (part.startsWith("<= ")) {
            return (Range<ProtocolVersion>)Range.atMost((Comparable)ProtocolVersion.getClosest(part.substring(3)));
        }
        if (part.startsWith(">= ")) {
            return (Range<ProtocolVersion>)Range.atLeast((Comparable)ProtocolVersion.getClosest(part.substring(3)));
        }
        if (part.contains(" - ")) {
            final String[] rangeParts = part.split(" - ");
            final ProtocolVersion min = ProtocolVersion.getClosest(rangeParts[0]);
            final ProtocolVersion max = ProtocolVersion.getClosest(rangeParts[1]);
            return (Range<ProtocolVersion>)Range.open((Comparable)min, (Comparable)max);
        }
        return (Range<ProtocolVersion>)Range.singleton((Comparable)ProtocolVersion.getClosest(part));
    }
}
