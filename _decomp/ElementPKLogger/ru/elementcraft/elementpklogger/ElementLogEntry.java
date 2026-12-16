// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementpklogger;

import lombok.Generated;
import java.text.SimpleDateFormat;
import org.apache.commons.lang.exception.ExceptionUtils;
import java.util.Date;
import com.projectkorra.projectkorra.event.ElementChangeDebugEvent;
import com.projectkorra.projectkorra.Element;
import org.bukkit.entity.Player;
import java.text.DateFormat;

public class ElementLogEntry implements LogEntry
{
    private final DateFormat dateFormat;
    private final long time;
    private final Player player;
    private final Element element;
    private final ElementChangeDebugEvent.Action action;
    private final Throwable throwable;
    
    @Override
    public String createLog() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(this.dateFormat.format(new Date(this.time)));
        sb.append("] [");
        sb.append("PLAYER ");
        sb.append(this.player.getName());
        sb.append("] [");
        sb.append("ELEMENT ");
        sb.append((this.element != null) ? this.element.getName() : "none");
        sb.append("] [");
        sb.append("ACTION ");
        sb.append(this.action.name());
        sb.append("]: ");
        sb.append("TH: ");
        sb.append(ExceptionUtils.getStackTrace(this.throwable));
        sb.append("\n");
        return sb.toString();
    }
    
    @Generated
    public ElementLogEntry(final long time, final Player player, final Element element, final ElementChangeDebugEvent.Action action, final Throwable throwable) {
        this.dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss.SSS");
        this.time = time;
        this.player = player;
        this.element = element;
        this.action = action;
        this.throwable = throwable;
    }
}
