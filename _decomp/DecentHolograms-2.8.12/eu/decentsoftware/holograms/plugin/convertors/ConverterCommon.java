// 
// Decompiled by Procyon v0.6.0
// 

package eu.decentsoftware.holograms.plugin.convertors;

import lombok.Generated;
import java.io.File;
import eu.decentsoftware.holograms.api.actions.Action;
import eu.decentsoftware.holograms.api.actions.ActionType;
import eu.decentsoftware.holograms.api.actions.ClickType;
import eu.decentsoftware.holograms.api.holograms.HologramPage;
import eu.decentsoftware.holograms.api.holograms.HologramLine;
import eu.decentsoftware.holograms.api.holograms.Hologram;
import eu.decentsoftware.holograms.api.utils.Log;
import eu.decentsoftware.holograms.api.DecentHolograms;
import java.util.List;
import org.bukkit.Location;

public final class ConverterCommon
{
    public static void createHologram(final ConvertorResult convertorResult, final String name, final Location location, final List<String> lines, final DecentHolograms plugin) {
        if (plugin.getHologramManager().containsHologram(name)) {
            Log.warn("A hologram with name '%s' already exists, skipping...", name);
            convertorResult.addSkipped();
            return;
        }
        final Hologram hologram = new Hologram(name, location);
        final HologramPage page = hologram.getPage(0);
        plugin.getHologramManager().registerHologram(hologram);
        lines.forEach(line -> page.addLine(new HologramLine(page, page.getNextLineLocation(), line)));
        hologram.save();
        convertorResult.addSuccess();
    }
    
    public static void createHologramPages(final ConvertorResult convertorResult, final String name, final Location location, final List<List<String>> pages, final DecentHolograms plugin) {
        if (plugin.getHologramManager().containsHologram(name)) {
            Log.warn("A hologram with name '%s' already exists, skipping...", name);
            convertorResult.addSkipped();
            return;
        }
        final Hologram hologram = new Hologram(name, location);
        for (int i = 0; i < pages.size(); ++i) {
            if (i != 0) {
                hologram.addPage();
            }
            final HologramPage page = hologram.getPage(i);
            final List<String> lines = pages.get(i);
            lines.forEach(line -> page.addLine(new HologramLine(page, page.getNextLineLocation(), line)));
            page.addAction(ClickType.LEFT, new Action(ActionType.PREV_PAGE, hologram.getName()));
            page.addAction(ClickType.RIGHT, new Action(ActionType.NEXT_PAGE, hologram.getName()));
        }
        plugin.getHologramManager().registerHologram(hologram);
        hologram.save();
        convertorResult.addSuccess();
    }
    
    public static boolean notValidFile(final File file, final String fileName) {
        return file == null || !file.exists() || file.isDirectory() || !file.getName().equals(fileName);
    }
    
    @Generated
    private ConverterCommon() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
}
