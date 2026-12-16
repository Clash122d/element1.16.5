// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.time.Duration;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import java.time.Clock;

public class ClockHelper
{
    private static final Clock TICK_9;
    private static final Clock TICK_8;
    private static final Clock TICK_7;
    private static final Clock TICK_6;
    private static final Clock TICK_5;
    private static final Clock TICK_4;
    private static final Clock TICK_3;
    private static final Clock TICK_2;
    private static final Clock TICK_1;
    private static final Clock TICK_0;
    
    public static Clock forPrecision(final Integer precision, final SharedSessionContractImplementor session) {
        return forPrecision(precision, session, 9);
    }
    
    public static Clock forPrecision(final Integer precision, final SharedSessionContractImplementor session, final int maxPrecision) {
        int resolvedPrecision;
        if (precision == null) {
            resolvedPrecision = session.getJdbcServices().getDialect().getDefaultTimestampPrecision();
        }
        else {
            resolvedPrecision = precision;
        }
        final Clock baseClock = session.getFactory().getProperties().get("hibernate.testing.clock");
        return forPrecision(baseClock, resolvedPrecision, maxPrecision);
    }
    
    public static Clock forPrecision(final int resolvedPrecision, final int maxPrecision) {
        return forPrecision(null, resolvedPrecision, maxPrecision);
    }
    
    public static Clock forPrecision(final Clock baseClock, final int resolvedPrecision, final int maxPrecision) {
        switch (Math.min(resolvedPrecision, maxPrecision)) {
            case 0: {
                return (baseClock == null) ? ClockHelper.TICK_0 : Clock.tick(baseClock, Duration.ofNanos(1000000000L));
            }
            case 1: {
                return (baseClock == null) ? ClockHelper.TICK_1 : Clock.tick(baseClock, Duration.ofNanos(100000000L));
            }
            case 2: {
                return (baseClock == null) ? ClockHelper.TICK_2 : Clock.tick(baseClock, Duration.ofNanos(10000000L));
            }
            case 3: {
                return (baseClock == null) ? ClockHelper.TICK_3 : Clock.tick(baseClock, Duration.ofNanos(1000000L));
            }
            case 4: {
                return (baseClock == null) ? ClockHelper.TICK_4 : Clock.tick(baseClock, Duration.ofNanos(100000L));
            }
            case 5: {
                return (baseClock == null) ? ClockHelper.TICK_5 : Clock.tick(baseClock, Duration.ofNanos(10000L));
            }
            case 6: {
                return (baseClock == null) ? ClockHelper.TICK_6 : Clock.tick(baseClock, Duration.ofNanos(1000L));
            }
            case 7: {
                return (baseClock == null) ? ClockHelper.TICK_7 : Clock.tick(baseClock, Duration.ofNanos(100L));
            }
            case 8: {
                return (baseClock == null) ? ClockHelper.TICK_8 : Clock.tick(baseClock, Duration.ofNanos(10L));
            }
            case 9: {
                return (baseClock == null) ? ClockHelper.TICK_9 : baseClock;
            }
            default: {
                throw new IllegalArgumentException("Illegal precision: " + resolvedPrecision);
            }
        }
    }
    
    static {
        TICK_9 = Clock.systemDefaultZone();
        TICK_8 = forPrecision(ClockHelper.TICK_9, 8, 9);
        TICK_7 = forPrecision(ClockHelper.TICK_9, 7, 9);
        TICK_6 = forPrecision(ClockHelper.TICK_9, 6, 9);
        TICK_5 = forPrecision(ClockHelper.TICK_9, 5, 9);
        TICK_4 = forPrecision(ClockHelper.TICK_9, 4, 9);
        TICK_3 = forPrecision(ClockHelper.TICK_9, 3, 9);
        TICK_2 = forPrecision(ClockHelper.TICK_9, 2, 9);
        TICK_1 = forPrecision(ClockHelper.TICK_9, 1, 9);
        TICK_0 = forPrecision(ClockHelper.TICK_9, 0, 9);
    }
}
