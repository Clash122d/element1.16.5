// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.intervaltree;

import java.util.Comparator;

public abstract class Interval<T extends Comparable<? super T>, S>
{
    private S value;
    private T start;
    private T end;
    private boolean isStartInclusive;
    private boolean isEndInclusive;
    public static Comparator<Interval> sweepLeftToRight;
    public static Comparator<Interval> sweepRightToLeft;
    
    public Interval(final S value) {
        this.value = value;
        this.isStartInclusive = true;
        this.isEndInclusive = true;
    }
    
    public Interval(final T start, final T end, final S value, Bounded type) {
        this.value = value;
        this.start = start;
        this.end = end;
        if (type == null) {
            type = Bounded.CLOSED;
        }
        switch (type.ordinal()) {
            case 0: {
                break;
            }
            case 1: {
                this.isStartInclusive = true;
                this.isEndInclusive = true;
                break;
            }
            case 2: {
                this.isEndInclusive = true;
                break;
            }
            default: {
                this.isStartInclusive = true;
                break;
            }
        }
    }
    
    public Interval(final T se, final S value, Unbounded type) {
        this.value = value;
        if (type == null) {
            type = Unbounded.CLOSED_RIGHT;
        }
        switch (type.ordinal()) {
            case 0: {
                this.start = se;
                this.isStartInclusive = false;
                this.isEndInclusive = true;
                break;
            }
            case 1: {
                this.start = se;
                this.isStartInclusive = true;
                this.isEndInclusive = true;
                break;
            }
            case 2: {
                this.end = se;
                this.isStartInclusive = true;
                this.isEndInclusive = false;
                break;
            }
            default: {
                this.end = se;
                this.isStartInclusive = true;
                this.isEndInclusive = true;
                break;
            }
        }
    }
    
    public boolean isEmpty() {
        if (this.start == null || this.end == null) {
            return false;
        }
        final int compare = this.start.compareTo(this.end);
        return compare > 0 || (compare == 0 && (!this.isEndInclusive || !this.isStartInclusive));
    }
    
    protected abstract Interval<T, S> create(final S p0);
    
    public abstract T getMidpoint();
    
    protected Interval<T, S> create(final T start, final boolean isStartInclusive, final T end, final boolean isEndInclusive, final S value) {
        final Interval<T, S> interval = this.create(value);
        interval.start = start;
        interval.isStartInclusive = isStartInclusive;
        interval.end = end;
        interval.isEndInclusive = isEndInclusive;
        return interval;
    }
    
    public T getStart() {
        return this.start;
    }
    
    public T getEnd() {
        return this.end;
    }
    
    public boolean isStartInclusive() {
        return this.isStartInclusive;
    }
    
    public boolean isEndInclusive() {
        return this.isEndInclusive;
    }
    
    public S getValue() {
        return this.value;
    }
    
    public boolean isPoint() {
        return this.start != null && this.end != null && this.start.compareTo(this.end) == 0 && this.isStartInclusive && this.isEndInclusive;
    }
    
    public boolean contains(final T query) {
        if (this.isEmpty() || query == null) {
            return false;
        }
        final int startCompare = (this.start == null) ? 1 : query.compareTo(this.start);
        final int endCompare = (this.end == null) ? -1 : query.compareTo(this.end);
        return (startCompare > 0 && endCompare < 0) || (startCompare == 0 && this.isStartInclusive) || (endCompare == 0 && this.isEndInclusive);
    }
    
    public Interval<T, S> getIntersection(final Interval<T, S> other) {
        if (other == null || this.isEmpty() || other.isEmpty()) {
            return null;
        }
        if ((other.start == null && this.start != null) || (this.start != null && this.start.compareTo(other.start) > 0)) {
            return other.getIntersection(this);
        }
        if (this.end != null && other.start != null && (this.end.compareTo(other.start) < 0 || (this.end.compareTo(other.start) == 0 && (!this.isEndInclusive || !other.isStartInclusive)))) {
            return null;
        }
        T newStart;
        boolean isNewStartInclusive;
        if (other.start == null) {
            newStart = null;
            isNewStartInclusive = true;
        }
        else {
            newStart = other.start;
            if (this.start != null && other.start.compareTo(this.start) == 0) {
                isNewStartInclusive = (other.isStartInclusive && this.isStartInclusive);
            }
            else {
                isNewStartInclusive = other.isStartInclusive;
            }
        }
        T newEnd;
        boolean isNewEndInclusive;
        if (this.end == null) {
            newEnd = other.end;
            isNewEndInclusive = other.isEndInclusive;
        }
        else if (other.end == null) {
            newEnd = this.end;
            isNewEndInclusive = this.isEndInclusive;
        }
        else {
            final int compare = this.end.compareTo(other.end);
            if (compare == 0) {
                newEnd = this.end;
                isNewEndInclusive = (this.isEndInclusive && other.isEndInclusive);
            }
            else if (compare < 0) {
                newEnd = this.end;
                isNewEndInclusive = this.isEndInclusive;
            }
            else {
                newEnd = other.end;
                isNewEndInclusive = other.isEndInclusive;
            }
        }
        final Interval<T, S> intersection = this.create(newStart, isNewStartInclusive, newEnd, isNewEndInclusive, other.value);
        return intersection.isEmpty() ? null : intersection;
    }
    
    public boolean contains(final Interval<T, S> another) {
        if (another == null || this.isEmpty() || another.isEmpty()) {
            return false;
        }
        final Interval<T, S> intersection = this.getIntersection(another);
        return intersection != null && intersection.equals(another);
    }
    
    public boolean intersects(final Interval<T, S> query) {
        if (query == null) {
            return false;
        }
        final Interval<T, S> intersection = this.getIntersection(query);
        return intersection != null;
    }
    
    public boolean isRightOf(final T point, final boolean inclusive) {
        if (point == null || this.start == null) {
            return false;
        }
        final int compare = point.compareTo(this.start);
        if (compare != 0) {
            return compare < 0;
        }
        return !this.isStartInclusive() || !inclusive;
    }
    
    public boolean isRightOf(final T point) {
        return this.isRightOf(point, true);
    }
    
    public boolean isRightOf(final Interval<T, S> other) {
        return other != null && !other.isEmpty() && this.isRightOf(other.end, other.isEndInclusive());
    }
    
    public boolean isLeftOf(final T point, final boolean inclusive) {
        if (point == null || this.end == null) {
            return false;
        }
        final int compare = point.compareTo(this.end);
        if (compare != 0) {
            return compare > 0;
        }
        return !this.isEndInclusive() || !inclusive;
    }
    
    public boolean isLeftOf(final T point) {
        return this.isLeftOf(point, true);
    }
    
    public boolean isLeftOf(final Interval<T, S> other) {
        return other != null && !other.isEmpty() && this.isLeftOf(other.start, other.isStartInclusive());
    }
    
    private int compareStarts(final Interval<T, S> other) {
        if (this.start == null && other.start == null) {
            return 0;
        }
        if (this.start == null) {
            return -1;
        }
        if (other.start == null) {
            return 1;
        }
        final int compare = this.start.compareTo(other.start);
        if (compare != 0) {
            return compare;
        }
        if (this.isStartInclusive ^ other.isStartInclusive) {
            return this.isStartInclusive ? -1 : 1;
        }
        return 0;
    }
    
    private int compareEnds(final Interval<T, S> other) {
        if (this.end == null && other.end == null) {
            return 0;
        }
        if (this.end == null) {
            return 1;
        }
        if (other.end == null) {
            return -1;
        }
        final int compare = this.end.compareTo(other.end);
        if (compare != 0) {
            return compare;
        }
        if (this.isEndInclusive ^ other.isEndInclusive) {
            return this.isEndInclusive ? 1 : -1;
        }
        return 0;
    }
    
    protected int compareSpecialization(final Interval<T, S> other) {
        return 0;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = (this.start == null) ? 0 : this.start.hashCode();
        result = prime * result + ((this.end == null) ? 0 : this.end.hashCode());
        result = prime * result + (this.isStartInclusive ? 1 : 0);
        result = prime * result + (this.isEndInclusive ? 1 : 0);
        return result;
    }
    
    @Override
    public boolean equals(final Object obj) {
        if (!(obj instanceof Interval)) {
            return false;
        }
        final Interval<T, S> other = (Interval<T, S>)obj;
        return !(this.start == null ^ other.start == null) && !(this.value == null ^ other.value == null) && this.value.equals(other.value) && !(this.end == null ^ other.end == null) && !(this.isEndInclusive ^ other.isEndInclusive) && !(this.isStartInclusive ^ other.isStartInclusive) && (this.start == null || this.start.equals(other.start)) && (this.end == null || this.end.equals(other.end));
    }
    
    public Builder builder() {
        return new Builder(this, (Object)this.value);
    }
    
    static {
        Interval.sweepLeftToRight = ((a, b) -> {
            final int compare = a.compareStarts(b);
            if (compare != 0) {
                return compare;
            }
            else {
                final int compare2 = a.compareEnds(b);
                if (compare2 != 0) {
                    return compare2;
                }
                else {
                    return a.compareSpecialization(b);
                }
            }
        });
        Interval.sweepRightToLeft = ((a, b) -> {
            final int compare3 = b.compareEnds(a);
            if (compare3 != 0) {
                return compare3;
            }
            else {
                final int compare4 = b.compareStarts(a);
                if (compare4 != 0) {
                    return compare4;
                }
                else {
                    return a.compareSpecialization(b);
                }
            }
        });
    }
    
    public enum Bounded
    {
        OPEN, 
        CLOSED, 
        CLOSED_RIGHT, 
        CLOSED_LEFT;
    }
    
    public enum Unbounded
    {
        OPEN_LEFT, 
        CLOSED_LEFT, 
        OPEN_RIGHT, 
        CLOSED_RIGHT;
    }
    
    public class Builder
    {
        private Interval<T, S> interval;
        
        private Builder(final Interval<T, S> ref, final S value) {
            this.interval = ref.create(value);
        }
        
        public Builder greater(final T start) {
            this.interval.start = start;
            this.interval.isStartInclusive = false;
            return this;
        }
        
        public Builder greaterEqual(final T start) {
            this.interval.start = start;
            this.interval.isStartInclusive = true;
            return this;
        }
        
        public Builder less(final T end) {
            this.interval.end = end;
            this.interval.isEndInclusive = false;
            return this;
        }
        
        public Builder lessEqual(final T end) {
            this.interval.end = end;
            this.interval.isEndInclusive = true;
            return this;
        }
        
        public Interval<T, S> build() {
            return this.interval;
        }
    }
}
