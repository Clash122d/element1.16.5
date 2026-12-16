// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons;

import ru.elementcraft.commons.__libraries__.litecommands.LiteCommandsBuilder;
import ru.elementcraft.wgaddons.tasks.EssentialsTask;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.wgaddons.service.ShulkerViewService;
import ru.elementcraft.wgaddons.commands.CommandInfoCommand;
import ru.elementcraft.wgaddons.commands.SkullCommand;
import ru.elementcraft.wgaddons.repository.TransferRepository;
import com.earth2me.essentials.Essentials;
import ru.elementcraft.commons.paper.command.CommandRegistrar;
import ru.elementcraft.wgaddons.commands.AnvilCommand;
import ru.elementcraft.wgaddons.commands.BcaCommand;
import ru.elementcraft.wgaddons.commands.WgAddonsCommand;
import ru.elementcraft.wgaddons.commands.TransferCommand;
import ru.elementcraft.wgaddons.placeholders.NumberGiftsPlaceholder;
import ru.elementcraft.wgaddons.listener.AnvilListener;
import ru.elementcraft.wgaddons.listener.InventoryListener;
import ru.elementcraft.wgaddons.listener.EssentialsListener;
import ru.elementcraft.wgaddons.listener.PlayerPositionListener;
import ru.elementcraft.wgaddons.listener.PlayerSitListener;
import ru.elementcraft.wgaddons.listener.TooLargeItemFix;
import ru.elementcraft.wgaddons.listener.RemoveDropListener;
import ru.elementcraft.wgaddons.listener.AfterTeleportProtectionListener;
import ru.elementcraft.wgaddons.listener.WorldGuardListener;
import ru.elementcraft.wgaddons.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;
import ru.elementcraft.commons.universal.bootstrap.EntryPoint;
import com.sk89q.worldguard.protection.flags.registry.FlagRegistry;
import ru.elementcraft.wgaddons.flags.Flags;
import com.sk89q.worldguard.protection.flags.Flag;
import com.sk89q.worldguard.WorldGuard;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.com.google.inject.util.Modules;
import ru.elementcraft.commons.paper.modules.PaperModule;
import org.bukkit.plugin.Plugin;
import ru.elementcraft.commons.universal.bootstrap.modules.EntryPointModule;
import ru.elementcraft.commons.__libraries__.com.google.inject.Module;
import ru.elementcraft.commons.universal.bootstrap.Bootstrap;
import kotlin.Metadata;
import ru.elementcraft.commons.paper.PaperPlugin;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u001a
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006	""" }, d2 = { "Lru/elementcraft/wgaddons/Main;", "Lru/elementcraft/commons/paper/PaperPlugin;", "<init>", "()V", "createBootstrap", "Lru/elementcraft/commons/universal/bootstrap/Bootstrap;", "preLoad", "", "PluginEntryPoint", "element-wg-addons" })
public final class Main extends PaperPlugin
{
    @NotNull
    protected Bootstrap createBootstrap() {
        return new Bootstrap(new Module[] { Modules.override(new Module[] { (Module)new EntryPointModule((Class)PluginEntryPoint.class), (Module)new PaperModule((Plugin)this) }).with(new Module[] { (Module)new Main$createBootstrap.Main$createBootstrap$1(this) }) });
    }
    
    public void preLoad() {
        final FlagRegistry flagRegistry = WorldGuard.getInstance().getFlagRegistry();
        flagRegistry.register((Flag)Flags.Companion.getCONSOLE_COMMAND_ON_ENTRY());
        flagRegistry.register((Flag)Flags.Companion.getBLOCK_CHORUS());
    }
    
    @Singleton
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000 \u0001
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0003
                                                       \u0002\u0010\u0002
                                                       \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B¿\u0001\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020	\u0012\u0006\u0010
                                                       \u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020/¢\u0006\u0004\b0\u00101J\b\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u000203H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010
                                                       \u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010"\u001a\u00020#X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0002
                                                       \u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004¢\u0006\u0002
                                                       \u0000¨\u00065""" }, d2 = { "Lru/elementcraft/wgaddons/Main$PluginEntryPoint;", "Lru/elementcraft/commons/universal/bootstrap/EntryPoint;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/wgaddons/configuration/Configuration;", "worldGuardListener", "Lru/elementcraft/wgaddons/listener/WorldGuardListener;", "afterTeleportProtectionListener", "Lru/elementcraft/wgaddons/listener/AfterTeleportProtectionListener;", "removeDropListener", "Lru/elementcraft/wgaddons/listener/RemoveDropListener;", "tooLargeItemFix", "Lru/elementcraft/wgaddons/listener/TooLargeItemFix;", "playerSitListener", "Lru/elementcraft/wgaddons/listener/PlayerSitListener;", "playerPositionListener", "Lru/elementcraft/wgaddons/listener/PlayerPositionListener;", "essentialsListener", "Lru/elementcraft/wgaddons/listener/EssentialsListener;", "inventoryListener", "Lru/elementcraft/wgaddons/listener/InventoryListener;", "anvilListener", "Lru/elementcraft/wgaddons/listener/AnvilListener;", "numberGiftsPlaceholder", "Lru/elementcraft/wgaddons/placeholders/NumberGiftsPlaceholder;", "transferCommand", "Lru/elementcraft/wgaddons/commands/TransferCommand;", "wgAddonsCommand", "Lru/elementcraft/wgaddons/commands/WgAddonsCommand;", "bcaCommand", "Lru/elementcraft/wgaddons/commands/BcaCommand;", "anvilCommand", "Lru/elementcraft/wgaddons/commands/AnvilCommand;", "commandRegistrar", "Lru/elementcraft/commons/paper/command/CommandRegistrar;", "essentials", "Lcom/earth2me/essentials/Essentials;", "transferRepository", "Lru/elementcraft/wgaddons/repository/TransferRepository;", "skullCommand", "Lru/elementcraft/wgaddons/commands/SkullCommand;", "commandInfoCommand", "Lru/elementcraft/wgaddons/commands/CommandInfoCommand;", "shulkerViewService", "Lru/elementcraft/wgaddons/service/ShulkerViewService;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/wgaddons/listener/WorldGuardListener;Lru/elementcraft/wgaddons/listener/AfterTeleportProtectionListener;Lru/elementcraft/wgaddons/listener/RemoveDropListener;Lru/elementcraft/wgaddons/listener/TooLargeItemFix;Lru/elementcraft/wgaddons/listener/PlayerSitListener;Lru/elementcraft/wgaddons/listener/PlayerPositionListener;Lru/elementcraft/wgaddons/listener/EssentialsListener;Lru/elementcraft/wgaddons/listener/InventoryListener;Lru/elementcraft/wgaddons/listener/AnvilListener;Lru/elementcraft/wgaddons/placeholders/NumberGiftsPlaceholder;Lru/elementcraft/wgaddons/commands/TransferCommand;Lru/elementcraft/wgaddons/commands/WgAddonsCommand;Lru/elementcraft/wgaddons/commands/BcaCommand;Lru/elementcraft/wgaddons/commands/AnvilCommand;Lru/elementcraft/commons/paper/command/CommandRegistrar;Lcom/earth2me/essentials/Essentials;Lru/elementcraft/wgaddons/repository/TransferRepository;Lru/elementcraft/wgaddons/commands/SkullCommand;Lru/elementcraft/wgaddons/commands/CommandInfoCommand;Lru/elementcraft/wgaddons/service/ShulkerViewService;)V", "enable", "", "disable", "element-wg-addons" })
    public static final class PluginEntryPoint implements EntryPoint, Listener
    {
        @NotNull
        private final Plugin plugin;
        @NotNull
        private final ConfigurationProvider<Configuration> configurationProvider;
        @NotNull
        private final WorldGuardListener worldGuardListener;
        @NotNull
        private final AfterTeleportProtectionListener afterTeleportProtectionListener;
        @NotNull
        private final RemoveDropListener removeDropListener;
        @NotNull
        private final TooLargeItemFix tooLargeItemFix;
        @NotNull
        private final PlayerSitListener playerSitListener;
        @NotNull
        private final PlayerPositionListener playerPositionListener;
        @NotNull
        private final EssentialsListener essentialsListener;
        @NotNull
        private final InventoryListener inventoryListener;
        @NotNull
        private final AnvilListener anvilListener;
        @NotNull
        private final NumberGiftsPlaceholder numberGiftsPlaceholder;
        @NotNull
        private final TransferCommand transferCommand;
        @NotNull
        private final WgAddonsCommand wgAddonsCommand;
        @NotNull
        private final BcaCommand bcaCommand;
        @NotNull
        private final AnvilCommand anvilCommand;
        @NotNull
        private final CommandRegistrar commandRegistrar;
        @NotNull
        private final Essentials essentials;
        @NotNull
        private final TransferRepository transferRepository;
        @NotNull
        private final SkullCommand skullCommand;
        @NotNull
        private final CommandInfoCommand commandInfoCommand;
        @NotNull
        private final ShulkerViewService shulkerViewService;
        
        @Inject
        public PluginEntryPoint(@NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final WorldGuardListener worldGuardListener, @NotNull final AfterTeleportProtectionListener afterTeleportProtectionListener, @NotNull final RemoveDropListener removeDropListener, @NotNull final TooLargeItemFix tooLargeItemFix, @NotNull final PlayerSitListener playerSitListener, @NotNull final PlayerPositionListener playerPositionListener, @NotNull final EssentialsListener essentialsListener, @NotNull final InventoryListener inventoryListener, @NotNull final AnvilListener anvilListener, @NotNull final NumberGiftsPlaceholder numberGiftsPlaceholder, @NotNull final TransferCommand transferCommand, @NotNull final WgAddonsCommand wgAddonsCommand, @NotNull final BcaCommand bcaCommand, @NotNull final AnvilCommand anvilCommand, @NotNull final CommandRegistrar commandRegistrar, @NotNull final Essentials essentials, @NotNull final TransferRepository transferRepository, @NotNull final SkullCommand skullCommand, @NotNull final CommandInfoCommand commandInfoCommand, @NotNull final ShulkerViewService shulkerViewService) {
            Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
            Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
            Intrinsics.checkNotNullParameter((Object)worldGuardListener, "worldGuardListener");
            Intrinsics.checkNotNullParameter((Object)afterTeleportProtectionListener, "afterTeleportProtectionListener");
            Intrinsics.checkNotNullParameter((Object)removeDropListener, "removeDropListener");
            Intrinsics.checkNotNullParameter((Object)tooLargeItemFix, "tooLargeItemFix");
            Intrinsics.checkNotNullParameter((Object)playerSitListener, "playerSitListener");
            Intrinsics.checkNotNullParameter((Object)playerPositionListener, "playerPositionListener");
            Intrinsics.checkNotNullParameter((Object)essentialsListener, "essentialsListener");
            Intrinsics.checkNotNullParameter((Object)inventoryListener, "inventoryListener");
            Intrinsics.checkNotNullParameter((Object)anvilListener, "anvilListener");
            Intrinsics.checkNotNullParameter((Object)numberGiftsPlaceholder, "numberGiftsPlaceholder");
            Intrinsics.checkNotNullParameter((Object)transferCommand, "transferCommand");
            Intrinsics.checkNotNullParameter((Object)wgAddonsCommand, "wgAddonsCommand");
            Intrinsics.checkNotNullParameter((Object)bcaCommand, "bcaCommand");
            Intrinsics.checkNotNullParameter((Object)anvilCommand, "anvilCommand");
            Intrinsics.checkNotNullParameter((Object)commandRegistrar, "commandRegistrar");
            Intrinsics.checkNotNullParameter((Object)essentials, "essentials");
            Intrinsics.checkNotNullParameter((Object)transferRepository, "transferRepository");
            Intrinsics.checkNotNullParameter((Object)skullCommand, "skullCommand");
            Intrinsics.checkNotNullParameter((Object)commandInfoCommand, "commandInfoCommand");
            Intrinsics.checkNotNullParameter((Object)shulkerViewService, "shulkerViewService");
            this.plugin = plugin;
            this.configurationProvider = configurationProvider;
            this.worldGuardListener = worldGuardListener;
            this.afterTeleportProtectionListener = afterTeleportProtectionListener;
            this.removeDropListener = removeDropListener;
            this.tooLargeItemFix = tooLargeItemFix;
            this.playerSitListener = playerSitListener;
            this.playerPositionListener = playerPositionListener;
            this.essentialsListener = essentialsListener;
            this.inventoryListener = inventoryListener;
            this.anvilListener = anvilListener;
            this.numberGiftsPlaceholder = numberGiftsPlaceholder;
            this.transferCommand = transferCommand;
            this.wgAddonsCommand = wgAddonsCommand;
            this.bcaCommand = bcaCommand;
            this.anvilCommand = anvilCommand;
            this.commandRegistrar = commandRegistrar;
            this.essentials = essentials;
            this.transferRepository = transferRepository;
            this.skullCommand = skullCommand;
            this.commandInfoCommand = commandInfoCommand;
            this.shulkerViewService = shulkerViewService;
        }
        
        public void enable() {
            this.worldGuardListener.setup();
            this.afterTeleportProtectionListener.setup();
            this.removeDropListener.setup();
            this.tooLargeItemFix.setup();
            this.playerSitListener.setup();
            this.playerPositionListener.setup();
            this.essentialsListener.setup();
            this.inventoryListener.setup();
            this.anvilListener.setup();
            this.numberGiftsPlaceholder.register();
            this.transferRepository.load();
            this.shulkerViewService.setup();
            new EssentialsTask(this.essentials).runTaskTimer(this.plugin, 20L, 20L);
            final LiteCommandsBuilder $this$enable_u24lambda_u240 = this.commandRegistrar.builder();
            final int n = 0;
            $this$enable_u24lambda_u240.commandInstance(new Object[] { this.wgAddonsCommand, this.bcaCommand, this.anvilCommand, this.skullCommand, this.commandInfoCommand });
            if (((Configuration)this.configurationProvider.get()).getPersonalTransfer().getEnabled()) {
                $this$enable_u24lambda_u240.commandInstance(new Object[] { this.transferCommand });
            }
            $this$enable_u24lambda_u240.register();
        }
        
        public void disable() {
            this.transferRepository.unload();
            this.shulkerViewService.disable();
        }
    }
}
