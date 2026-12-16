// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.kit;

import lombok.Generated;
import java.util.Random;
import java.util.ArrayList;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Lists;
import java.util.List;
import me.realized.duels.api.event.kit.KitRemoveEvent;
import org.bukkit.command.CommandSender;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import me.realized.duels.api.kit.Kit;
import me.realized.duels.api.event.kit.KitCreateEvent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.Nullable;
import java.util.Objects;
import org.jetbrains.annotations.NotNull;
import java.io.Writer;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Iterator;
import java.io.Reader;
import me.realized.duels.util.Log;
import me.realized.duels.util.StringUtil;
import me.realized.duels.data.KitData;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.core.type.TypeReference;
import me.realized.duels.util.json.JsonUtil;
import java.io.InputStream;
import java.io.InputStreamReader;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Charsets;
import java.io.FileInputStream;
import me.realized.duels.util.io.FileUtil;
import me.realized.duels.util.gui.AbstractGui;
import me.realized.duels.util.inventory.ItemBuilder;
import org.bukkit.Material;
import me.realized.duels.util.compat.Items;
import me.realized.duels.util.gui.Button;
import java.util.Collection;
import java.util.LinkedHashMap;
import me.realized.duels.util.gui.MultiPageGui;
import java.util.Map;
import java.io.File;
import me.realized.duels.config.Lang;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.api.kit.KitManager;
import me.realized.duels.util.Loadable;

public class KitManagerImpl implements Loadable, KitManager
{
    private static final String FILE_NAME = "kits.json";
    private static final String ERROR_NOT_ALPHANUMERIC = "Could not load kit %s: Name is not alphanumeric.";
    private static final String KITS_LOADED = "Loaded %s kit(s).";
    private final DuelsPlugin plugin;
    private final Config config;
    private final Lang lang;
    private final File file;
    private final Map<String, KitImpl> kits;
    private MultiPageGui<DuelsPlugin> gui;
    
    public KitManagerImpl(final DuelsPlugin plugin) {
        this.kits = new LinkedHashMap<String, KitImpl>();
        this.plugin = plugin;
        this.config = plugin.getConfiguration();
        this.lang = plugin.getLang();
        this.file = new File(plugin.getDataFolder(), "kits.json");
    }
    
    @Override
    public void handleLoad() throws IOException {
        (this.gui = new MultiPageGui<DuelsPlugin>(this.plugin, this.lang.getMessage("GUI.kit-selector.title"), this.config.getKitSelectorRows(), this.kits.values())).setSpaceFiller(Items.from(this.config.getKitSelectorFillerType()));
        this.gui.setPrevButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.previous-page.name")).build());
        this.gui.setNextButton(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.next-page.name")).build());
        this.gui.setEmptyIndicator(ItemBuilder.of(Material.PAPER).name(this.lang.getMessage("GUI.kit-selector.buttons.empty.name")).build());
        this.plugin.getGuiListener().addGui(this.gui);
        if (FileUtil.checkNonEmpty(this.file, true)) {
            try (final Reader reader = new InputStreamReader(new FileInputStream(this.file), Charsets.UTF_8)) {
                final Map<String, KitData> data = (Map<String, KitData>)JsonUtil.getObjectMapper().readValue(reader, (TypeReference)new TypeReference<LinkedHashMap<String, KitData>>() {});
                if (data != null) {
                    for (final Map.Entry<String, KitData> entry : data.entrySet()) {
                        if (!StringUtil.isAlphanumeric(entry.getKey())) {
                            Log.warn(this, String.format("Could not load kit %s: Name is not alphanumeric.", entry.getKey()));
                        }
                        else {
                            this.kits.put(entry.getKey(), entry.getValue().toKit(this.plugin));
                        }
                    }
                }
            }
        }
        Log.info(this, String.format("Loaded %s kit(s).", this.kits.size()));
        this.gui.calculatePages();
    }
    
    @Override
    public void handleUnload() {
        if (this.gui != null) {
            this.plugin.getGuiListener().removeGui(this.gui);
        }
        this.kits.clear();
    }
    
    void saveKits() {
        final Map<String, KitData> data = new LinkedHashMap<String, KitData>();
        for (final Map.Entry<String, KitImpl> entry : this.kits.entrySet()) {
            data.put(entry.getKey(), KitData.fromKit(entry.getValue()));
        }
        try (final Writer writer = new OutputStreamWriter(new FileOutputStream(this.file), Charsets.UTF_8)) {
            JsonUtil.getObjectWriter().writeValue(writer, (Object)data);
            writer.flush();
        }
        catch (final IOException ex) {
            Log.error(this, ex.getMessage(), ex);
        }
    }
    
    @Nullable
    @Override
    public KitImpl get(@NotNull final String name) {
        Objects.requireNonNull(name, "name");
        return this.kits.get(name);
    }
    
    public KitImpl create(@NotNull final Player creator, @NotNull final String name, final boolean override) {
        Objects.requireNonNull(creator, "creator");
        Objects.requireNonNull(name, "name");
        if (!StringUtil.isAlphanumeric(name) || (!override && this.kits.containsKey(name))) {
            return null;
        }
        final KitImpl kit = new KitImpl(this.plugin, name, creator);
        this.kits.put(name, kit);
        this.saveKits();
        final KitCreateEvent event = new KitCreateEvent(creator, kit);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.gui.calculatePages();
        return kit;
    }
    
    @Nullable
    @Override
    public KitImpl create(@NotNull final Player creator, @NotNull final String name) {
        return this.create(creator, name, false);
    }
    
    @Nullable
    @Override
    public KitImpl remove(@Nullable final CommandSender source, @NotNull final String name) {
        Objects.requireNonNull(name, "name");
        final KitImpl kit = this.kits.remove(name);
        if (kit == null) {
            return null;
        }
        kit.setRemoved(true);
        this.plugin.getArenaManager().clearBinds(kit);
        this.saveKits();
        final KitRemoveEvent event = new KitRemoveEvent(source, kit);
        Bukkit.getPluginManager().callEvent((Event)event);
        this.gui.calculatePages();
        return kit;
    }
    
    @Nullable
    @Override
    public KitImpl remove(@NotNull final String name) {
        return this.remove((CommandSender)null, name);
    }
    
    @NotNull
    @Override
    public List<Kit> getKits() {
        return Collections.unmodifiableList((List<? extends Kit>)Lists.newArrayList((Iterable)this.kits.values()));
    }
    
    public List<KitImpl> getKitsImpl() {
        return Collections.unmodifiableList((List<? extends KitImpl>)Lists.newArrayList((Iterable)this.kits.values()));
    }
    
    public KitImpl getRandomKit() {
        return this.getRandomKit(null);
    }
    
    public KitImpl getRandomKit(final Collection<String> limit) {
        List<KitImpl> tmp = Collections.unmodifiableList((List<? extends KitImpl>)Lists.newArrayList((Iterable)this.kits.values()));
        if (limit != null) {
            final List<KitImpl> newTmp = new ArrayList<KitImpl>();
            for (final KitImpl kit : tmp) {
                if (limit.contains(kit.getName())) {
                    newTmp.add(kit);
                }
            }
            tmp = newTmp;
        }
        if (tmp.isEmpty()) {
            return null;
        }
        return tmp.get(new Random().nextInt(tmp.size()));
    }
    
    public List<String> getNames(final boolean nokit) {
        final List<String> names = new ArrayList<String>(this.kits.keySet());
        if (nokit) {
            names.add("-");
        }
        return names;
    }
    
    @Generated
    public MultiPageGui<DuelsPlugin> getGui() {
        return this.gui;
    }
}
