// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.api;

import lombok.Generated;
import eu.decentsoftware.holograms.api.holograms.enums.HologramLineType;
import org.bukkit.entity.Player;
import eu.decentsoftware.holograms.api.utils.items.HologramItem;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import javax.annotation.Nullable;
import java.util.Iterator;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import org.apache.commons.lang.Validate;
import java.util.List;
import java.util.ArrayList;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import org.bukkit.Location;

public final class DHAPI
{
    public static Hologram createHologram(final String name, final Location location) throws IllegalArgumentException {
        return createHologram(name, location, false);
    }
    
    public static Hologram createHologram(final String name, final Location location, final boolean saveToFile) throws IllegalArgumentException {
        return createHologram(name, location, saveToFile, new ArrayList<String>());
    }
    
    public static Hologram createHologram(final String name, final Location location, final List<String> lines) throws IllegalArgumentException {
        return createHologram(name, location, false, lines);
    }
    
    public static Hologram createHologram(final String name, final Location location, final boolean saveToFile, final List<String> lines) throws IllegalArgumentException {
        Validate.notNull((Object)name);
        Validate.notNull((Object)location);
        if (!name.matches("[a-zA-Z0-9_-]+")) {
            throw new IllegalArgumentException(String.format("Hologram name can only contain alphanumeric characters, underscores and dashes! (%s)", name));
        }
        if (Hologram.getCachedHologramNames().contains(name)) {
            throw new IllegalArgumentException(String.format("Hologram with that name already exists! (%s)", name));
        }
        final Hologram hologram = new Hologram(name, location, saveToFile);
        final HologramPage page = hologram.getPage(0);
        if (lines != null) {
            for (final String line : lines) {
                final HologramLine hologramLine = new HologramLine(page, page.getNextLineLocation(), line);
                page.addLine(hologramLine);
            }
        }
        hologram.showAll();
        hologram.save();
        return hologram;
    }
    
    public static void moveHologram(final String name, final Location location) throws IllegalArgumentException {
        Validate.notNull((Object)name);
        Validate.notNull((Object)location);
        final Hologram hologram = getHologram(name);
        if (hologram != null) {
            moveHologram(hologram, location);
        }
    }
    
    public static void moveHologram(final Hologram hologram, final Location location) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        Validate.notNull((Object)location);
        final Location hologramLocation = hologram.getLocation();
        hologramLocation.setWorld(location.getWorld());
        hologramLocation.setX(location.getX());
        hologramLocation.setY(location.getY());
        hologramLocation.setZ(location.getZ());
        hologram.setLocation(hologramLocation);
        hologram.realignLines();
        hologram.save();
    }
    
    public static void updateHologram(final String name) {
        Validate.notNull((Object)name);
        final Hologram hologram = getHologram(name);
        if (hologram != null) {
            hologram.updateAll(true);
        }
    }
    
    public static void removeHologram(final String name) {
        Validate.notNull((Object)name);
        final Hologram hologram = getHologram(name);
        if (hologram != null) {
            hologram.delete();
        }
    }
    
    public static HologramLine createHologramLine(final HologramPage parent, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)parent);
        Validate.notNull((Object)content);
        return new HologramLine(parent, parent.getNextLineLocation(), content);
    }
    
    public static HologramLine createHologramLine(final HologramPage parent, final Location location, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)parent);
        Validate.notNull((Object)location);
        Validate.notNull((Object)content);
        return new HologramLine(parent, location, content);
    }
    
    public static HologramPage addHologramPage(final Hologram hologram) throws IllegalArgumentException {
        return addHologramPage(hologram, null);
    }
    
    public static HologramPage addHologramPage(final Hologram hologram, final List<String> lines) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        final HologramPage page = hologram.addPage();
        if (lines != null && !lines.isEmpty()) {
            for (final String content : lines) {
                final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
                page.addLine(line);
            }
        }
        hologram.save();
        return page;
    }
    
    public static HologramPage insertHologramPage(final Hologram hologram, final int index) throws IllegalArgumentException {
        return insertHologramPage(hologram, index, null);
    }
    
    public static HologramPage insertHologramPage(final Hologram hologram, final int index, final List<String> lines) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        final HologramPage page = hologram.insertPage(index);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        if (lines != null && !lines.isEmpty()) {
            for (final String content : lines) {
                final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
                page.addLine(line);
            }
        }
        hologram.save();
        return page;
    }
    
    @Nullable
    public static HologramPage removeHologramPage(final Hologram hologram, final int index) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        final HologramPage page = hologram.removePage(index);
        hologram.save();
        return page;
    }
    
    @Nullable
    public static Hologram getHologram(final String name) throws IllegalArgumentException {
        Validate.notNull((Object)name);
        return Hologram.getCachedHologram(name);
    }
    
    @Nullable
    public static HologramPage getHologramPage(final Hologram hologram, final int index) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        return hologram.getPage(index);
    }
    
    @Nullable
    public static HologramLine getHologramLine(final HologramPage page, final int index) throws IllegalArgumentException {
        Validate.notNull((Object)page);
        return page.getLine(index);
    }
    
    public static HologramLine addHologramLine(final Hologram hologram, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        return addHologramLine(hologram, new ItemStack(material));
    }
    
    public static HologramLine addHologramLine(final Hologram hologram, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        return addHologramLine(hologram, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static HologramLine addHologramLine(final Hologram hologram, final String content) throws IllegalArgumentException {
        return addHologramLine(hologram, 0, content);
    }
    
    public static HologramLine addHologramLine(final Hologram hologram, final int pageIndex, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        Validate.notNull((Object)content);
        final HologramPage page = hologram.getPage(pageIndex);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        return addHologramLine(page, content);
    }
    
    public static HologramLine addHologramLine(final HologramPage page, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        return addHologramLine(page, new ItemStack(material));
    }
    
    public static HologramLine addHologramLine(final HologramPage page, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        return addHologramLine(page, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static HologramLine addHologramLine(final HologramPage page, final String content) throws IllegalArgumentException {
        final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
        page.addLine(line);
        page.getParent().save();
        return line;
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int lineIndex, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        return insertHologramLine(hologram, lineIndex, new ItemStack(material));
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int lineIndex, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        return insertHologramLine(hologram, 0, lineIndex, item);
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int lineIndex, final String content) throws IllegalArgumentException {
        return insertHologramLine(hologram, 0, lineIndex, content);
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        return insertHologramLine(hologram, pageIndex, lineIndex, new ItemStack(material));
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        return insertHologramLine(hologram, pageIndex, lineIndex, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static HologramLine insertHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        final HologramPage page = hologram.getPage(pageIndex);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        return insertHologramLine(page, lineIndex, content);
    }
    
    public static HologramLine insertHologramLine(final HologramPage page, final int index, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        return insertHologramLine(page, index, new ItemStack(material));
    }
    
    public static HologramLine insertHologramLine(final HologramPage page, final int index, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        return insertHologramLine(page, index, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static HologramLine insertHologramLine(final HologramPage page, final int index, final String content) throws IllegalArgumentException {
        final HologramLine oldLine = page.getLine(index);
        if (oldLine == null) {
            throw new IllegalArgumentException("Given line index is out of bounds for the hologram page.");
        }
        final HologramLine line = new HologramLine(page, oldLine.getLocation().clone(), content);
        page.insertLine(index, line);
        page.getParent().save();
        return line;
    }
    
    public static void setHologramLine(final HologramLine line, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        setHologramLine(line, new ItemStack(material));
    }
    
    public static void setHologramLine(final HologramLine line, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        setHologramLine(line, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static void setHologramLine(final HologramLine line, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)line);
        Validate.notNull((Object)content);
        if (line.getContent().equals(content)) {
            return;
        }
        final HologramLineType prevType = line.getType();
        final HologramPage parent = line.getParent();
        line.setContent(content);
        if (prevType != line.getType() || cannotBeUpdated(prevType)) {
            final Player[] viewers = line.getViewerPlayers().toArray(new Player[0]);
            line.hide(new Player[0]);
            line.setContent(content);
            line.show(viewers);
            if (parent != null) {
                parent.realignLines();
            }
        }
        if (parent != null) {
            parent.getParent().save();
        }
    }
    
    private static boolean cannotBeUpdated(final HologramLineType lineType) {
        return lineType == HologramLineType.ENTITY;
    }
    
    public static void setHologramLine(final HologramPage page, final int lineIndex, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        setHologramLine(page, lineIndex, new ItemStack(material));
    }
    
    public static void setHologramLine(final HologramPage page, final int lineIndex, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        setHologramLine(page, lineIndex, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static void setHologramLine(final HologramPage page, final int lineIndex, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)page);
        Validate.notNull((Object)content);
        final HologramLine line = page.getLine(lineIndex);
        if (line == null) {
            throw new IllegalArgumentException("Given line index is out of bounds for the hologram page.");
        }
        setHologramLine(line, content);
    }
    
    public static void setHologramLine(final Hologram hologram, final int lineIndex, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        setHologramLine(hologram, lineIndex, new ItemStack(material));
    }
    
    public static void setHologramLine(final Hologram hologram, final int lineIndex, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        setHologramLine(hologram, lineIndex, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static void setHologramLine(final Hologram hologram, final int lineIndex, final String content) throws IllegalArgumentException {
        setHologramLine(hologram, 0, lineIndex, content);
    }
    
    public static void setHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final Material material) throws IllegalArgumentException {
        Validate.notNull((Object)material);
        setHologramLine(hologram, pageIndex, lineIndex, new ItemStack(material));
    }
    
    public static void setHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final ItemStack item) throws IllegalArgumentException {
        Validate.notNull((Object)item);
        setHologramLine(hologram, pageIndex, lineIndex, "#ICON:" + HologramItem.fromItemStack(item).getContent());
    }
    
    public static void setHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex, final String content) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        Validate.notNull((Object)content);
        final HologramPage page = hologram.getPage(pageIndex);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        final HologramLine line = page.getLine(lineIndex);
        if (line == null) {
            throw new IllegalArgumentException("Given line index is out of bounds for the hologram page.");
        }
        setHologramLine(line, content);
    }
    
    @Nullable
    public static HologramLine removeHologramLine(final Hologram hologram, final int lineIndex) throws IllegalArgumentException {
        return removeHologramLine(hologram, 0, lineIndex);
    }
    
    @Nullable
    public static HologramLine removeHologramLine(final Hologram hologram, final int pageIndex, final int lineIndex) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        final HologramPage page = hologram.getPage(pageIndex);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        final HologramLine line = page.removeLine(lineIndex);
        hologram.save();
        return line;
    }
    
    @Nullable
    public static HologramLine removeHologramLine(final HologramPage page, final int lineIndex) throws IllegalArgumentException {
        Validate.notNull((Object)page);
        final HologramLine line = page.removeLine(lineIndex);
        page.getParent().save();
        return line;
    }
    
    public static void setHologramLines(final Hologram hologram, final List<String> lines) throws IllegalArgumentException {
        setHologramLines(hologram, 0, lines);
    }
    
    public static void setHologramLines(final Hologram hologram, final int pageIndex, final List<String> lines) throws IllegalArgumentException {
        Validate.notNull((Object)hologram);
        Validate.notNull((Object)lines);
        final HologramPage page = hologram.getPage(pageIndex);
        if (page == null) {
            throw new IllegalArgumentException("Given page index is out of bounds for the hologram.");
        }
        while (page.size() > lines.size()) {
            page.removeLine(page.size() - 1);
        }
        for (int i = 0; i < lines.size(); ++i) {
            final String content = lines.get(i);
            if (page.size() > i) {
                setHologramLine(page, i, content);
            }
            else {
                final HologramLine line = new HologramLine(page, page.getNextLineLocation(), content);
                page.addLine(line);
            }
        }
        hologram.realignLines();
        hologram.updateAll(true);
        hologram.save();
    }
    
    @Generated
    private DHAPI() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
