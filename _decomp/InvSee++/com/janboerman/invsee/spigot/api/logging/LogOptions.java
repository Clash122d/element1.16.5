// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.api.logging;

import java.util.Objects;
import com.janboerman.invsee.utils.Compat;
import java.util.Collections;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import java.util.EnumMap;
import java.util.EnumSet;

public class LogOptions implements Cloneable
{
    public static final String FORMAT_SERVER_LOG_FILE = "\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
    public static final String FORMAT_PLUGIN_LOG_FILE = "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
    public static final String FORMAT_SPECTATOR_LOG_FILE = "\n[<date> <time>] [<level>]:\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
    public static final String FORMAT_CONSOLE = "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
    private LogGranularity granularity;
    private EnumSet<LogTarget> logTargets;
    private EnumMap<LogTarget, String> formats;
    
    private LogOptions(final LogGranularity granularity, final Set<LogTarget> logTargets, final Map<LogTarget, String> formats) {
        this.granularity = granularity;
        this.logTargets = ((logTargets == null) ? null : (logTargets.isEmpty() ? EnumSet.noneOf(LogTarget.class) : EnumSet.copyOf(logTargets)));
        this.formats = ((formats == null) ? null : (formats.isEmpty() ? new EnumMap<LogTarget, String>(LogTarget.class) : new EnumMap<LogTarget, String>(formats)));
    }
    
    public LogOptions() {
    }
    
    @Deprecated
    public static LogOptions of(final LogGranularity granularity, final Set<LogTarget> logTargets) {
        return new LogOptions(granularity, logTargets, null);
    }
    
    public static LogOptions of(final LogGranularity granularity, final Set<LogTarget> logTargets, final EnumMap<LogTarget, String> formats) {
        return new LogOptions(granularity, logTargets, formats);
    }
    
    public static boolean isEmpty(final LogOptions options) {
        if (options == null) {
            return true;
        }
        final LogGranularity granularity = options.granularity;
        final Set<LogTarget> targets = options.logTargets;
        return granularity == null || granularity == LogGranularity.LOG_NEVER || targets == null || targets.isEmpty();
    }
    
    public static LogOptions empty() {
        return new LogOptions(LogGranularity.LOG_NEVER, EnumSet.noneOf(LogTarget.class), new EnumMap<LogTarget, String>(LogTarget.class));
    }
    
    public LogOptions clone() {
        return new LogOptions(this.getGranularity(), this.getTargets(), this.getFormats());
    }
    
    public LogOptions withGranularity(final LogGranularity granularity) {
        this.granularity = granularity;
        return this;
    }
    
    public LogOptions withLogTargets(final Collection<LogTarget> logTargets) {
        this.logTargets = ((logTargets == null) ? null : EnumSet.copyOf(logTargets));
        return this;
    }
    
    public LogOptions withFormats(final Map<LogTarget, String> logFormats) {
        this.formats = ((logFormats == null) ? null : new EnumMap<LogTarget, String>(logFormats));
        return this;
    }
    
    public LogGranularity getGranularity() {
        if (this.granularity == null) {
            return LogGranularity.LOG_ON_CLOSE;
        }
        return this.granularity;
    }
    
    public Set<LogTarget> getTargets() {
        if (this.logTargets == null) {
            return EnumSet.allOf(LogTarget.class);
        }
        return Collections.unmodifiableSet((Set<? extends LogTarget>)this.logTargets);
    }
    
    public Map<LogTarget, String> getFormats() {
        if (this.formats == null) {
            return Compat.mapOfEntries(Compat.mapEntry(LogTarget.SERVER_LOG_FILE, "\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>"), Compat.mapEntry(LogTarget.PLUGIN_LOG_FILE, "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>"), Compat.mapEntry(LogTarget.SPECTATOR_LOG_FILE, "\n[<date> <time>] [<level>]:\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>"), Compat.mapEntry(LogTarget.CONSOLE, "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>"));
        }
        return Collections.unmodifiableMap((Map<? extends LogTarget, ? extends String>)this.formats);
    }
    
    public String getFormat(final LogTarget logTarget) {
        if (logTarget == null) {
            return "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
        }
        if (this.formats != null && this.formats.containsKey(logTarget)) {
            return this.formats.get(logTarget);
        }
        switch (logTarget) {
            case SERVER_LOG_FILE: {
                return "\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
            }
            case PLUGIN_LOG_FILE: {
                return "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
            }
            case SPECTATOR_LOG_FILE: {
                return "\n[<date> <time>] [<level>]:\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
            }
            case CONSOLE: {
                return "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>";
            }
            default: {
                throw new RuntimeException("Unrecognised LogTarget: " + logTarget);
            }
        }
    }
    
    public static EnumMap<LogTarget, String> defaultLogFormats() {
        final EnumMap<LogTarget, String> map = new EnumMap<LogTarget, String>(LogTarget.class);
        map.put(LogTarget.SERVER_LOG_FILE, "\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>");
        map.put(LogTarget.PLUGIN_LOG_FILE, "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>");
        map.put(LogTarget.SPECTATOR_LOG_FILE, "\n[<date> <time>] [<level>]:\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>");
        map.put(LogTarget.CONSOLE, "\n[<date> <time>] [<level>]:\nSpectator UUID: <spectator_uuid>\nSpectator Name: <spectator_name>\nTaken         : <taken>\nGiven         : <given>\nTarget        : <target>");
        return map;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof LogOptions)) {
            return false;
        }
        final LogOptions that = (LogOptions)o;
        return this.getGranularity() == that.getGranularity() && Objects.equals(this.getTargets(), that.getTargets());
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.getGranularity(), this.getTargets());
    }
    
    @Override
    public String toString() {
        return "LogOptions{granularity=" + this.getGranularity() + ",logTargets=" + this.getTargets() + "}";
    }
}
