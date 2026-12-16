// 
// Decompiled by Procyon v0.6.0
// 

package net.william278.husksync.command;

import net.kyori.adventure.text.TextComponent;
import net.william278.husksync.data.Identifier;
import net.kyori.adventure.text.event.HoverEventSource;
import net.kyori.adventure.text.event.HoverEvent;
import net.kyori.adventure.text.format.NamedTextColor;
import net.william278.husksync.libraries.commons.text.WordUtils;
import java.util.function.Function;
import net.william278.husksync.migrator.Migrator;
import net.william278.husksync.libraries.annotations.Nullable;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Optional;
import net.william278.husksync.user.OnlineUser;
import java.util.logging.Level;
import net.kyori.adventure.text.ComponentLike;
import java.util.Arrays;
import net.kyori.adventure.text.JoinConfiguration;
import net.william278.husksync.libraries.minedown.adventure.MineDown;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Locale;
import net.william278.husksync.user.CommandUser;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.Component;
import java.util.List;
import net.william278.husksync.libraries.annotations.NotNull;
import net.william278.husksync.HuskSync;
import net.william278.husksync.libraries.desertwell.about.AboutMenu;
import net.william278.husksync.libraries.desertwell.util.UpdateChecker;
import java.util.Map;

public class HuskSyncCommand extends Command implements TabProvider
{
    private static final Map<String, Boolean> SUB_COMMANDS;
    private final UpdateChecker updateChecker;
    private final AboutMenu aboutMenu;
    
    public HuskSyncCommand(@NotNull final HuskSync plugin) {
        super("husksync", List.of(), "[" + String.join("|", HuskSyncCommand.SUB_COMMANDS.keySet()), plugin);
        this.addAdditionalPermissions(HuskSyncCommand.SUB_COMMANDS);
        this.updateChecker = plugin.getUpdateChecker();
        this.aboutMenu = AboutMenu.builder().title(Component.text("HuskSync")).description(Component.text("A modern, cross-server player data synchronization system")).version(plugin.getPluginVersion()).credits("Author", AboutMenu.Credit.of("William278").description("Click to visit website").url("https://william278.net")).credits("Contributors", AboutMenu.Credit.of("HarvelsX").description("Code"), AboutMenu.Credit.of("HookWoods").description("Code")).credits("Translators", AboutMenu.Credit.of("Namiu").description("Japanese (ja-jp)"), AboutMenu.Credit.of("anchelthe").description("Spanish (es-es)"), AboutMenu.Credit.of("Melonzio").description("Spanish (es-es)"), AboutMenu.Credit.of("Ceddix").description("German (de-de)"), AboutMenu.Credit.of("Pukejoy_1").description("Bulgarian (bg-bg)"), AboutMenu.Credit.of("mateusneresrb").description("Brazilian Portuguese (pt-br)"), AboutMenu.Credit.of("\u5c0f\u8521").description("Traditional Chinese (zh-tw)"), AboutMenu.Credit.of("Ghost-chu").description("Simplified Chinese (zh-cn)"), AboutMenu.Credit.of("DJelly4K").description("Simplified Chinese (zh-cn)"), AboutMenu.Credit.of("Thourgard").description("Ukrainian (uk-ua)"), AboutMenu.Credit.of("xF3d3").description("Italian (it-it)"), AboutMenu.Credit.of("cada3141").description("Korean (ko-kr)")).buttons(AboutMenu.Link.of("https://william278.net/docs/husksync").text("Documentation").icon("\u26cf"), AboutMenu.Link.of("https://github.com/WiIIiam278/HuskSync/issues").text("Issues").icon("\u274c").color(TextColor.color(16752399)), AboutMenu.Link.of("https://discord.gg/tVYhJfyDWG").text("Discord").icon("\u2b50").color(TextColor.color(6779893))).build();
    }
    
    @Override
    public void execute(@NotNull final CommandUser executor, @NotNull final String[] args) {
        final String subCommand = this.parseStringArg(args, 0).orElse("about").toLowerCase(Locale.ENGLISH);
        if (HuskSyncCommand.SUB_COMMANDS.containsKey(subCommand) && !executor.hasPermission(this.getPermission(subCommand))) {
            final Optional<MineDown> locale = this.plugin.getLocales().getLocale("error_no_permission");
            Objects.requireNonNull(executor);
            locale.ifPresent(executor::sendMessage);
            return;
        }
        final String s = subCommand;
        switch (s) {
            case "about": {
                executor.sendMessage(this.aboutMenu.toComponent());
                break;
            }
            case "status": {
                final Optional<MineDown> locale2 = this.getPlugin().getLocales().getLocale("system_status_header");
                Objects.requireNonNull(executor);
                locale2.ifPresent(executor::sendMessage);
                executor.sendMessage(Component.join(JoinConfiguration.newlines(), (Iterable<? extends ComponentLike>)Arrays.stream(StatusLine.values()).map(s -> s.get(this.plugin)).toList()));
                break;
            }
            case "reload": {
                try {
                    this.plugin.loadConfigs();
                    final Optional<MineDown> locale3 = this.plugin.getLocales().getLocale("reload_complete");
                    Objects.requireNonNull(executor);
                    locale3.ifPresent(executor::sendMessage);
                }
                catch (final Throwable e) {
                    executor.sendMessage(new MineDown("[Error:](#ff3300) [Failed to reload the plugin. Check console for errors.](#ff7e5e)"));
                    this.plugin.log(Level.SEVERE, "Failed to reload the plugin", e);
                }
                break;
            }
            case "migrate": {
                if (executor instanceof OnlineUser) {
                    final Optional<MineDown> locale4 = this.plugin.getLocales().getLocale("error_console_command_only");
                    Objects.requireNonNull(executor);
                    locale4.ifPresent(executor::sendMessage);
                    return;
                }
                this.handleMigrationCommand(args);
                break;
            }
            case "update": {
                this.updateChecker.check().thenAccept(checked -> {
                    if (checked.isUpToDate()) {
                        this.plugin.getLocales().getLocale("up_to_date", this.plugin.getPluginVersion().toString());
                        Objects.requireNonNull(executor);
                        final Optional<MineDown> optional;
                        optional.ifPresent(executor::sendMessage);
                        return;
                    }
                    else {
                        this.plugin.getLocales().getLocale("update_available", checked.getLatestVersion().toString(), this.plugin.getPluginVersion().toString());
                        Objects.requireNonNull(executor);
                        final Optional<MineDown> optional2;
                        optional2.ifPresent(executor::sendMessage);
                        return;
                    }
                });
                break;
            }
            default: {
                final Optional<MineDown> locale5 = this.plugin.getLocales().getLocale("error_invalid_syntax", this.getUsage());
                Objects.requireNonNull(executor);
                locale5.ifPresent(executor::sendMessage);
                break;
            }
        }
    }
    
    private void handleMigrationCommand(@NotNull final String[] args) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: arraylength    
        //     2: iconst_2       
        //     3: if_icmpge       30
        //     6: aload_0         /* this */
        //     7: getfield        net/william278/husksync/command/HuskSyncCommand.plugin:Lnet/william278/husksync/HuskSync;
        //    10: getstatic       java/util/logging/Level.INFO:Ljava/util/logging/Level;
        //    13: ldc_w           "Please choose a migrator, then run \"husksync migrate <migrator>\""
        //    16: iconst_0       
        //    17: anewarray       Ljava/lang/Throwable;
        //    20: invokeinterface net/william278/husksync/HuskSync.log:(Ljava/util/logging/Level;Ljava/lang/String;[Ljava/lang/Throwable;)V
        //    25: aload_0         /* this */
        //    26: invokevirtual   net/william278/husksync/command/HuskSyncCommand.logMigratorList:()V
        //    29: return         
        //    30: aload_0         /* this */
        //    31: getfield        net/william278/husksync/command/HuskSyncCommand.plugin:Lnet/william278/husksync/HuskSync;
        //    34: invokeinterface net/william278/husksync/HuskSync.getAvailableMigrators:()Ljava/util/List;
        //    39: invokeinterface java/util/List.stream:()Ljava/util/stream/Stream;
        //    44: aload_1         /* args */
        //    45: invokedynamic   BootstrapMethod #4, test:([Ljava/lang/String;)Ljava/util/function/Predicate;
        //    50: invokeinterface java/util/stream/Stream.filter:(Ljava/util/function/Predicate;)Ljava/util/stream/Stream;
        //    55: invokeinterface java/util/stream/Stream.findFirst:()Ljava/util/Optional;
        //    60: astore_2        /* selectedMigrator */
        //    61: aload_2         /* selectedMigrator */
        //    62: aload_0         /* this */
        //    63: aload_1         /* args */
        //    64: invokedynamic   BootstrapMethod #5, accept:(Lnet/william278/husksync/command/HuskSyncCommand;[Ljava/lang/String;)Ljava/util/function/Consumer;
        //    69: aload_0         /* this */
        //    70: invokedynamic   BootstrapMethod #6, run:(Lnet/william278/husksync/command/HuskSyncCommand;)Ljava/lang/Runnable;
        //    75: invokevirtual   java/util/Optional.ifPresentOrElse:(Ljava/util/function/Consumer;Ljava/lang/Runnable;)V
        //    78: return         
        //    StackMapTable: 00 01 1E
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException: Cannot invoke "com.strobel.assembler.metadata.TypeReference.getSimpleType()" because the return value of "com.strobel.decompiler.ast.Variable.getType()" is null
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.generateNameForVariable(NameVariables.java:252)
        //     at com.strobel.decompiler.languages.java.ast.NameVariables.assignNamesToVariables(NameVariables.java:185)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.nameVariables(AstMethodBodyBuilder.java:1482)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.populateVariables(AstMethodBodyBuilder.java:1411)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:210)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:334)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:255)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:145)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private void logMigratorList() {
        this.plugin.log(Level.INFO, String.format("""
                                                  List of available migrators:
                                                  Migrator ID / Migrator Name:
                                                  %s""", this.plugin.getAvailableMigrators().stream().map(migrator -> String.format("%s - %s", migrator.getIdentifier(), migrator.getName())).collect((Collector<? super Object, ?, String>)Collectors.joining("\n"))), new Throwable[0]);
    }
    
    @Nullable
    @Override
    public List<String> suggest(@NotNull final CommandUser user, @NotNull final String[] args) {
        return switch (args.length) {
            case 0,  1 -> HuskSyncCommand.SUB_COMMANDS.keySet().stream().sorted().toList();
            default -> null;
        };
    }
    
    static {
        SUB_COMMANDS = Map.of("about", false, "status", true, "reload", true, "migrate", true, "update", true);
    }
    
    private enum StatusLine
    {
        PLUGIN_VERSION(plugin -> Component.text("v" + plugin.getPluginVersion().toStringWithoutMetadata()).appendSpace().append(plugin.getPluginVersion().getMetadata().isBlank() ? Component.empty() : Component.text("(build " + plugin.getPluginVersion().getMetadata()))), 
        PLATFORM_TYPE(plugin -> Component.text(WordUtils.capitalizeFully(plugin.getPlatformType()))), 
        LANGUAGE(plugin -> Component.text(plugin.getSettings().getLanguage())), 
        MINECRAFT_VERSION(plugin -> Component.text(plugin.getMinecraftVersion().toString())), 
        JAVA_VERSION(plugin -> Component.text(System.getProperty("java.version"))), 
        JAVA_VENDOR(plugin -> Component.text(System.getProperty("java.vendor"))), 
        SYNC_MODE(plugin -> Component.text(WordUtils.capitalizeFully(plugin.getSettings().getSyncMode().toString()))), 
        DELAY_LATENCY(plugin -> Component.text(plugin.getSettings().getNetworkLatencyMilliseconds() + "ms")), 
        SERVER_NAME(plugin -> Component.text(plugin.getServerName())), 
        DATABASE_TYPE(plugin -> Component.text(plugin.getSettings().getDatabaseType().getDisplayName())), 
        IS_DATABASE_LOCAL(plugin -> getLocalhostBoolean(plugin.getSettings().getMySqlHost())), 
        USING_REDIS_SENTINEL(plugin -> getBoolean(!plugin.getSettings().getRedisSentinelMaster().isBlank())), 
        USING_REDIS_PASSWORD(plugin -> getBoolean(!plugin.getSettings().getRedisPassword().isBlank())), 
        REDIS_USING_SSL(plugin -> getBoolean(plugin.getSettings().redisUseSsl())), 
        IS_REDIS_LOCAL(plugin -> getLocalhostBoolean(plugin.getSettings().getRedisHost())), 
        DATA_TYPES(plugin -> Component.join(JoinConfiguration.commas(true), (Iterable<? extends ComponentLike>)plugin.getRegisteredDataTypes().stream().map(i -> {
            final boolean enabled = plugin.getSettings().isSyncFeatureEnabled(i);
            return (Component)Component.textOfChildren(Component.text(i.toString()).appendSpace().append(Component.text((char)(enabled ? 10004 : 10060)))).color((TextColor)(enabled ? NamedTextColor.GREEN : NamedTextColor.RED)).hoverEvent((HoverEventSource<?>)HoverEvent.showText(Component.text(enabled ? "Enabled" : "Disabled")));
        }).toList()));
        
        private final Function<HuskSync, Component> supplier;
        
        private StatusLine(final Function<HuskSync, Component> supplier) {
            this.supplier = supplier;
        }
        
        @NotNull
        private Component get(@NotNull final HuskSync plugin) {
            return Component.text("\u2022").appendSpace().append(Component.text(WordUtils.capitalizeFully(this.name().replaceAll("_", " ")), TextColor.color(8684676))).append(Component.text(':')).append(Component.space().color((TextColor)NamedTextColor.WHITE)).append(this.supplier.apply(plugin));
        }
        
        @NotNull
        private static Component getBoolean(final boolean value) {
            return Component.text(value ? "Yes" : "No", value ? NamedTextColor.GREEN : NamedTextColor.RED);
        }
        
        @NotNull
        private static Component getLocalhostBoolean(@NotNull final String value) {
            return getBoolean(value.equals("127.0.0.1") || value.equals("0.0.0.0") || value.equals("localhost") || value.equals("::1"));
        }
    }
}
