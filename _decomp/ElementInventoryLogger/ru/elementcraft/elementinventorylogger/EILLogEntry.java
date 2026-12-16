// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.elementinventorylogger;

import lombok.Generated;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.bukkit.Location;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
import java.text.DecimalFormat;
import java.text.DateFormat;
import ru.elementcraft.elementpklogger.LogEntry;

public class EILLogEntry implements LogEntry
{
    private final DateFormat dateFormat;
    private final DecimalFormat decimalFormat;
    private final long time;
    private final String playerName;
    private final InventoryType inventoryType;
    private final InventoryHolder inventoryHolder;
    private final String inventoryAction;
    private final String itemStack;
    private final Location location;
    
    public String createLog() {
        final StringBuilder sb = new StringBuilder();
        sb.append("[");
        sb.append(this.dateFormat.format(new Date(this.time)));
        sb.append("]: ");
        sb.append("Pl ");
        sb.append(this.playerName);
        sb.append(": Inv: ");
        sb.append(this.inventoryType.name());
        if (this.inventoryHolder != null) {
            sb.append(": Type: ");
            sb.append(this.inventoryHolder.getClass().getSimpleName());
        }
        sb.append(": Act: ");
        sb.append(this.inventoryAction);
        sb.append(": Item: ");
        sb.append(this.itemStack);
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
    public EILLogEntry(final long time, final String playerName, final InventoryType inventoryType, final InventoryHolder inventoryHolder, final String inventoryAction, final String itemStack, final Location location) {
        this.dateFormat = new SimpleDateFormat("dd.MM.yyyy HH:mm:ss.SSS");
        this.decimalFormat = new DecimalFormat("#.##");
        this.time = time;
        this.playerName = playerName;
        this.inventoryType = inventoryType;
        this.inventoryHolder = inventoryHolder;
        this.inventoryAction = inventoryAction;
        this.itemStack = itemStack;
        this.location = location;
    }
}
