// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shared.gui;

import java.io.IOException;
import java.io.DataOutputStream;
import net.skinsrestorer.shared.subjects.SRServerPlayer;
import net.skinsrestorer.shared.subjects.SRPlayer;
import net.skinsrestorer.shared.subjects.SRCommandSender;
import net.skinsrestorer.shared.commands.library.CommandManager;
import net.skinsrestorer.shared.plugin.SRServerAdapter;
import net.skinsrestorer.shadow.javax.inject.Inject;
import net.skinsrestorer.shadow.jbannotations.Nullable;
import java.util.Map;
import net.skinsrestorer.shared.subjects.SRForeign;
import net.skinsrestorer.shared.listeners.event.ClickEventInfo;
import java.util.function.Consumer;
import net.skinsrestorer.shared.storage.SkinStorageImpl;

public class SharedGUI
{
    public static final int HEAD_COUNT_PER_PAGE = 36;
    final SkinStorageImpl skinStorage;
    
    public <T> T createGUI(final GUIManager<T> manager, final Consumer<ClickEventInfo> callback, final SRForeign player, int page, @Nullable Map<String, String> skinList) {
        if (page > 999) {
            page = 999;
        }
        if (skinList == null) {
            final int skinOffset = 36 * page;
            skinList = this.skinStorage.getGUISkins(skinOffset);
        }
        return manager.createGUI(callback, player, page, skinList);
    }
    
    @Inject
    public SharedGUI(final SkinStorageImpl skinStorage) {
        this.skinStorage = skinStorage;
    }
    
    public static class ServerGUIActions implements Consumer<ClickEventInfo>
    {
        final SRServerAdapter<?, ?> adapter;
        final CommandManager<SRCommandSender> commandManager;
        
        @Override
        public void accept(final ClickEventInfo event) {
            final SRServerPlayer player = event.player();
            switch (event.material()) {
                case HEAD: {
                    this.commandManager.executeCommand(player, "skin set " + (Object)event.displayName());
                    player.closeInventory();
                    break;
                }
                case RED_PANE: {
                    this.commandManager.executeCommand(player, "skin clear");
                    player.closeInventory();
                    break;
                }
                case GREEN_PANE: {
                    this.adapter.runAsync(() -> this.adapter.openServerGUI(player, event.currentPage() + 1));
                    break;
                }
                case YELLOW_PANE: {
                    this.adapter.runAsync(() -> this.adapter.openServerGUI(player, event.currentPage() - 1));
                    break;
                }
            }
        }
        
        @Inject
        public ServerGUIActions(final SRServerAdapter<?, ?> adapter, final CommandManager<SRCommandSender> commandManager) {
            this.adapter = adapter;
            this.commandManager = commandManager;
        }
    }
    
    public static class ProxyGUIActions implements Consumer<ClickEventInfo>
    {
        final SRServerAdapter<?, ?> adapter;
        
        @Override
        public void accept(final ClickEventInfo event) {
            final SRServerPlayer player = event.player();
            switch (event.material()) {
                case HEAD: {
                    final String skinName = event.displayName();
                    this.adapter.runAsync(() -> event.player().sendToMessageChannel(out -> {
                        out.writeUTF("setSkin");
                        out.writeUTF(player.getName());
                        out.writeUTF(skinName);
                    }));
                    player.closeInventory();
                    break;
                }
                case RED_PANE: {
                    this.adapter.runAsync(() -> event.player().sendToMessageChannel(out -> {
                        out.writeUTF("clearSkin");
                        out.writeUTF(player.getName());
                    }));
                    player.closeInventory();
                    break;
                }
                case GREEN_PANE: {
                    this.adapter.runAsync(() -> event.player().requestSkinsFromProxy(event.currentPage() + 1));
                    break;
                }
                case YELLOW_PANE: {
                    this.adapter.runAsync(() -> event.player().requestSkinsFromProxy(event.currentPage() - 1));
                    break;
                }
            }
        }
        
        @Inject
        public ProxyGUIActions(final SRServerAdapter<?, ?> adapter) {
            this.adapter = adapter;
        }
    }
}
