// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.elementutilities.cooldown.data;

import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.datetime.TimeFormatter;
import java.time.Duration;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.cwutils.datetime.Expireable;

record CooldownData(String cooldownKey, Expireable cooldownDuration) {
    public Placeholders getPlaceholders() {
        return Placeholder.add("cooldown", TimeFormatter.getFormattedTime(Duration.ofMillis(this.cooldownDuration.getExpireAfterTime() + 1000L)));
    }
}
