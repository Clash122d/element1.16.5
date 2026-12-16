// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementmetrics.common;

import lombok.Generated;
import java.util.function.Consumer;

public class DataChecker<T>
{
    private final CheckerValue<T> onValueTrue;
    private final CheckerValue<T> onValueFalse;
    private boolean currentValue;
    
    public DataChecker(final Consumer<T> onValueTrue, final Consumer<T> onValueFalse, final boolean startValue, final long maxCooldown) {
        this.onValueTrue = new CheckerValue<T>(onValueTrue, maxCooldown);
        this.onValueFalse = new CheckerValue<T>(onValueFalse, maxCooldown);
        this.currentValue = startValue;
    }
    
    public void check(final boolean value, final T data) {
        if (value) {
            if (!this.currentValue) {
                this.currentValue = true;
                this.onValueTrue.accept(data);
            }
        }
        else if (this.currentValue) {
            this.currentValue = false;
            this.onValueFalse.accept(data);
        }
    }
    
    private static class CheckerValue<T>
    {
        private final Consumer<T> consumer;
        private final long maxCooldown;
        private long time;
        
        public void accept(final T data) {
            if (this.consumer == null) {
                return;
            }
            if (System.currentTimeMillis() - this.time > this.maxCooldown) {
                this.time = System.currentTimeMillis();
                this.consumer.accept(data);
            }
        }
        
        @Generated
        public CheckerValue(final Consumer<T> consumer, final long maxCooldown) {
            this.time = System.currentTimeMillis();
            this.consumer = consumer;
            this.maxCooldown = maxCooldown;
        }
        
        @Generated
        public Consumer<T> getConsumer() {
            return this.consumer;
        }
        
        @Generated
        public long getMaxCooldown() {
            return this.maxCooldown;
        }
        
        @Generated
        public long getTime() {
            return this.time;
        }
        
        @Generated
        public void setTime(final long time) {
            this.time = time;
        }
        
        @Generated
        @Override
        public boolean equals(final Object o) {
            if (o == this) {
                return true;
            }
            if (!(o instanceof CheckerValue)) {
                return false;
            }
            final CheckerValue<?> other = (CheckerValue<?>)o;
            if (!other.canEqual(this)) {
                return false;
            }
            if (this.getMaxCooldown() != other.getMaxCooldown()) {
                return false;
            }
            if (this.getTime() != other.getTime()) {
                return false;
            }
            final Object this$consumer = this.getConsumer();
            final Object other$consumer = other.getConsumer();
            if (this$consumer == null) {
                if (other$consumer == null) {
                    return true;
                }
            }
            else if (this$consumer.equals(other$consumer)) {
                return true;
            }
            return false;
        }
        
        @Generated
        protected boolean canEqual(final Object other) {
            return other instanceof CheckerValue;
        }
        
        @Generated
        @Override
        public int hashCode() {
            final int PRIME = 59;
            int result = 1;
            final long $maxCooldown = this.getMaxCooldown();
            result = result * 59 + (int)($maxCooldown >>> 32 ^ $maxCooldown);
            final long $time = this.getTime();
            result = result * 59 + (int)($time >>> 32 ^ $time);
            final Object $consumer = this.getConsumer();
            result = result * 59 + (($consumer == null) ? 43 : $consumer.hashCode());
            return result;
        }
        
        @Generated
        @Override
        public String toString() {
            return "DataChecker.CheckerValue(consumer=" + String.valueOf(this.getConsumer()) + ", maxCooldown=" + this.getMaxCooldown() + ", time=" + this.getTime();
        }
    }
}
