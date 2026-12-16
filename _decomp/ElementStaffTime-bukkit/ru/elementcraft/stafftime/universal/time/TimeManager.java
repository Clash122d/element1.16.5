// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.stafftime.universal.time;

import java.time.temporal.TemporalAccessor;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.time.LocalDateTime;
import java.util.function.Function;
import java.time.ZoneId;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.stafftime.universal.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.Metadata;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00004
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\u0007\u001a\u00020\bJ\u0006\u0010	\u001a\u00020
                                                   J\u001a\u0010\u000b\u001a\u00020\b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rJ\u001a\u0010\u000f\u001a\u00020\u00102\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\rR\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0011""" }, d2 = { "Lru/elementcraft/stafftime/universal/time/TimeManager;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/stafftime/universal/Configuration;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "timezone", "", "zoneId", "Ljava/time/ZoneId;", "getDayFormatted", "dateModifier", "Ljava/util/function/Function;", "Ljava/time/LocalDateTime;", "getDayNumber", "", "universal" })
public final class TimeManager
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public TimeManager(@NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.configurationProvider = configurationProvider;
    }
    
    @NotNull
    public final String timezone() {
        return ((Configuration)this.configurationProvider.get()).getTimezone();
    }
    
    @NotNull
    public final ZoneId zoneId() {
        final ZoneId of = ZoneId.of(this.timezone());
        Intrinsics.checkNotNullExpressionValue((Object)of, "of(...)");
        return of;
    }
    
    @NotNull
    public final String getDayFormatted(@NotNull final Function<LocalDateTime, LocalDateTime> dateModifier) {
        Intrinsics.checkNotNullParameter((Object)dateModifier, "dateModifier");
        final String format = DateTimeFormatter.ofPattern("dd.MM.yyyy", new Locale("ru", "RU")).format(dateModifier.apply(LocalDateTime.now(this.zoneId())));
        Intrinsics.checkNotNullExpressionValue((Object)format, "format(...)");
        return format;
    }
    
    public final int getDayNumber(@NotNull final Function<LocalDateTime, LocalDateTime> dateModifier) {
        Intrinsics.checkNotNullParameter((Object)dateModifier, "dateModifier");
        return dateModifier.apply(LocalDateTime.now(this.zoneId())).getDayOfMonth();
    }
}
