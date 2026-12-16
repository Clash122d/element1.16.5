// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.spigot.importer;

import com.sekwah.advancedportals.core.serializeddata.config.WarpEffectConfig;
import com.sekwah.advancedportals.core.serializeddata.config.CommandPortalConfig;
import com.sekwah.advancedportals.core.serializeddata.config.Config;
import com.sekwah.advancedportals.core.repository.ConfigRepository;
import com.sekwah.advancedportals.core.destination.Destination;
import com.sekwah.advancedportals.core.serializeddata.PlayerLocation;
import com.sekwah.advancedportals.core.services.DestinationServices;
import com.sekwah.advancedportals.core.portal.AdvancedPortal;
import org.bukkit.configuration.ConfigurationSection;
import java.util.List;
import java.util.Iterator;
import java.util.Set;
import org.bukkit.configuration.file.FileConfiguration;
import com.sekwah.advancedportals.core.connector.containers.PlayerContainer;
import java.util.function.Consumer;
import java.util.Objects;
import com.sekwah.advancedportals.core.serializeddata.DataTag;
import java.util.ArrayList;
import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import org.bukkit.plugin.java.JavaPlugin;
import com.sekwah.advancedportals.spigot.AdvancedPortalsPlugin;
import com.sekwah.advancedportals.core.services.PortalServices;

public class LegacyImporter
{
    private LegacyImporter() {
    }
    
    public static int importPortals(final PortalServices portalServices) {
        final ConfigAccessor portalConfig = new ConfigAccessor(AdvancedPortalsPlugin.getInstance(), "portals.yml");
        final FileConfiguration config = portalConfig.getConfig();
        final Set<String> portalSet = config.getKeys(false);
        int count = 0;
        for (String portalName : portalSet) {
            final BlockLocation pos1 = new BlockLocation(config.getString(portalName + ".world"), config.getInt(portalName + ".pos1.X"), config.getInt(portalName + ".pos1.Y"), config.getInt(portalName + ".pos1.Z"));
            final BlockLocation pos2 = new BlockLocation(config.getString(portalName + ".world"), config.getInt(portalName + ".pos2.X"), config.getInt(portalName + ".pos2.Y"), config.getInt(portalName + ".pos2.Z"));
            final List<DataTag> args = new ArrayList<DataTag>();
            args.add(new DataTag("name", new String[] { portalName }));
            final String triggerblock = config.getString(portalName + ".triggerblock");
            if (triggerblock != null) {
                args.add(new DataTag("triggerblock", triggerblock.split(",")));
            }
            final String destination = config.getString(portalName + ".destination");
            if (destination != null) {
                args.add(new DataTag("destination", destination.split(",")));
            }
            final String bungee = config.getString(portalName + ".bungee");
            if (bungee != null) {
                if (destination == null) {
                    args.add(new DataTag("bungee", bungee.split(",")));
                }
                else {
                    args.add(new DataTag("proxy", bungee.split(",")));
                }
            }
            final ConfigurationSection portalConfigSection = config.getConfigurationSection(portalName);
            final ConfigurationSection portalArgsConf = portalConfigSection.getConfigurationSection("portalArgs");
            if (portalArgsConf != null) {
                final Set<String> argsSet = portalArgsConf.getKeys(true);
                for (final Object argName : argsSet.toArray()) {
                    if (portalArgsConf.isString(argName.toString())) {
                        args.add(new DataTag(argName.toString(), new String[] { portalArgsConf.getString(argName.toString()) }));
                    }
                }
            }
            final List<String> commands = new ArrayList<String>();
            if (getArg(args, "command.1") != null) {
                for (int i = 1; getArg(args, "command." + i) != null; ++i) {
                    commands.add(getArg(args, "command." + i));
                }
            }
            if (!commands.isEmpty()) {
                args.add(new DataTag("command", (String[])commands.toArray(new String[0])));
            }
            final List<Object> list = args.stream().filter(dataTag -> dataTag.NAME.startsWith("command.")).toList();
            final List<DataTag> obj = args;
            Objects.requireNonNull(obj);
            list.forEach(obj::remove);
            final String delayed = getArg(args, "delayed");
            if (delayed != null) {
                args.add(new DataTag("portalEvent", new String[] { delayed }));
                args.removeIf(dataTag -> dataTag.NAME.equals("delayed"));
            }
            final AdvancedPortal portal = portalServices.createPortal(null, pos1, pos2, args);
            if (portal != null) {
                ++count;
            }
        }
        return count;
    }
    
    public static int importDestinations(final DestinationServices destinationServices) {
        final ConfigAccessor destiConfig = new ConfigAccessor(AdvancedPortalsPlugin.getInstance(), "destinations.yml");
        final FileConfiguration config = destiConfig.getConfig();
        final Set<String> destiSet = config.getKeys(false);
        int count = 0;
        for (String destiName : destiSet) {
            final String destiPos = destiName + ".pos";
            final Destination desti = destinationServices.createDesti(new PlayerLocation(config.getString(destiName + ".world"), config.getDouble(destiPos + ".X"), config.getDouble(destiPos + ".Y"), config.getDouble(destiPos + ".Z"), (float)config.getDouble(destiPos + ".yaw"), (float)config.getDouble(destiPos + ".pitch")), List.of(new DataTag("name", new String[] { destiName })));
            if (desti != null) {
                ++count;
            }
        }
        return count;
    }
    
    public static String getArg(final List<DataTag> tags, final String arg) {
        for (final DataTag portalArg : tags) {
            if (arg.equals(portalArg.NAME)) {
                return portalArg.VALUES[0];
            }
        }
        return null;
    }
    
    public static void importConfig(final ConfigRepository configRepo) {
        final Config config = new Config();
        final ConfigAccessor configOldAccessor = new ConfigAccessor(AdvancedPortalsPlugin.getInstance(), "config.yml");
        final FileConfiguration configOld = configOldAccessor.getConfig();
        config.useOnlySpecialAxe = configOld.getBoolean("UseOnlyServerMadeAxe", config.useOnlySpecialAxe);
        config.blockSpectatorMode = configOld.getBoolean("BlockSpectatorMode", config.blockSpectatorMode);
        config.selectorMaterial = configOld.getString("AxeItemId", config.selectorMaterial);
        config.portalProtection = configOld.getBoolean("PortalProtection", config.portalProtection);
        config.portalProtectionRadius = configOld.getInt("PortalProtectionArea", config.portalProtectionRadius);
        config.defaultTriggerBlock = configOld.getString("DefaultPortalTriggerBlock", config.defaultTriggerBlock);
        if (config.defaultTriggerBlock.equals("PORTAL")) {
            config.defaultTriggerBlock = "NETHER_PORTAL";
        }
        config.stopWaterFlow = configOld.getBoolean("StopWaterFlow", config.stopWaterFlow);
        config.joinCooldown = configOld.getInt("PortalCooldown", config.joinCooldown);
        config.throwbackStrength = configOld.getDouble("ThrowbackAmount", config.throwbackStrength);
        config.playFailSound = configOld.getBoolean("PlayFailSound", config.playFailSound);
        config.warpMessageOnActionBar = (configOld.getInt("WarpMessageDisplay", 2) == 2);
        config.warpMessageInChat = (configOld.getInt("WarpMessageDisplay", 2) == 1);
        config.enableProxySupport = configOld.getBoolean("ForceEnableProxySupport", config.enableProxySupport);
        config.disableGatewayBeam = configOld.getBoolean("DisableGatewayBeam", config.disableGatewayBeam);
        final CommandPortalConfig commandConfig = new CommandPortalConfig();
        final String commandString = configOld.getString("CommandLevels", "opcb");
        commandConfig.enabled = !commandString.contains("n");
        commandConfig.op = commandString.contains("o");
        commandConfig.permsWildcard = commandString.contains("p");
        commandConfig.console = commandString.contains("c");
        commandConfig.proxy = commandString.contains("b");
        config.commandPortals = commandConfig;
        final WarpEffectConfig warpEffectConfig = new WarpEffectConfig();
        warpEffectConfig.visualEffect = ((configOld.getInt("WarpParticles", 1) == 1) ? "ender" : null);
        warpEffectConfig.soundEffect = ((configOld.getInt("WarpSound", 1) == 1) ? "ender" : null);
        config.warpEffect = warpEffectConfig;
        configRepo.importConfig(config);
    }
}
