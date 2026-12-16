// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger;

import lombok.Generated;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.bukkit.Location;
import java.text.DecimalFormat;
import java.text.DateFormat;

public class PKLogEntry implements LogEntry
{
    private final DateFormat dateFormat;
    private final DecimalFormat decimalFormat;
    private final long time;
    private final double tps;
    private final String cpu;
    private final String ability;
    private final String playerName;
    private final Location location;
    
    @Override
    public String createLog() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(this.dateFormat.format(new Date(this.time)));
        sb.append("] [");
        sb.append("TPS ");
        sb.append(this.decimalFormat.format(this.tps));
        sb.append("] [");
        sb.append("CPU ");
        sb.append(this.cpu);
        sb.append("]: ");
        sb.append("Ab: ");
        sb.append(this.ability);
        sb.append(": Pl: ");
        sb.append(this.playerName);
        sb.append(": L: ");
        this.formatLocation(this.location, sb);
        sb.append("\n");
        return sb.toString();
    }
    
    private void formatLocation(final Location location, final StringBuilder sb) {
        if (location == null) {
            sb.append("{none}");
            return;
        }
        sb.append("{");
        sb.append("W: ");
        sb.append(location.getWorld().getName());
        sb.append(" ");
        sb.append(this.decimalFormat.format(location.getX()));
        sb.append(" ");
        sb.append(this.decimalFormat.format(location.getY()));
        sb.append(" ");
        sb.append(this.decimalFormat.format(location.getZ()));
        sb.append("}");
    }
    
    @Generated
    public PKLogEntry(final long time, final double tps, final String cpu, final String ability, final String playerName, final Location location) {
        this.dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss.SSS");
        this.decimalFormat = new DecimalFormat("#.##");
        this.time = time;
        this.tps = tps;
        this.cpu = cpu;
        this.ability = ability;
        this.playerName = playerName;
        this.location = location;
    }
}
