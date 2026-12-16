// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementstatsfortop;

import lombok.Generated;
import java.util.List;

public final class StatisticsRewards
{
    private final StatsType type;
    private final List<String> first;
    private final List<String> second;
    private final List<String> third;
    private final List<String> other;
    
    @Generated
    public StatisticsRewards(final StatsType type, final List<String> first, final List<String> second, final List<String> third, final List<String> other) {
        this.type = type;
        this.first = first;
        this.second = second;
        this.third = third;
        this.other = other;
    }
    
    @Generated
    public StatsType getType() {
        return this.type;
    }
    
    @Generated
    public List<String> getFirst() {
        return this.first;
    }
    
    @Generated
    public List<String> getSecond() {
        return this.second;
    }
    
    @Generated
    public List<String> getThird() {
        return this.third;
    }
    
    @Generated
    public List<String> getOther() {
        return this.other;
    }
    
    @Generated
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof StatisticsRewards)) {
            return false;
        }
        final StatisticsRewards other = (StatisticsRewards)o;
        final Object this$type = this.getType();
        final Object other$type = other.getType();
        Label_0055: {
            if (this$type == null) {
                if (other$type == null) {
                    break Label_0055;
                }
            }
            else if (this$type.equals(other$type)) {
                break Label_0055;
            }
            return false;
        }
        final Object this$first = this.getFirst();
        final Object other$first = other.getFirst();
        Label_0092: {
            if (this$first == null) {
                if (other$first == null) {
                    break Label_0092;
                }
            }
            else if (this$first.equals(other$first)) {
                break Label_0092;
            }
            return false;
        }
        final Object this$second = this.getSecond();
        final Object other$second = other.getSecond();
        Label_0129: {
            if (this$second == null) {
                if (other$second == null) {
                    break Label_0129;
                }
            }
            else if (this$second.equals(other$second)) {
                break Label_0129;
            }
            return false;
        }
        final Object this$third = this.getThird();
        final Object other$third = other.getThird();
        Label_0166: {
            if (this$third == null) {
                if (other$third == null) {
                    break Label_0166;
                }
            }
            else if (this$third.equals(other$third)) {
                break Label_0166;
            }
            return false;
        }
        final Object this$other = this.getOther();
        final Object other$other = other.getOther();
        if (this$other == null) {
            if (other$other == null) {
                return true;
            }
        }
        else if (this$other.equals(other$other)) {
            return true;
        }
        return false;
    }
    
    @Generated
    @Override
    public int hashCode() {
        final int PRIME = 59;
        int result = 1;
        final Object $type = this.getType();
        result = result * 59 + (($type == null) ? 43 : $type.hashCode());
        final Object $first = this.getFirst();
        result = result * 59 + (($first == null) ? 43 : $first.hashCode());
        final Object $second = this.getSecond();
        result = result * 59 + (($second == null) ? 43 : $second.hashCode());
        final Object $third = this.getThird();
        result = result * 59 + (($third == null) ? 43 : $third.hashCode());
        final Object $other = this.getOther();
        result = result * 59 + (($other == null) ? 43 : $other.hashCode());
        return result;
    }
    
    @Generated
    @Override
    public String toString() {
        return "StatisticsRewards(type=" + String.valueOf(this.getType()) + ", first=" + String.valueOf(this.getFirst()) + ", second=" + String.valueOf(this.getSecond()) + ", third=" + String.valueOf(this.getThird()) + ", other=" + String.valueOf(this.getOther());
    }
}
