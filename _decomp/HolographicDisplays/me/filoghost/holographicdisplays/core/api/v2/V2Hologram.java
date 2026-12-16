// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.core.api.v2;

import com.gmail.filoghost.holographicdisplays.api.VisibilityManager;
import org.bukkit.World;
import org.bukkit.Location;
import com.gmail.filoghost.holographicdisplays.api.line.HologramLine;
import com.gmail.filoghost.holographicdisplays.api.line.ItemLine;
import org.bukkit.inventory.ItemStack;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;
import me.filoghost.holographicdisplays.api.hologram.VisibilitySettings;
import me.filoghost.holographicdisplays.core.tracking.LineTrackerManager;
import me.filoghost.holographicdisplays.core.base.ImmutablePosition;
import me.filoghost.holographicdisplays.core.base.BaseHologramLines;
import org.bukkit.plugin.Plugin;
import com.gmail.filoghost.holographicdisplays.api.Hologram;
import me.filoghost.holographicdisplays.core.base.BaseHologram;

class V2Hologram extends BaseHologram implements Hologram
{
    private final Plugin plugin;
    private final V2HologramManager hologramManager;
    private final BaseHologramLines<V2HologramLine> lines;
    private final V2VisibilityManager visibilityManager;
    private final long creationTimestamp;
    private boolean allowPlaceholders;
    
    V2Hologram(final ImmutablePosition position, final Plugin plugin, final LineTrackerManager lineTrackerManager, final V2HologramManager hologramManager) {
        super(position, lineTrackerManager);
        this.plugin = plugin;
        this.hologramManager = hologramManager;
        this.lines = new BaseHologramLines<V2HologramLine>(this, lineTrackerManager);
        this.visibilityManager = new V2VisibilityManager(this.getVisibilitySettings());
        this.creationTimestamp = System.currentTimeMillis();
    }
    
    @Override
    public BaseHologramLines<V2HologramLine> getLines() {
        return this.lines;
    }
    
    @Override
    public Plugin getCreatorPlugin() {
        return this.plugin;
    }
    
    @Override
    public TextLine appendTextLine(final String text) {
        final V2TextLine textLine = new V2TextLine(this, text);
        this.lines.add(textLine);
        return textLine;
    }
    
    @Override
    public ItemLine appendItemLine(final ItemStack itemStack) {
        final V2ItemLine itemLine = new V2ItemLine(this, itemStack);
        this.lines.add(itemLine);
        return itemLine;
    }
    
    @Override
    public TextLine insertTextLine(final int index, final String text) {
        final V2TextLine textLine = new V2TextLine(this, text);
        this.lines.insert(index, textLine);
        return textLine;
    }
    
    @Override
    public ItemLine insertItemLine(final int index, final ItemStack itemStack) {
        final V2ItemLine itemLine = new V2ItemLine(this, itemStack);
        this.lines.insert(index, itemLine);
        return itemLine;
    }
    
    @Override
    public HologramLine getLine(final int index) {
        return this.lines.get(index);
    }
    
    @Override
    public void removeLine(final int index) {
        this.lines.remove(index);
    }
    
    @Override
    public void clearLines() {
        this.lines.clear();
    }
    
    @Override
    public int size() {
        return this.lines.size();
    }
    
    @Override
    public double getHeight() {
        return this.lines.getHeight();
    }
    
    @Override
    public void teleport(final Location location) {
        super.setPosition(location);
    }
    
    @Override
    public void teleport(final World world, final double x, final double y, final double z) {
        super.setPosition(world, x, y, z);
    }
    
    @Override
    public Location getLocation() {
        return super.getPosition().toLocation();
    }
    
    @Override
    public double getX() {
        return super.getPosition().getX();
    }
    
    @Override
    public double getY() {
        return super.getPosition().getY();
    }
    
    @Override
    public double getZ() {
        return super.getPosition().getZ();
    }
    
    @Override
    public World getWorld() {
        return super.getWorldIfLoaded();
    }
    
    @Override
    public VisibilityManager getVisibilityManager() {
        return this.visibilityManager;
    }
    
    @Override
    public long getCreationTimestamp() {
        return this.creationTimestamp;
    }
    
    @Override
    public boolean isAllowPlaceholders() {
        return this.allowPlaceholders;
    }
    
    @Override
    public void setAllowPlaceholders(final boolean allowPlaceholders) {
        this.allowPlaceholders = allowPlaceholders;
    }
    
    @Override
    public void delete() {
        this.hologramManager.deleteHologram(this);
    }
}
