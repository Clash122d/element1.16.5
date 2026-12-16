// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.commands;

import org.bukkit.Color;
import net.citizensnpcs.trait.WolfModifiers;
import net.citizensnpcs.trait.WitherTrait;
import net.citizensnpcs.trait.waypoint.Waypoints;
import org.bukkit.block.Block;
import net.citizensnpcs.api.event.NPCTeleportEvent;
import org.bukkit.block.BlockFace;
import java.util.Set;
import org.bukkit.entity.LivingEntity;
import net.citizensnpcs.api.ai.speech.SpeechContext;
import com.google.common.base.Strings;
import net.citizensnpcs.trait.SlimeSize;
import net.citizensnpcs.trait.SkinLayers;
import org.json.simple.JSONObject;
import net.citizensnpcs.util.MojangSkinGenerator;
import java.nio.file.Files;
import java.io.File;
import net.citizensnpcs.trait.SkinTrait;
import net.citizensnpcs.trait.ShopTrait;
import net.citizensnpcs.trait.SheepTrait;
import org.bukkit.DyeColor;
import net.citizensnpcs.trait.ClickRedirectTrait;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import net.citizensnpcs.trait.ScriptTrait;
import net.citizensnpcs.trait.RotationTrait;
import net.citizensnpcs.commands.history.RemoveNPCHistoryItem;
import net.citizensnpcs.trait.RabbitType;
import org.bukkit.entity.Rabbit;
import net.citizensnpcs.trait.VillagerProfession;
import org.bukkit.entity.Villager;
import net.citizensnpcs.trait.Powered;
import net.citizensnpcs.trait.Poses;
import java.util.Collections;
import net.citizensnpcs.api.trait.trait.PlayerFilter;
import net.citizensnpcs.util.PlayerAnimation;
import net.citizensnpcs.trait.PausePathfindingTrait;
import net.citizensnpcs.trait.PaintingTrait;
import org.bukkit.Art;
import net.citizensnpcs.trait.OcelotModifiers;
import org.bukkit.entity.Ocelot;
import org.bukkit.World;
import com.google.common.collect.Iterables;
import net.citizensnpcs.trait.MountTrait;
import java.util.UUID;
import net.citizensnpcs.trait.MirrorTrait;
import net.citizensnpcs.trait.LookClose;
import java.util.ArrayList;
import net.citizensnpcs.api.trait.trait.Inventory;
import org.bukkit.entity.Damageable;
import net.citizensnpcs.trait.HorseModifiers;
import org.bukkit.entity.Horse;
import net.citizensnpcs.api.command.exception.RequirementMissingException;
import net.citizensnpcs.trait.HomeTrait;
import net.citizensnpcs.trait.HologramTrait;
import net.citizensnpcs.api.util.EntityDim;
import net.citizensnpcs.trait.BoundingBoxTrait;
import net.citizensnpcs.trait.Gravity;
import net.citizensnpcs.trait.ScoreboardTrait;
import org.bukkit.ChatColor;
import net.citizensnpcs.trait.GameModeTrait;
import org.bukkit.GameMode;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Entity;
import net.citizensnpcs.trait.FollowTrait;
import net.citizensnpcs.trait.EndermanTrait;
import net.citizensnpcs.trait.EnderCrystalTrait;
import net.citizensnpcs.trait.DropsTrait;
import net.citizensnpcs.api.event.DespawnReason;
import java.util.Iterator;
import net.citizensnpcs.npc.Template;
import net.citizensnpcs.util.StringHelper;
import com.google.common.base.Splitter;
import net.citizensnpcs.api.event.SpawnReason;
import net.citizensnpcs.api.event.PlayerCreateNPCEvent;
import org.bukkit.command.BlockCommandSender;
import net.citizensnpcs.trait.PacketNPC;
import net.citizensnpcs.api.trait.trait.MobType;
import net.citizensnpcs.api.trait.trait.Owner;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import net.citizensnpcs.api.util.Placeholders;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.npc.EntityControllers;
import net.citizensnpcs.api.event.CommandSenderCreateNPCEvent;
import org.bukkit.Location;
import net.citizensnpcs.commands.history.CommandHistoryItem;
import net.citizensnpcs.commands.history.CreateNPCHistoryItem;
import org.bukkit.event.Event;
import org.bukkit.Bukkit;
import net.citizensnpcs.api.event.CommandSenderCloneNPCEvent;
import net.citizensnpcs.api.event.PlayerCloneNPCEvent;
import net.citizensnpcs.trait.CurrentLocation;
import net.citizensnpcs.api.trait.trait.Spawned;
import net.citizensnpcs.api.trait.Trait;
import net.citizensnpcs.trait.Controllable;
import net.citizensnpcs.commands.gui.NPCConfigurator;
import java.util.List;
import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import net.citizensnpcs.api.gui.InventoryMenu;
import org.bukkit.entity.Player;
import com.google.common.base.Joiner;
import net.citizensnpcs.util.Util;
import java.util.Collection;
import java.util.Arrays;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.command.exception.NoPermissionsException;
import net.citizensnpcs.api.command.exception.CommandUsageException;
import net.citizensnpcs.trait.CommandTrait;
import java.time.Duration;
import net.citizensnpcs.api.ai.tree.Behavior;
import net.citizensnpcs.api.ai.tree.StatusMapper;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.npc.BlockBreaker;
import org.bukkit.entity.EntityType;
import org.bukkit.entity.ArmorStand;
import net.citizensnpcs.trait.ArmorStandTrait;
import net.citizensnpcs.util.Anchor;
import org.bukkit.command.ConsoleCommandSender;
import net.citizensnpcs.api.util.Paginator;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.command.exception.ServerCommandException;
import net.citizensnpcs.trait.Anchors;
import net.citizensnpcs.api.command.Flag;
import net.citizensnpcs.util.NMS;
import net.citizensnpcs.trait.Age;
import net.citizensnpcs.api.command.exception.CommandException;
import org.bukkit.entity.Zombie;
import org.bukkit.entity.Ageable;
import net.citizensnpcs.api.command.Command;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.api.command.Arg;
import net.citizensnpcs.api.npc.NPC;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.command.CommandContext;
import net.citizensnpcs.api.npc.NPCDataStore;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.api.npc.MemoryNPCDataStore;
import net.citizensnpcs.Citizens;
import net.citizensnpcs.api.npc.NPCRegistry;
import net.citizensnpcs.StoredShops;
import net.citizensnpcs.npc.NPCSelector;
import net.citizensnpcs.commands.history.CommandHistory;
import net.citizensnpcs.api.command.Requirements;

@Requirements(selected = true, ownership = true)
public class NPCCommands
{
    private final CommandHistory history;
    private final NPCSelector selector;
    private final StoredShops shops;
    private final NPCRegistry temporaryRegistry;
    
    public NPCCommands(final Citizens plugin) {
        this.selector = plugin.getNPCSelector();
        this.shops = plugin.getShops();
        this.temporaryRegistry = CitizensAPI.createCitizensBackedNPCRegistry(new MemoryNPCDataStore());
        this.history = new CommandHistory(this.selector);
    }
    
    @Command(aliases = { "npc" }, usage = "activationrange [range]", desc = "Sets the activation range", modifiers = { "activationrange" }, min = 1, max = 2, permission = "citizens.npc.activationrange")
    public void activationrange(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Integer range) {
        if (range == null) {
            npc.data().remove(NPC.Metadata.ACTIVATION_RANGE);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.ACTIVATION_RANGE, range);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.activationrange.set", range);
    }
    
    @Command(aliases = { "npc" }, usage = "age [age] (-l(ock))", desc = "Set the age of a NPC", help = "citizens.commands.npc.age.help", flags = "l", modifiers = { "age" }, min = 1, max = 2, permission = "citizens.npc.age")
    public void age(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if (!npc.isSpawned() || (!(npc.getEntity() instanceof Ageable) && !(npc.getEntity() instanceof Zombie) && !npc.getEntity().getType().name().equals("TADPOLE"))) {
            throw new CommandException("citizens.commands.npc.age.cannot-be-aged", new Object[] { npc.getName() });
        }
        final Age trait = npc.getOrAddTrait(Age.class);
        final boolean toggleLock = args.hasFlag('l');
        if (toggleLock) {
            Messaging.sendTr(sender, trait.toggle() ? "citizens.commands.npc.age.locked" : "citizens.commands.npc.age.unlocked", new Object[0]);
        }
        if (args.argsLength() <= 1) {
            if (!toggleLock) {
                trait.describe(sender);
            }
            return;
        }
        int age = 0;
        try {
            age = args.getInteger(1);
            if (age > 0) {
                throw new CommandException("citizens.commands.npc.age.invalid-age");
            }
            Messaging.sendTr(sender, "citizens.commands.npc.age.set-normal", npc.getName(), age);
        }
        catch (final NumberFormatException ex) {
            if (args.getString(1).equalsIgnoreCase("baby")) {
                age = -24000;
                Messaging.sendTr(sender, "citizens.commands.npc.age.set-baby", npc.getName());
            }
            else {
                if (!args.getString(1).equalsIgnoreCase("adult")) {
                    throw new CommandException("citizens.commands.npc.age.invalid-age");
                }
                age = 0;
                Messaging.sendTr(sender, "citizens.commands.npc.age.set-adult", npc.getName());
            }
        }
        trait.setAge(age);
    }
    
    @Command(aliases = { "npc" }, usage = "aggressive [true|false]", desc = "Sets the aggressive status of the entity", modifiers = { "aggressive" }, min = 1, max = 2, permission = "citizens.npc.aggressive")
    public void aggressive(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Boolean aggressive) {
        final boolean aggro = (aggressive != null) ? aggressive : (!npc.data().get(NPC.Metadata.AGGRESSIVE, false));
        npc.data().set(NPC.Metadata.AGGRESSIVE, aggro);
        NMS.setAggressive(npc.getEntity(), aggro);
    }
    
    @Command(aliases = { "npc" }, usage = "ai (true|false)", desc = "Sets whether the NPC should use vanilla AI", modifiers = { "ai" }, min = 1, max = 2, permission = "citizens.npc.ai")
    public void ai(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Boolean explicit) throws CommandException {
        final boolean useAI = (explicit == null) ? (!npc.useMinecraftAI()) : explicit;
        npc.setUseMinecraftAI(useAI);
        Messaging.sendTr(sender, useAI ? "citizens.commands.npc.ai.started" : "citizens.commands.npc.ai.stopped", new Object[0]);
    }
    
    @Command(aliases = { "npc" }, usage = "anchor (--save [name]|--assume [name]|--remove [name]) (-a) (-c)", desc = "Changes/Saves/Lists NPC's location anchor(s)", flags = "ac", modifiers = { "anchor" }, min = 1, max = 3, permission = "citizens.npc.anchor")
    public void anchor(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "save" }) final String save, @Flag({ "assume" }) final String assume, @Flag({ "remove" }) final String remove) throws CommandException {
        final Anchors trait = npc.getOrAddTrait(Anchors.class);
        if (save != null) {
            if (save.isEmpty()) {
                throw new CommandException("citizens.commands.npc.anchor.invalid-name");
            }
            if (args.getSenderLocation() == null) {
                throw new ServerCommandException();
            }
            if (args.hasFlag('c')) {
                if (!trait.addAnchor(save, args.getSenderTargetBlockLocation())) {
                    throw new CommandException("citizens.commands.npc.anchor.already-exists", new Object[] { save });
                }
                Messaging.sendTr(sender, "citizens.commands.npc.anchor.added", new Object[0]);
            }
            else {
                if (!trait.addAnchor(save, args.getSenderLocation())) {
                    throw new CommandException("citizens.commands.npc.anchor.already-exists", new Object[] { save });
                }
                Messaging.sendTr(sender, "citizens.commands.npc.anchor.added", new Object[0]);
            }
        }
        else if (assume != null) {
            if (assume.isEmpty()) {
                throw new CommandException("citizens.commands.npc.anchor.invalid-name");
            }
            final Anchor anchor = trait.getAnchor(assume);
            if (anchor == null) {
                throw new CommandException("citizens.commands.npc.anchor.missing", new Object[] { assume });
            }
            npc.teleport(anchor.getLocation(), PlayerTeleportEvent.TeleportCause.COMMAND);
        }
        else if (remove != null) {
            if (remove.isEmpty()) {
                throw new CommandException("citizens.commands.npc.anchor.invalid-name");
            }
            if (!trait.removeAnchor(trait.getAnchor(remove))) {
                throw new CommandException("citizens.commands.npc.anchor.missing", new Object[] { remove });
            }
            Messaging.sendTr(sender, "citizens.commands.npc.anchor.removed", new Object[0]);
        }
        else if (!args.hasFlag('a')) {
            final Paginator paginator = new Paginator().header("Anchors").console(sender instanceof ConsoleCommandSender);
            paginator.addLine("Key: [[ID]]  <blue>Name  <red>World  <gray>Location (X,Y,Z)");
            for (int i = 0; i < trait.getAnchors().size(); ++i) {
                if (trait.getAnchors().get(i).isLoaded()) {
                    final String line = i + "<blue>  " + trait.getAnchors().get(i).getName() + "<yellow>  " + trait.getAnchors().get(i).getLocation().getWorld().getName() + "<gray>  " + trait.getAnchors().get(i).getLocation().getBlockX() + ", " + trait.getAnchors().get(i).getLocation().getBlockY() + ", " + trait.getAnchors().get(i).getLocation().getBlockZ();
                    paginator.addLine(line);
                }
                else {
                    final String[] parts = trait.getAnchors().get(i).getUnloadedValue();
                    final String line2 = i + "<blue>  " + trait.getAnchors().get(i).getName() + "<red>  " + parts[0] + "<gray>  " + parts[1] + ", " + parts[2] + ", " + parts[3] + " <white>(unloaded)";
                    paginator.addLine(line2);
                }
            }
            final int page = args.getInteger(1, 1);
            if (!paginator.sendPage(sender, page)) {
                throw new CommandException("citizens.commands.page-missing", new Object[] { page });
            }
        }
        if (!args.hasFlag('a')) {
            return;
        }
        if (sender instanceof ConsoleCommandSender) {
            throw new ServerCommandException();
        }
        npc.teleport(args.getSenderLocation(), PlayerTeleportEvent.TeleportCause.COMMAND);
    }
    
    @Command(aliases = { "npc" }, usage = "armorstand --visible [visible] --small [small] --gravity [gravity] --arms [arms] --baseplate [baseplate] --(body|leftarm|leftleg|rightarm|rightleg)pose [angle x,y,z]", desc = "Edit armorstand properties", modifiers = { "armorstand" }, min = 1, max = 1, valueFlags = { "bodypose", "leftarmpose", "rightarmpose", "leftlegpose", "rightlegpose" }, permission = "citizens.npc.armorstand")
    @Requirements(selected = true, ownership = true, types = { EntityType.ARMOR_STAND })
    public void armorstand(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "visible" }) final Boolean visible, @Flag({ "small" }) final Boolean small, @Flag({ "gravity" }) final Boolean gravity, @Flag({ "arms" }) final Boolean arms, @Flag({ "baseplate" }) final Boolean baseplate) throws CommandException {
        final ArmorStandTrait trait = npc.getOrAddTrait(ArmorStandTrait.class);
        if (visible != null) {
            trait.setVisible(visible);
        }
        if (small != null) {
            trait.setSmall(small);
        }
        if (gravity != null) {
            trait.setGravity(gravity);
        }
        if (arms != null) {
            trait.setHasArms(arms);
        }
        if (baseplate != null) {
            trait.setHasBaseplate(baseplate);
        }
        final ArmorStand ent = (ArmorStand)npc.getEntity();
        if (args.hasValueFlag("bodypose")) {
            ent.setBodyPose(args.parseEulerAngle(args.getFlag("bodypose")));
        }
        if (args.hasValueFlag("leftarmpose")) {
            ent.setLeftArmPose(args.parseEulerAngle(args.getFlag("leftarmpose")));
        }
        if (args.hasValueFlag("leftlegpose")) {
            ent.setLeftLegPose(args.parseEulerAngle(args.getFlag("leftlegpose")));
        }
        if (args.hasValueFlag("rightarmpose")) {
            ent.setRightArmPose(args.parseEulerAngle(args.getFlag("rightarmpose")));
        }
        if (args.hasValueFlag("rightlegpose")) {
            ent.setRightLegPose(args.parseEulerAngle(args.getFlag("rightlegpose")));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "breakblock --location [x,y,z] --radius [radius]", desc = "Mine a block at the given location or cursor if not specified", modifiers = { "breakblock" }, min = 1, max = 1, valueFlags = { "location" }, permission = "citizens.npc.breakblock")
    @Requirements(selected = true, ownership = true, livingEntity = true)
    public void breakblock(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "radius" }) final Double radius) throws CommandException {
        final BlockBreaker.BlockBreakerConfiguration cfg = new BlockBreaker.BlockBreakerConfiguration();
        if (radius != null) {
            cfg.radius(radius);
        }
        else if (Settings.Setting.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble() > 0.0) {
            cfg.radius(Settings.Setting.DEFAULT_BLOCK_BREAKER_RADIUS.asDouble());
        }
        final BlockBreaker breaker = npc.getBlockBreaker(args.getSenderTargetBlockLocation().getBlock(), cfg);
        npc.getDefaultGoalController().addBehavior(StatusMapper.singleUse(breaker), 1);
    }
    
    @Command(aliases = { "npc" }, usage = "chunkload (-t(emporary))", desc = "Toggle the NPC forcing chunks to stay loaded", modifiers = { "chunkload", "cload" }, min = 1, max = 1, flags = "t", permission = "citizens.npc.chunkload")
    @Requirements(selected = true, ownership = true)
    public void chunkload(final CommandContext args, final CommandSender sender, final NPC npc) {
        final boolean enabled = !npc.data().get(NPC.Metadata.KEEP_CHUNK_LOADED, Settings.Setting.KEEP_CHUNKS_LOADED.asBoolean());
        if (args.hasFlag('t')) {
            npc.data().set(NPC.Metadata.KEEP_CHUNK_LOADED, enabled);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.KEEP_CHUNK_LOADED, enabled);
        }
        Messaging.sendTr(sender, enabled ? "citizens.commands.npc.chunkload.set" : "citizens.commands.npc.chunkload.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "collidable", desc = "Toggles an NPC's collidability", modifiers = { "collidable", "pushable" }, min = 1, max = 1, permission = "citizens.npc.collidable")
    @Requirements(ownership = true, selected = true)
    public void collidable(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        npc.data().setPersistent(NPC.Metadata.COLLIDABLE, !npc.data().get(NPC.Metadata.COLLIDABLE, !npc.isProtected()));
        Messaging.sendTr(sender, ((boolean)npc.data().get(NPC.Metadata.COLLIDABLE)) ? "citizens.commands.npc.collidable.set" : "citizens.commands.npc.collidable.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "command|cmd (add [command] | remove [id] | permissions [permissions] | sequential | random | clearerror [type] (name|uuid) | errormsg [type] [msg] | persistsequence [true|false] | (exp|item)cost [cost]) (-s(hift)) (-l[eft]/-r[ight]) (-p[layer] -o[p]), --cooldown --gcooldown [seconds] --delay [ticks] --permissions [perms] --n [max # of uses]", desc = "Controls commands which will be run when clicking on an NPC", help = "citizens.commands.npc.command.help", modifiers = { "command", "cmd" }, min = 1, flags = "lrpos", permission = "citizens.npc.command")
    public void command(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "permissions", "permission" }) final String permissions, @Flag(value = { "cooldown" }, defValue = "0") final Duration cooldown, @Flag(value = { "gcooldown" }, defValue = "0") final Duration gcooldown, @Flag(value = { "n" }, defValue = "-1") final int n, @Flag(value = { "delay" }, defValue = "0") final Duration delay, @Arg(value = 1, completions = { "add", "remove", "permissions", "persistsequence", "sequential", "random", "hideerrors", "errormsg", "clearerror", "expcost", "itemcost" }) final String action) throws CommandException {
        final CommandTrait commands = npc.getOrAddTrait(CommandTrait.class);
        if (args.argsLength() == 1) {
            commands.describe(sender);
        }
        else if (action.equalsIgnoreCase("add")) {
            if (args.argsLength() == 2) {
                throw new CommandUsageException();
            }
            if (args.hasFlag('o') && !sender.hasPermission("citizens.admin")) {
                throw new NoPermissionsException();
            }
            final String command = args.getJoinedStrings(2);
            CommandTrait.Hand hand = (args.hasFlag('l') && args.hasFlag('r')) ? CommandTrait.Hand.BOTH : (args.hasFlag('l') ? CommandTrait.Hand.LEFT : CommandTrait.Hand.RIGHT);
            if (args.hasFlag('s') && hand != CommandTrait.Hand.BOTH) {
                hand = ((hand == CommandTrait.Hand.LEFT) ? CommandTrait.Hand.SHIFT_LEFT : CommandTrait.Hand.SHIFT_RIGHT);
            }
            final List<String> perms = Lists.newArrayList();
            if (permissions != null) {
                perms.addAll(Arrays.asList(permissions.split(",")));
            }
            if (command.toLowerCase().startsWith("npc select")) {
                throw new CommandException("npc select not currently supported within commands. Use --id <id> instead");
            }
            try {
                final int id = commands.addCommand(new CommandTrait.NPCCommandBuilder(command, hand).addPerms(perms).player(args.hasFlag('p') || args.hasFlag('o')).op(args.hasFlag('o')).cooldown(cooldown).globalCooldown(gcooldown).n(n).delay(Util.toTicks(delay)));
                Messaging.sendTr(sender, "citizens.commands.npc.command.command-added", command, id);
            }
            catch (final NumberFormatException ex) {
                throw new CommandException("citizens.commands.invalid-number");
            }
        }
        else if (action.equalsIgnoreCase("clearerror")) {
            if (args.argsLength() < 3) {
                throw new CommandException("citizens.commands.npc.command.invalid-error-message", new Object[] { Util.listValuesPretty(CommandTrait.CommandTraitError.values()) });
            }
            final CommandTrait.CommandTraitError which = Util.matchEnum(CommandTrait.CommandTraitError.values(), args.getString(2));
            if (which == null) {
                throw new CommandException("citizens.commands.npc.command.invalid-error-message", new Object[] { Util.listValuesPretty(CommandTrait.CommandTraitError.values()) });
            }
            commands.clearHistory(which, (args.argsLength() > 3) ? args.getString(3) : args.getString(3));
            Messaging.send(sender, "citizens.commands.npc.command.errors-cleared", Util.prettyEnum(which));
        }
        else if (action.equalsIgnoreCase("sequential")) {
            commands.setExecutionMode((commands.getExecutionMode() == CommandTrait.ExecutionMode.SEQUENTIAL) ? CommandTrait.ExecutionMode.LINEAR : CommandTrait.ExecutionMode.SEQUENTIAL);
            Messaging.sendTr(sender, (commands.getExecutionMode() == CommandTrait.ExecutionMode.SEQUENTIAL) ? "citizens.commands.npc.commands.sequential-set" : "citizens.commands.npc.commands.sequential-unset", new Object[0]);
        }
        else if (action.equalsIgnoreCase("persistsequence")) {
            if (args.argsLength() == 2) {
                commands.setPersistSequence(!commands.persistSequence());
            }
            else {
                commands.setPersistSequence(Boolean.parseBoolean(args.getString(3)));
            }
            Messaging.sendTr(sender, commands.persistSequence() ? "citizens.commands.npc.command.persist-sequence-set" : "citizens.commands.npc.command.persist-sequence-unset", new Object[0]);
        }
        else if (action.equalsIgnoreCase("remove")) {
            if (args.argsLength() == 2) {
                throw new CommandUsageException();
            }
            final int id2 = args.getInteger(2, -1);
            if (!commands.hasCommandId(id2)) {
                throw new CommandException("citizens.commands.npc.command.unknown-id", new Object[] { id2 });
            }
            commands.removeCommandById(id2);
            Messaging.sendTr(sender, "citizens.commands.npc.command.command-removed", id2);
        }
        else if (action.equalsIgnoreCase("permissions") || action.equalsIgnoreCase("perms")) {
            if (!sender.hasPermission("citizens.admin")) {
                throw new NoPermissionsException();
            }
            final List<String> temporaryPermissions = Arrays.asList(args.getSlice(2));
            commands.setTemporaryPermissions(temporaryPermissions);
            Messaging.sendTr(sender, "citizens.commands.npc.command.temporary-permissions-set", Joiner.on(' ').join((Iterable)temporaryPermissions));
        }
        else if (action.equalsIgnoreCase("cost")) {
            commands.setCost(args.getDouble(2));
            Messaging.sendTr(sender, "citizens.commands.npc.command.cost-set", args.getDouble(2));
        }
        else if (action.equalsIgnoreCase("expcost")) {
            commands.setExperienceCost(args.getInteger(2));
            Messaging.sendTr(sender, "citizens.commands.npc.command.experience-cost-set", args.getInteger(2));
        }
        else if (action.equalsIgnoreCase("hideerrors")) {
            commands.setHideErrorMessages(!commands.isHideErrorMessages());
            Messaging.sendTr(sender, commands.isHideErrorMessages() ? "citizens.commands.npc.command.hide-error-messages-set" : "citizens.commands.npc.command.hide-error-messages-unset", new Object[0]);
        }
        else if (action.equalsIgnoreCase("random")) {
            commands.setExecutionMode((commands.getExecutionMode() == CommandTrait.ExecutionMode.RANDOM) ? CommandTrait.ExecutionMode.LINEAR : CommandTrait.ExecutionMode.RANDOM);
            Messaging.sendTr(sender, (commands.getExecutionMode() == CommandTrait.ExecutionMode.RANDOM) ? "citizens.commands.npc.commands.random-set" : "citizens.commands.npc.commands.random-unset", new Object[0]);
        }
        else if (action.equalsIgnoreCase("itemcost")) {
            if (!(sender instanceof Player)) {
                throw new CommandException("citizens.commands.requirements.must-be-ingame");
            }
            InventoryMenu.createSelfRegistered(new CommandTrait.ItemRequirementGUI(commands)).present((HumanEntity)sender);
        }
        else {
            if (!action.equalsIgnoreCase("errormsg")) {
                throw new CommandUsageException();
            }
            final CommandTrait.CommandTraitError which = Util.matchEnum(CommandTrait.CommandTraitError.values(), args.getString(2));
            if (which == null) {
                throw new CommandException("citizens.commands.npc.command.invalid-error-message", new Object[] { Util.listValuesPretty(CommandTrait.CommandTraitError.values()) });
            }
            commands.setCustomErrorMessage(which, args.getString(3));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "configgui", desc = "Display NPC configuration GUI", modifiers = { "configgui" }, min = 1, max = 1, permission = "citizens.npc.configgui")
    public void configgui(final CommandContext args, final Player sender, final NPC npc) {
        InventoryMenu.createSelfRegistered(new NPCConfigurator(npc)).present((HumanEntity)sender);
    }
    
    @Command(aliases = { "npc" }, usage = "controllable|control (-m(ount),-y,-n,-o(wner required))", desc = "Toggles whether the NPC can be ridden and controlled", modifiers = { "controllable", "control" }, min = 1, max = 1, flags = "myno")
    public void controllable(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if ((npc.isSpawned() && !sender.hasPermission("citizens.npc.controllable." + npc.getEntity().getType().name().toLowerCase().replace("_", ""))) || !sender.hasPermission("citizens.npc.controllable")) {
            throw new NoPermissionsException();
        }
        if (!npc.hasTrait(Controllable.class)) {
            npc.addTrait(new Controllable(false));
        }
        final Controllable trait = npc.getOrAddTrait(Controllable.class);
        boolean enabled = trait.toggle();
        if (args.hasFlag('y')) {
            enabled = trait.setEnabled(true);
        }
        else if (args.hasFlag('n')) {
            enabled = trait.setEnabled(false);
        }
        trait.setOwnerRequired(args.hasFlag('o'));
        final String key = enabled ? "citizens.commands.npc.controllable.set" : "citizens.commands.npc.controllable.removed";
        Messaging.sendTr(sender, key, npc.getName());
        if (enabled && args.hasFlag('m') && sender instanceof Player) {
            trait.mount((Player)sender);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "copy (--name newname)", desc = "Copies an NPC", modifiers = { "copy" }, min = 1, max = 1, permission = "citizens.npc.copy")
    public void copy(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "name" }) String name) throws CommandException {
        if (name == null) {
            name = npc.getRawName();
        }
        final NPC copy = npc.clone();
        if (!copy.getRawName().equals(name)) {
            copy.setName(name);
        }
        if (copy.getOrAddTrait(Spawned.class).shouldSpawn() && args.getSenderLocation() != null) {
            final Location location = args.getSenderLocation();
            location.getChunk().load();
            copy.teleport(location, PlayerTeleportEvent.TeleportCause.COMMAND);
            copy.getOrAddTrait(CurrentLocation.class).setLocation(location);
        }
        final CommandSenderCreateNPCEvent event = (sender instanceof Player) ? new PlayerCloneNPCEvent((Player)sender, npc, copy) : new CommandSenderCloneNPCEvent(sender, npc, copy);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            event.getNPC().destroy();
            String reason = "Couldn't create NPC.";
            if (!event.getCancelReason().isEmpty()) {
                reason = reason + " Reason: " + event.getCancelReason();
            }
            throw new CommandException(reason);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.copy.copied", npc.getName());
        this.selector.select(sender, copy);
        this.history.add(sender, new CreateNPCHistoryItem(copy));
    }
    
    @Command(aliases = { "npc" }, usage = "create [name] ((-b(aby),u(nspawned),s(ilent),t(emporary),c(enter),p(acket)) --at [x:y:z:world] --type [type] --item (item) --trait ['trait1, trait2...'] --model [model name] --nameplate [true|false|hover] --temporaryticks [ticks] --registry [registry name]", desc = "Create a new NPC", flags = "bustpc", modifiers = { "create" }, min = 2, permission = "citizens.npc.create")
    @Requirements
    public void create(final CommandContext args, final CommandSender sender, NPC npc, @Flag({ "at" }) final Location at, @Flag(value = { "type" }, defValue = "PLAYER") final EntityType type, @Flag({ "trait" }) final String traits, @Flag(value = { "nameplate" }, completions = { "true", "false", "hover" }) final String nameplate, @Flag({ "temporaryticks" }) final Integer temporaryTicks, @Flag({ "item" }) final String item, @Flag({ "template" }) final String templateName, @Flag({ "registry" }) final String registryName) throws CommandException {
        String name = args.getJoinedStrings(1).trim();
        if (args.hasValueFlag("type")) {
            if (type == null) {
                throw new CommandException(Messaging.tr("citizens.commands.npc.create.invalid-mobtype", args.getFlag("type")));
            }
            if (!EntityControllers.controllerExistsForType(type)) {
                throw new CommandException(Messaging.tr("citizens.commands.npc.create.mobtype-missing", args.getFlag("type")));
            }
        }
        final int nameLength = SpigotUtil.getMaxNameLength(type);
        if (Placeholders.replace(Messaging.parseComponents(name), sender, npc).length() > nameLength) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.create.npc-name-too-long", nameLength);
            name = name.substring(0, nameLength);
        }
        if (name.length() == 0) {
            throw new CommandException();
        }
        if (!sender.hasPermission("citizens.npc.create.*") && !sender.hasPermission("citizens.npc.createall") && !sender.hasPermission("citizens.npc.create." + type.name().toLowerCase().replace("_", ""))) {
            throw new NoPermissionsException();
        }
        NPCRegistry registry = CitizensAPI.getNPCRegistry();
        if (registryName != null) {
            registry = CitizensAPI.getNamedNPCRegistry(registryName);
            if (registry == null) {
                registry = CitizensAPI.createNamedNPCRegistry(registryName, new MemoryNPCDataStore());
                Messaging.send(sender, "An in-memory registry has been created named [[" + registryName + "]].");
            }
        }
        if (args.hasFlag('t') || temporaryTicks != null) {
            registry = this.temporaryRegistry;
        }
        if (item != null) {
            final ItemStack stack = new ItemStack(Material.STONE, 1);
            try {
                Bukkit.getUnsafe().modifyItemStack(stack, item);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
            npc = registry.createNPCUsingItem(type, name, stack);
        }
        else {
            npc = registry.createNPC(type, name);
        }
        String msg = "Created [[" + npc.getName() + "]] (ID [[" + npc.getId() + "]])";
        if (args.hasFlag('b')) {
            msg += " as a baby";
            npc.getOrAddTrait(Age.class).setAge(-24000);
        }
        if (args.hasFlag('s')) {
            npc.data().set(NPC.Metadata.SILENT, true);
        }
        if (nameplate != null) {
            npc.data().set(NPC.Metadata.NAMEPLATE_VISIBLE, nameplate.equalsIgnoreCase("hover") ? nameplate.toLowerCase() : Boolean.valueOf(Boolean.parseBoolean(nameplate)));
        }
        if (!Settings.Setting.SERVER_OWNS_NPCS.asBoolean()) {
            npc.getOrAddTrait(Owner.class).setOwner(sender);
        }
        if (temporaryTicks != null) {
            final NPC temp = npc;
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> {
                if (this.temporaryRegistry.getByUniqueId(temp.getUniqueId()) == temp) {
                    temp.destroy();
                }
                return;
            }, (long)temporaryTicks);
        }
        npc.getOrAddTrait(MobType.class).setType(type);
        if (args.hasFlag('p')) {
            npc.addTrait(PacketNPC.class);
        }
        Location spawnLoc = null;
        if (sender instanceof Player) {
            spawnLoc = args.getSenderLocation();
        }
        else if (sender instanceof BlockCommandSender) {
            spawnLoc = args.getSenderLocation();
        }
        final CommandSenderCreateNPCEvent event = (sender instanceof Player) ? new PlayerCreateNPCEvent((Player)sender, npc) : new CommandSenderCreateNPCEvent(sender, npc);
        Bukkit.getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            npc.destroy();
            String reason = "Couldn't create NPC.";
            if (!event.getCancelReason().isEmpty()) {
                reason = reason + " Reason: " + event.getCancelReason();
            }
            throw new CommandException(reason);
        }
        if (at != null) {
            if (!sender.hasPermission("citizens.npc.create-at-location")) {
                throw new NoPermissionsException();
            }
            spawnLoc = at;
            spawnLoc.getChunk().load();
        }
        if (spawnLoc == null) {
            npc.destroy();
            throw new CommandException("citizens.commands.npc.create.invalid-location");
        }
        if (args.hasFlag('c')) {
            spawnLoc = Util.getCenterLocation(spawnLoc.getBlock());
        }
        if (!args.hasFlag('u')) {
            npc.spawn(spawnLoc, SpawnReason.CREATE);
        }
        if (traits != null) {
            final Iterable<String> parts = Splitter.on(',').trimResults().split((CharSequence)traits);
            final StringBuilder builder = new StringBuilder();
            for (final String tr : parts) {
                final Trait trait = CitizensAPI.getTraitFactory().getTrait(tr);
                if (trait == null) {
                    continue;
                }
                npc.addTrait(trait);
                builder.append(StringHelper.wrap(tr) + ", ");
            }
            if (builder.length() > 0) {
                builder.delete(builder.length() - 2, builder.length());
            }
            msg = msg + " with traits " + builder.toString();
        }
        if (templateName != null) {
            final Iterable<String> parts = Splitter.on(',').trimResults().split((CharSequence)templateName);
            final StringBuilder builder = new StringBuilder();
            for (final String part : parts) {
                final Template template = Template.byName(part);
                if (template == null) {
                    continue;
                }
                template.apply(npc);
                builder.append(StringHelper.wrap(part) + ", ");
            }
            if (builder.length() > 0) {
                builder.delete(builder.length() - 2, builder.length());
            }
            msg = msg + " with templates " + builder.toString();
        }
        this.selector.select(sender, npc);
        this.history.add(sender, new CreateNPCHistoryItem(npc));
        Messaging.send(sender, msg + '.');
    }
    
    @Command(aliases = { "npc" }, usage = "debug -p(aths) -n(avigation)", desc = "Display debugging information", modifiers = { "debug" }, min = 1, max = 1, flags = "pn", permission = "citizens.npc.debug")
    @Requirements(ownership = true, selected = true)
    public void debug(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if (args.hasFlag('p')) {
            npc.getNavigator().getDefaultParameters().debug(!npc.getNavigator().getDefaultParameters().debug());
            Messaging.send(sender, "Path debugging set to " + npc.getNavigator().getDefaultParameters().debug());
        }
        else if (args.hasFlag('n')) {
            String output = "Use new finder [[" + npc.getNavigator().getDefaultParameters().useNewPathfinder();
            output = output + "]] distance margin [[" + npc.getNavigator().getDefaultParameters().distanceMargin() + "]] (path margin [[" + npc.getNavigator().getDefaultParameters().pathDistanceMargin() + "]])<br>";
            output = output + "Teleport if below " + npc.getNavigator().getDefaultParameters().destinationTeleportMargin() + " blocks<br>";
            output = output + "Range [[" + npc.getNavigator().getDefaultParameters().range() + "]] speed [[" + npc.getNavigator().getDefaultParameters().speed() + "]]<br>";
            output = output + "Stuck action [[" + npc.getNavigator().getDefaultParameters().stuckAction() + "]]<br>";
            Messaging.send(sender, output);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "despawn (id)", desc = "Despawn a NPC", modifiers = { "despawn" }, min = 1, max = 2, permission = "citizens.npc.despawn")
    @Requirements
    public void despawn(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final NPCCommandSelector.Callback callback = npc1 -> {
            if (npc1 == null) {
                new CommandException("citizens.commands.npc.spawn.missing-npc-id", new Object[] { args.getString(1) });
                throw;
            }
            else {
                npc1.getOrAddTrait(Spawned.class).setSpawned(false);
                npc1.despawn(DespawnReason.REMOVAL);
                Messaging.sendTr(sender, "citizens.commands.npc.despawn.despawned", npc1.getName());
                return;
            }
        };
        if (npc == null || args.argsLength() == 2) {
            if (args.argsLength() < 2) {
                throw new CommandException("citizens.commands.requirements.must-have-selected");
            }
            NPCCommandSelector.startWithCallback(callback, CitizensAPI.getNPCRegistry(), sender, args, args.getString(1));
        }
        else {
            callback.run(npc);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "drops", desc = "Edit an NPC's drops", modifiers = { "drops" }, min = 1, max = 1, permission = "citizens.npc.drops")
    @Requirements(ownership = true, selected = true)
    public void drops(final CommandContext args, final Player sender, final NPC npc) throws CommandException {
        final DropsTrait trait = npc.getOrAddTrait(DropsTrait.class);
        trait.displayEditor(sender);
    }
    
    @Command(aliases = { "npc" }, usage = "endercrystal -b(ottom)", desc = "Edit endercrystal modifiers", modifiers = { "endercrystal" }, min = 1, max = 1, flags = "b", permission = "citizens.npc.endercrystal")
    @Requirements(ownership = true, selected = true, types = { EntityType.ENDER_CRYSTAL })
    public void endercrystal(final CommandContext args, final Player sender, final NPC npc) throws CommandException {
        if (args.hasFlag('b')) {
            final EnderCrystalTrait trait = npc.getOrAddTrait(EnderCrystalTrait.class);
            final boolean showing = !trait.isShowBase();
            trait.setShowBase(showing);
            Messaging.sendTr((CommandSender)sender, showing ? "citizens.commands.npc.endercrystal.showing-bottom" : "citizens.commands.npc.endercrystal.not-showing-bottom", npc.getName());
            return;
        }
        throw new CommandException();
    }
    
    @Command(aliases = { "npc" }, usage = "enderman -a(ngry)", desc = "Set enderman modifiers", flags = "a", modifiers = { "enderman" }, min = 1, max = 2, permission = "citizens.npc.enderman")
    public void enderman(final CommandContext args, final Player sender, final NPC npc) throws CommandException {
        if (args.hasFlag('a')) {
            final boolean angry = npc.getOrAddTrait(EndermanTrait.class).toggleAngry();
            Messaging.sendTr((CommandSender)sender, angry ? "citizens.commands.npc.enderman.angry-set" : "citizens.commands.npc.enderman.angry-unset", npc.getName());
        }
        throw new CommandUsageException();
    }
    
    @Command(aliases = { "npc" }, usage = "flyable (true|false)", desc = "Toggles or sets an NPC's flyable status", modifiers = { "flyable" }, min = 1, max = 2, permission = "citizens.npc.flyable")
    @Requirements(selected = true, ownership = true, excludedTypes = { EntityType.BAT, EntityType.BLAZE, EntityType.ENDER_DRAGON, EntityType.GHAST, EntityType.WITHER })
    public void flyable(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Boolean explicit) throws CommandException {
        boolean flyable = (explicit != null) ? explicit : (!npc.isFlyable());
        npc.setFlyable(flyable);
        flyable = npc.isFlyable();
        Messaging.sendTr(sender, flyable ? "citizens.commands.npc.flyable.set" : "citizens.commands.npc.flyable.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "follow (player name|NPC id) (-p[rotect])", desc = "Toggles NPC following you", flags = "p", modifiers = { "follow" }, min = 1, max = 2, permission = "citizens.npc.follow")
    public void follow(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final boolean protect = args.hasFlag('p');
        final FollowTrait trait = npc.getOrAddTrait(FollowTrait.class);
        trait.setProtect(protect);
        String name = sender.getName();
        if (args.argsLength() > 1) {
            name = args.getString(1);
        }
        final OfflinePlayer player = Bukkit.getOfflinePlayer(name);
        if (!player.hasPlayedBefore() && !player.isOnline()) {
            final NPCCommandSelector.Callback callback = followingNPC -> {
                if (followingNPC == null) {
                    throw new CommandException("citizens.commands.requirements.must-have-selected");
                }
                else if (!(sender instanceof ConsoleCommandSender) && !followingNPC.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                    throw new CommandException("citizens.commands.requirements.must-be-owner");
                }
                else {
                    final boolean following2 = !trait.isEnabled();
                    trait.follow(following2 ? followingNPC.getEntity() : null);
                    Messaging.sendTr(sender, following2 ? "citizens.commands.npc.follow.set" : "citizens.commands.npc.follow.unset", npc.getName(), followingNPC.getName());
                    return;
                }
            };
            NPCCommandSelector.startWithCallback(callback, CitizensAPI.getNPCRegistry(), sender, args, args.getString(1));
            return;
        }
        final boolean following = !trait.isEnabled();
        trait.follow((Entity)(following ? player.getPlayer() : null));
        Messaging.sendTr(sender, following ? "citizens.commands.npc.follow.set" : "citizens.commands.npc.follow.unset", npc.getName(), player.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "gamemode [gamemode]", desc = "Changes the gamemode", modifiers = { "gamemode" }, min = 1, max = 2, permission = "citizens.npc.gamemode")
    @Requirements(selected = true, ownership = true, types = { EntityType.PLAYER })
    public void gamemode(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final GameMode mode) {
        final Player player = (Player)npc.getEntity();
        if (args.argsLength() == 1) {
            Messaging.sendTr(sender, "citizens.commands.npc.gamemode.describe", npc.getName(), player.getGameMode().name().toLowerCase());
            return;
        }
        if (mode == null) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.gamemode.invalid", args.getString(1));
            return;
        }
        npc.getOrAddTrait(GameModeTrait.class).setGameMode(mode);
        Messaging.sendTr(sender, "citizens.commands.npc.gamemode.set", Util.prettyEnum((Enum<?>)mode));
    }
    
    @Command(aliases = { "npc" }, usage = "glowing --color [minecraft chat color]", desc = "Toggles an NPC's glowing status", modifiers = { "glowing" }, min = 1, max = 1, permission = "citizens.npc.glowing")
    @Requirements(selected = true, ownership = true)
    public void glowing(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "color" }) final ChatColor color) throws CommandException {
        if (color != null) {
            npc.getOrAddTrait(ScoreboardTrait.class).setColor(color);
            if (!npc.data().has(NPC.Metadata.GLOWING)) {
                npc.data().setPersistent(NPC.Metadata.GLOWING, true);
            }
            Messaging.sendTr(sender, "citizens.commands.npc.glowing.color-set", npc.getName(), color + Util.prettyEnum((Enum<?>)color));
            return;
        }
        npc.data().setPersistent(NPC.Metadata.GLOWING, !npc.data().get(NPC.Metadata.GLOWING, false));
        final boolean glowing = npc.data().get(NPC.Metadata.GLOWING);
        Messaging.sendTr(sender, glowing ? "citizens.commands.npc.glowing.set" : "citizens.commands.npc.glowing.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "gravity", desc = "Toggles gravity", modifiers = { "gravity" }, min = 1, max = 1, permission = "citizens.npc.gravity")
    public void gravity(final CommandContext args, final CommandSender sender, final NPC npc) {
        final boolean nogravity = npc.getOrAddTrait(Gravity.class).toggle();
        final String key = nogravity ? "citizens.commands.npc.gravity.disabled" : "citizens.commands.npc.gravity.enabled";
        Messaging.sendTr(sender, key, npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "hitbox --scale [scale] --width/height [value]", desc = "Sets the NPC hitbox", modifiers = { "hitbox" }, min = 1, max = 1, permission = "citizens.npc.hitbox")
    public void hitbox(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "scale" }) final Float scale, @Flag({ "width" }) final Float width, @Flag({ "height" }) final Float height) {
        if (scale != null) {
            npc.getOrAddTrait(BoundingBoxTrait.class).setScale(scale);
        }
        if (width != null) {
            npc.getOrAddTrait(BoundingBoxTrait.class).setWidth(width);
        }
        if (height != null) {
            npc.getOrAddTrait(BoundingBoxTrait.class).setHeight(height);
        }
        final EntityDim dim = npc.getOrAddTrait(BoundingBoxTrait.class).getAdjustedBoundingBox();
        Messaging.sendTr(sender, "citizens.commands.npc.hitbox.set", "width " + dim.width + " height " + dim.height);
    }
    
    @Command(aliases = { "npc" }, usage = "hologram add [text] | set [line #] [text] | remove [line #] | clear | lineheight [height] | direction [up|down]", desc = "Controls NPC hologram text", modifiers = { "hologram" }, min = 1, max = -1, permission = "citizens.npc.hologram")
    public void hologram(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(value = 1, completions = { "add", "set", "remove", "clear", "lineheight", "direction" }) final String action) throws CommandException {
        final HologramTrait trait = npc.getOrAddTrait(HologramTrait.class);
        if (args.argsLength() == 1) {
            String output = Messaging.tr("citizens.commands.npc.hologram.text-describe-header", npc.getName());
            final List<String> lines = trait.getLines();
            for (int i = 0; i < lines.size(); ++i) {
                final String line = lines.get(i);
                output = output + "<br>    [[" + i + "]] - " + line;
            }
            Messaging.send(sender, output);
            return;
        }
        if (action.equalsIgnoreCase("set")) {
            if (args.argsLength() == 2) {
                throw new CommandException("citizens.commands.npc.hologram.invalid-text-id");
            }
            final int idx = Math.max(0, args.getInteger(2));
            if (idx >= trait.getLines().size()) {
                throw new CommandException("citizens.commands.npc.hologram.invalid-text-id");
            }
            if (args.argsLength() == 3) {
                throw new CommandException("citizens.commands.npc.hologram.text-missing");
            }
            trait.setLine(idx, args.getJoinedStrings(3));
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.text-set", idx, args.getJoinedStrings(3));
        }
        else if (action.equalsIgnoreCase("add")) {
            if (args.argsLength() == 2) {
                throw new CommandException("citizens.commands.npc.hologram.text-missing");
            }
            trait.addLine(args.getJoinedStrings(2));
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.line-add", args.getJoinedStrings(2));
        }
        else if (action.equalsIgnoreCase("remove")) {
            if (args.argsLength() == 2) {
                throw new CommandException("citizens.commands.npc.hologram.invalid-text-id");
            }
            final int idx = Math.max(0, args.getInteger(2));
            if (idx >= trait.getLines().size()) {
                throw new CommandException("citizens.commands.npc.hologram.invalid-text-id");
            }
            trait.removeLine(idx);
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.line-removed", idx);
        }
        else if (action.equalsIgnoreCase("clear")) {
            trait.clear();
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.cleared", new Object[0]);
        }
        else if (action.equalsIgnoreCase("lineheight")) {
            trait.setLineHeight(args.getDouble(2));
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.line-height-set", args.getDouble(2));
        }
        else if (action.equalsIgnoreCase("direction")) {
            final HologramTrait.HologramDirection direction = args.getString(2).equalsIgnoreCase("up") ? HologramTrait.HologramDirection.BOTTOM_UP : HologramTrait.HologramDirection.TOP_DOWN;
            trait.setDirection(direction);
            Messaging.sendTr(sender, "citizens.commands.npc.hologram.direction-set", Util.prettyEnum(direction));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "homeloc --location [loc] --delay [delay] --distance [distance] -h(ere) -p(athfind) -t(eleport)", desc = "Controls home location", modifiers = { "home" }, min = 1, max = 1, flags = "pth", permission = "citizens.npc.home")
    @Requirements(ownership = true, selected = true)
    public void home(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "location" }) final Location loc, @Flag({ "delay" }) final Duration delay, @Flag({ "distance" }) final Double distance) throws CommandException {
        final HomeTrait trait = npc.getOrAddTrait(HomeTrait.class);
        String output = "";
        if (args.hasFlag('h')) {
            if (!(sender instanceof Player)) {
                throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.living-entity", new Object[0]));
            }
            trait.setHomeLocation(((Player)sender).getLocation());
            output += Messaging.tr("citizens.commands.npc.home.home-set", Util.prettyPrintLocation(trait.getHomeLocation()));
        }
        if (loc != null) {
            trait.setHomeLocation(loc);
            output = output + " " + Messaging.tr("citizens.commands.npc.home.home-set", Util.prettyPrintLocation(trait.getHomeLocation()));
        }
        if (distance != null) {
            trait.setDistanceBlocks(distance);
            output = output + " " + Messaging.tr("citizens.commands.npc.home.distance-set", trait.getDistanceBlocks());
        }
        if (args.hasFlag('p')) {
            trait.setReturnStrategy(HomeTrait.ReturnStrategy.PATHFIND);
            output = output + " " + Messaging.tr("citizens.commands.npc.home.pathfind-set", npc.getName());
        }
        if (args.hasFlag('t')) {
            trait.setReturnStrategy(HomeTrait.ReturnStrategy.TELEPORT);
            output = output + " " + Messaging.tr("citizens.commands.npc.home.teleport-set", npc.getName());
        }
        if (delay != null) {
            trait.setDelayTicks(Util.toTicks(delay));
            output = output + " " + Messaging.tr("citizens.commands.npc.home.delay-set", Util.toTicks(delay));
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "horse|donkey|mule (--color color) (--type type) (--style style) (-cb)", desc = "Sets horse and horse-like entity modifiers", help = "Use the -c flag to make the NPC have a chest, or the -b flag to stop them from having a chest.", modifiers = { "horse", "donkey", "mule" }, min = 1, max = 1, flags = "cb", permission = "citizens.npc.horse")
    @Requirements(selected = true, ownership = true)
    public void horse(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "color", "colour" }) final Horse.Color color, @Flag({ "style" }) final Horse.Style style) throws CommandException {
        final EntityType type = npc.getOrAddTrait(MobType.class).getType();
        if (!Util.isHorse(type)) {
            throw new CommandException("citizens.commands.requirements.disallowed-mobtype", new Object[] { Util.prettyEnum((Enum<?>)type) });
        }
        final HorseModifiers horse = npc.getOrAddTrait(HorseModifiers.class);
        String output = "";
        if (args.hasFlag('c')) {
            horse.setCarryingChest(true);
            output = output + Messaging.tr("citizens.commands.npc.horse.chest-set", new Object[0]) + " ";
        }
        else if (args.hasFlag('b')) {
            horse.setCarryingChest(false);
            output = output + Messaging.tr("citizens.commands.npc.horse.chest-unset", new Object[0]) + " ";
        }
        if (type == EntityType.HORSE && (args.hasValueFlag("color") || args.hasValueFlag("colour"))) {
            if (color == null) {
                final String valid = Util.listValuesPretty((Enum<?>[])Horse.Color.values());
                throw new CommandException("citizens.commands.npc.horse.invalid-color", new Object[] { valid });
            }
            horse.setColor(color);
            output += Messaging.tr("citizens.commands.npc.horse.color-set", Util.prettyEnum((Enum<?>)color));
        }
        if (type == EntityType.HORSE && args.hasValueFlag("style")) {
            if (style == null) {
                final String valid = Util.listValuesPretty((Enum<?>[])Horse.Style.values());
                throw new CommandException("citizens.commands.npc.horse.invalid-style", new Object[] { valid });
            }
            horse.setStyle(style);
            output += Messaging.tr("citizens.commands.npc.horse.style-set", Util.prettyEnum((Enum<?>)style));
        }
        if (output.isEmpty()) {
            Messaging.sendTr(sender, "citizens.commands.npc.horse.describe", Util.prettyEnum((Enum<?>)horse.getColor()), Util.prettyEnum((Enum<?>)type), Util.prettyEnum((Enum<?>)horse.getStyle()));
        }
        else {
            Messaging.send(sender, output);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "hurt [damage]", desc = "Damages the NPC", modifiers = { "hurt" }, min = 2, max = 2, permission = "citizens.npc.hurt")
    public void hurt(final CommandContext args, final CommandSender sender, final NPC npc) {
        if (!(npc.getEntity() instanceof Damageable)) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.hurt.not-damageable", Util.prettyEnum((Enum<?>)npc.getOrAddTrait(MobType.class).getType()));
            return;
        }
        if (npc.isProtected()) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.hurt.protected", new Object[0]);
            return;
        }
        ((Damageable)npc.getEntity()).damage((double)args.getInteger(1));
    }
    
    @Command(aliases = { "npc" }, usage = "id", desc = "Sends the selected NPC's ID to the sender", modifiers = { "id" }, min = 1, max = 1, permission = "citizens.npc.id")
    public void id(final CommandContext args, final CommandSender sender, final NPC npc) {
        sender.sendMessage(Integer.toString(npc.getId()));
    }
    
    @Command(aliases = { "npc" }, usage = "inventory", desc = "Show's an NPC's inventory", modifiers = { "inventory" }, min = 1, max = 1, permission = "citizens.npc.inventory")
    public void inventory(final CommandContext args, final CommandSender sender, final NPC npc) {
        npc.getOrAddTrait(Inventory.class).openInventory((Player)sender);
    }
    
    @Command(aliases = { "npc" }, usage = "item (item) (metadata) (-h(and))", desc = "Sets the NPC's item", modifiers = { "item" }, min = 1, max = 3, flags = "h", permission = "citizens.npc.item")
    @Requirements(selected = true, ownership = true)
    public void item(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Material mat, @Arg(2) final String modify) throws CommandException {
        final EntityType type = npc.getOrAddTrait(MobType.class).getType();
        if (!type.name().contains("ITEM_FRAME") && type != EntityType.DROPPED_ITEM && type != EntityType.FALLING_BLOCK) {
            throw new CommandException("citizens.commands.requirements.disallowed-mobtype");
        }
        final ItemStack stack = args.hasFlag('h') ? ((Player)sender).getItemInHand() : new ItemStack(mat, 1);
        if (modify != null) {
            try {
                Bukkit.getUnsafe().modifyItemStack(stack, modify);
            }
            catch (final Throwable t) {
                t.printStackTrace();
            }
        }
        if (mat == null && !args.hasFlag('h')) {
            throw new CommandException("citizens.commands.npc.item.unknown-material");
        }
        npc.setItemProvider(() -> stack);
        if (npc.isSpawned()) {
            npc.despawn(DespawnReason.PENDING_RESPAWN);
            npc.spawn(npc.getStoredLocation(), SpawnReason.RESPAWN);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.item.item-set", Util.prettyEnum((Enum<?>)stack.getType()));
    }
    
    @Command(aliases = { "npc" }, usage = "jump", desc = "Makes the NPC jump", modifiers = { "jump" }, min = 1, max = 1, permission = "citizens.npc.jump")
    public void jump(final CommandContext args, final CommandSender sender, final NPC npc) {
        NMS.setShouldJump(npc.getEntity());
    }
    
    @Command(aliases = { "npc" }, usage = "leashable", desc = "Toggles leashability", modifiers = { "leashable" }, min = 1, max = 1, flags = "t", permission = "citizens.npc.leashable")
    @Requirements(selected = true, ownership = true, excludedTypes = { EntityType.PLAYER })
    public void leashable(final CommandContext args, final CommandSender sender, final NPC npc) {
        final boolean vulnerable = !npc.data().get(NPC.Metadata.LEASH_PROTECTED, true);
        if (args.hasFlag('t')) {
            npc.data().set(NPC.Metadata.LEASH_PROTECTED, vulnerable);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.LEASH_PROTECTED, vulnerable);
        }
        final String key = vulnerable ? "citizens.commands.npc.leashable.stopped" : "citizens.commands.npc.leashable.set";
        Messaging.sendTr(sender, key, npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "list (page) ((-a) --owner (owner) --type (type) --char (char) --registry (name))", desc = "List NPCs", flags = "a", modifiers = { "list" }, min = 1, max = 2, permission = "citizens.npc.list")
    @Requirements
    public void list(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "owner" }) final String owner, @Flag({ "type" }) final EntityType type, @Flag({ "page" }) final Integer page, @Flag({ "registry" }) final String registry) throws CommandException {
        final NPCRegistry source = (registry != null) ? CitizensAPI.getNamedNPCRegistry(registry) : CitizensAPI.getNPCRegistry();
        if (source == null) {
            throw new CommandException();
        }
        final List<NPC> npcs = new ArrayList<NPC>();
        if (args.hasFlag('a')) {
            for (final NPC add : source.sorted()) {
                npcs.add(add);
            }
        }
        else if (owner != null) {
            for (final NPC add : source.sorted()) {
                if (!npcs.contains(add) && add.getOrAddTrait(Owner.class).isOwnedBy(owner)) {
                    npcs.add(add);
                }
            }
        }
        else if (sender instanceof Player) {
            for (final NPC add : source.sorted()) {
                if (!npcs.contains(add) && add.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                    npcs.add(add);
                }
            }
        }
        if (args.hasValueFlag("type")) {
            if (type == null) {
                throw new CommandException("citizens.commands.invalid-mobtype", new Object[] { type });
            }
            final Iterator<NPC> iterator = npcs.iterator();
            while (iterator.hasNext()) {
                if (iterator.next().getOrAddTrait(MobType.class).getType() != type) {
                    iterator.remove();
                }
            }
        }
        final Paginator paginator = new Paginator().header("NPCs").console(sender instanceof ConsoleCommandSender).enablePageSwitcher('/' + args.getRawCommand() + " --page $page");
        for (int i = 0; i < npcs.size(); ++i) {
            final int id = npcs.get(i).getId();
            final String line = StringHelper.wrap(id) + " " + npcs.get(i).getName() + " (<click:run_command:/npc tp --id " + id + "><hover:show_text:Teleport to this NPC>[[tp]]</hover></click>) (<click:run_command:/npc tph --id " + id + "><hover:show_text:Teleport NPC to me>[[summon]]</hover></click>) (<click:run_command:/npc remove " + id + "><hover:show_text:Remove this NPC><red>-</red></hover></click>)";
            paginator.addLine(line);
        }
        final int op = (page == null) ? args.getInteger(1, 1) : page;
        if (!paginator.sendPage(sender, op)) {
            throw new CommandException("citizens.commands.page-missing", new Object[] { op });
        }
    }
    
    @Command(aliases = { "npc" }, usage = "lookclose --range [range] -r[ealistic looking] --randomlook [true|false] --perplayer [true|false] --randomswitchtargets [true|false] --randompitchrange [min,max] --randomyawrange [min,max] --disablewhennavigating [true|false] --targetnpcs [true|false]", desc = "Toggle whether a NPC will look when a player is near", modifiers = { "lookclose", "look" }, min = 1, max = 1, flags = "r", permission = "citizens.npc.lookclose")
    public void lookClose(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "randomlook", "rlook" }) final Boolean randomlook, @Flag({ "range" }) final Double range, @Flag({ "randomlookdelay" }) final Duration randomLookDelay, @Flag({ "randomyawrange" }) final String randomYaw, @Flag({ "randompitchrange" }) final String randomPitch, @Flag({ "randomswitchtargets" }) final Boolean randomSwitchTargets, @Flag({ "headonly" }) final Boolean headonly, @Flag({ "linkedbody" }) final Boolean linkedbody, @Flag({ "disablewhennavigating" }) final Boolean disableWhenNavigating, @Flag({ "perplayer" }) final Boolean perPlayer, @Flag({ "targetnpcs" }) final Boolean targetNPCs) throws CommandException {
        boolean toggle = true;
        final LookClose trait = npc.getOrAddTrait(LookClose.class);
        if (randomlook != null) {
            trait.setRandomLook(randomlook);
            Messaging.sendTr(sender, ((boolean)randomlook) ? "citizens.commands.npc.lookclose.random-set" : "citizens.commands.npc.lookclose.random-stopped", npc.getName());
            toggle = false;
        }
        if (perPlayer != null) {
            trait.setPerPlayer(perPlayer);
            Messaging.sendTr(sender, ((boolean)perPlayer) ? "citizens.commands.npc.lookclose.perplayer-set" : "citizens.commands.npc.lookclose.perplayer-unset", npc.getName());
            toggle = false;
        }
        if (headonly != null) {
            trait.setHeadOnly(headonly);
            Messaging.sendTr(sender, ((boolean)headonly) ? "citizens.commands.npc.lookclose.headonly-set" : "citizens.commands.npc.lookclose.headonly-unset", npc.getName());
            toggle = false;
        }
        if (linkedbody != null) {
            trait.setLinkedBody(linkedbody);
            Messaging.sendTr(sender, ((boolean)linkedbody) ? "citizens.commands.npc.lookclose.linkedbody-set" : "citizens.commands.npc.lookclose.linkedbody-unset", npc.getName());
            toggle = false;
        }
        if (randomSwitchTargets != null) {
            trait.setRandomlySwitchTargets(randomSwitchTargets);
            Messaging.sendTr(sender, ((boolean)randomSwitchTargets) ? "citizens.commands.npc.lookclose.random-target-switch-enabled" : "citizens.commands.npc.lookclose.random-target-switch-disabled", npc.getName());
            toggle = false;
        }
        if (targetNPCs != null) {
            trait.setTargetNPCs(targetNPCs);
            Messaging.sendTr(sender, ((boolean)targetNPCs) ? "citizens.commands.npc.lookclose.target-npcs-set" : "citizens.commands.npc.lookclose.target-npcs-unset", npc.getName());
            toggle = false;
        }
        if (disableWhenNavigating != null) {
            trait.setDisableWhileNavigating(disableWhenNavigating);
            Messaging.sendTr(sender, ((boolean)disableWhenNavigating) ? "citizens.commands.npc.lookclose.disable-when-navigating" : "citizens.commands.npc.lookclose.enable-when-navigating", npc.getName());
            toggle = false;
        }
        if (range != null) {
            trait.setRange(range);
            Messaging.sendTr(sender, "citizens.commands.npc.lookclose.range-set", range);
            toggle = false;
        }
        if (args.hasFlag('r')) {
            trait.setRealisticLooking(!trait.useRealisticLooking());
            Messaging.sendTr(sender, trait.useRealisticLooking() ? "citizens.commands.npc.lookclose.rl-set" : "citizens.commands.npc.lookclose.rl-unset", npc.getName());
            toggle = false;
        }
        if (randomLookDelay != null) {
            trait.setRandomLookDelay(Math.max(1, Util.toTicks(randomLookDelay)));
            Messaging.sendTr(sender, "citizens.commands.npc.lookclose.random-look-delay-set", npc.getName(), Util.toTicks(randomLookDelay));
            toggle = false;
        }
        if (randomPitch != null) {
            try {
                final String[] parts = randomPitch.split(",");
                final float min = Float.parseFloat(parts[0]);
                final float max = Float.parseFloat(parts[1]);
                if (min > max) {
                    throw new IllegalArgumentException();
                }
                trait.setRandomLookPitchRange(min, max);
            }
            catch (final Exception e) {
                throw new CommandException(Messaging.tr("citizens.commands.npc.lookclose.error-random-range", randomPitch));
            }
            Messaging.sendTr(sender, "citizens.commands.npc.lookclose.random-pitch-range-set", npc.getName(), randomPitch);
            toggle = false;
        }
        if (randomYaw != null) {
            try {
                final String[] parts = randomYaw.split(",");
                final float min = Float.parseFloat(parts[0]);
                final float max = Float.parseFloat(parts[1]);
                if (min > max) {
                    throw new IllegalArgumentException();
                }
                trait.setRandomLookYawRange(min, max);
            }
            catch (final Exception e) {
                throw new CommandException(Messaging.tr("citizens.commands.npc.lookclose.error-random-range", randomYaw));
            }
            Messaging.sendTr(sender, "citizens.commands.npc.lookclose.random-yaw-range-set", npc.getName(), randomYaw);
            toggle = false;
        }
        if (toggle) {
            Messaging.sendTr(sender, trait.toggle() ? "citizens.commands.npc.lookclose.set" : "citizens.commands.npc.lookclose.stopped", npc.getName());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "metadata set|get|remove [key] (value) (-t(emporary))", desc = "Manages NPC metadata", modifiers = { "metadata" }, flags = "t", min = 3, max = 4, permission = "citizens.npc.metadata")
    @Requirements(selected = true, ownership = true)
    public void metadata(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(value = 1, completions = { "set", "get", "remove" }) final String command, @Arg(2) final NPC.Metadata enumKey) throws CommandException {
        final String key = args.getString(2);
        if (command.equals("set")) {
            if (args.argsLength() != 4) {
                throw new CommandException();
            }
            Object metadata = args.getString(3);
            if (metadata.equals("false") || metadata.equals("true")) {
                metadata = Boolean.parseBoolean(args.getString(3));
            }
            try {
                metadata = Integer.parseInt(args.getString(3));
            }
            catch (final NumberFormatException nfe) {
                try {
                    metadata = Double.parseDouble(args.getString(3));
                }
                catch (final NumberFormatException ex) {}
            }
            if (args.hasFlag('t')) {
                if (enumKey != null) {
                    npc.data().set(enumKey, metadata);
                }
                else {
                    npc.data().set(key, metadata);
                }
            }
            else if (enumKey != null) {
                npc.data().set(enumKey, metadata);
            }
            else {
                npc.data().setPersistent(key, metadata);
            }
            Messaging.sendTr(sender, "citizens.commands.npc.metadata.set", (enumKey != null) ? enumKey : key, args.getString(3));
        }
        else if (command.equals("get")) {
            if (args.argsLength() != 3) {
                throw new CommandException();
            }
            Object data = (enumKey != null) ? npc.data().get(enumKey) : npc.data().get(key);
            if (data == null) {
                data = "null";
            }
            sender.sendMessage(data.toString());
        }
        else {
            if (!command.equals("remove")) {
                throw new CommandUsageException();
            }
            if (args.argsLength() != 3) {
                throw new CommandException();
            }
            if (enumKey != null) {
                npc.data().remove(enumKey);
            }
            else {
                npc.data().remove(key);
            }
            Messaging.sendTr(sender, "citizens.commands.npc.metadata.unset", (enumKey != null) ? enumKey : key, npc.getName());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "minecart (--item item_name(:data)) (--offset offset)", desc = "Sets minecart item", modifiers = { "minecart" }, min = 1, max = 1, flags = "", permission = "citizens.npc.minecart")
    @Requirements(selected = true, ownership = true, types = { EntityType.MINECART, EntityType.MINECART_CHEST, EntityType.MINECART_COMMAND, EntityType.MINECART_FURNACE, EntityType.MINECART_HOPPER, EntityType.MINECART_MOB_SPAWNER, EntityType.MINECART_TNT })
    public void minecart(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "item" }) String item) throws CommandException {
        if (item != null) {
            int data = 0;
            if (item.contains(":")) {
                final int dataIndex = item.indexOf(58);
                data = Integer.parseInt(item.substring(dataIndex + 1));
                item = item.substring(0, dataIndex);
            }
            final Material material = Material.matchMaterial(item);
            if (material == null) {
                throw new CommandException();
            }
            npc.data().setPersistent(NPC.Metadata.MINECART_ITEM, material.name());
            npc.data().setPersistent(NPC.Metadata.MINECART_ITEM_DATA, data);
        }
        if (args.hasValueFlag("offset")) {
            npc.data().setPersistent(NPC.Metadata.MINECART_OFFSET, args.getFlagInteger("offset"));
        }
        Messaging.sendTr(sender, "citizens.commands.npc.minecart.set", npc.data().get(NPC.Metadata.MINECART_ITEM, ""), npc.data().get(NPC.Metadata.MINECART_ITEM_DATA, 0), npc.data().get(NPC.Metadata.MINECART_OFFSET, 0));
    }
    
    @Command(aliases = { "npc" }, modifiers = { "mirror" }, usage = "mirror --name [true|false]", desc = "Controls mirroring of NPC skins and more", min = 1, max = 1, permission = "citizens.npc.mirror")
    @Requirements(selected = true, ownership = true)
    public void mirror(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "name" }) final Boolean name) {
        final MirrorTrait trait = npc.getOrAddTrait(MirrorTrait.class);
        if (name != null) {
            trait.setEnabled(true);
            trait.setMirrorName(name);
            Messaging.sendTr(sender, ((boolean)name) ? "citizens.commands.npc.mirror.namemirror-set" : "citizens.commands.npc.mirror.namemirror-unset", npc.getName());
        }
        else {
            final boolean enabled = !trait.isEnabled();
            trait.setEnabled(enabled);
            Messaging.sendTr(sender, enabled ? "citizens.commands.npc.mirror.set" : "citizens.commands.npc.mirror.unset", npc.getName());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "mount (--onnpc <npc id>) (-c (ancel))", desc = "Mounts a controllable NPC", modifiers = { "mount" }, min = 1, max = 1, flags = "c", permission = "citizens.npc.mount")
    public void mount(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "onnpc" }) final String onnpc) throws CommandException {
        if (onnpc != null) {
            NPC mount;
            try {
                final UUID uuid = UUID.fromString(onnpc);
                mount = CitizensAPI.getNPCRegistry().getByUniqueId(uuid);
            }
            catch (final IllegalArgumentException ex) {
                mount = CitizensAPI.getNPCRegistry().getById(args.getFlagInteger("onnpc"));
            }
            if (mount == null || !mount.isSpawned()) {
                throw new CommandException(Messaging.tr("citizens.commands.npc.mount.must-be-spawned", onnpc));
            }
            if (mount.equals(npc)) {
                throw new CommandException("citizens.commands.npc.mount.mount-on-itself");
            }
            NMS.mount(mount.getEntity(), npc.getEntity());
        }
        else {
            if (args.hasFlag('c')) {
                npc.getOrAddTrait(MountTrait.class).unmount();
                return;
            }
            final boolean enabled = npc.hasTrait(Controllable.class) && npc.getOrAddTrait(Controllable.class).isEnabled();
            if (!enabled) {
                Messaging.sendTr(sender, "citizens.commands.npc.controllable.not-controllable", npc.getName());
                return;
            }
            if (!(sender instanceof Player)) {
                throw new CommandException("citizens.commands.requirements.must-be-ingame");
            }
            final Player player = (Player)sender;
            final boolean success = npc.getOrAddTrait(Controllable.class).mount(player);
            if (!success) {
                Messaging.sendTr((CommandSender)player, "citizens.commands.npc.mount.failed", npc.getName());
            }
        }
    }
    
    @Command(aliases = { "npc" }, usage = "moveto x:y:z:world | x y z world", desc = "Teleports a NPC to a given location", modifiers = { "moveto" }, min = 1, valueFlags = { "x", "y", "z", "yaw", "pitch", "world" }, permission = "citizens.npc.moveto")
    public void moveto(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        if (!npc.isSpawned()) {
            npc.spawn(npc.getOrAddTrait(CurrentLocation.class).getLocation(), SpawnReason.COMMAND);
            if (!npc.isSpawned()) {
                throw new CommandException("NPC could not be spawned.");
            }
        }
        final Location current = npc.getEntity().getLocation();
        Location to;
        if (args.argsLength() > 1) {
            final String[] parts = (String[])Iterables.toArray(Splitter.on(':').split((CharSequence)args.getJoinedStrings(1, ':')), (Class)String.class);
            if (parts.length != 4 && parts.length != 3) {
                throw new CommandException("citizens.commands.npc.moveto.format");
            }
            final double x = Double.parseDouble(parts[0]);
            final double y = Double.parseDouble(parts[1]);
            final double z = Double.parseDouble(parts[2]);
            final World world = (parts.length == 4) ? Bukkit.getWorld(parts[3]) : current.getWorld();
            if (world == null) {
                throw new CommandException("citizens.commands.errors.missing-world");
            }
            to = new Location(world, x, y, z, current.getYaw(), current.getPitch());
        }
        else {
            to = current.clone();
            if (args.hasValueFlag("x")) {
                to.setX(args.getFlagDouble("x"));
            }
            if (args.hasValueFlag("y")) {
                to.setY(args.getFlagDouble("y"));
            }
            if (args.hasValueFlag("z")) {
                to.setZ(args.getFlagDouble("z"));
            }
            if (args.hasValueFlag("yaw")) {
                to.setYaw((float)args.getFlagDouble("yaw"));
            }
            if (args.hasValueFlag("pitch")) {
                to.setPitch((float)args.getFlagDouble("pitch"));
            }
            if (args.hasValueFlag("world")) {
                final World world2 = Bukkit.getWorld(args.getFlag("world"));
                if (world2 == null) {
                    throw new CommandException("citizens.commands.errors.missing-world");
                }
                to.setWorld(world2);
            }
        }
        npc.teleport(to, PlayerTeleportEvent.TeleportCause.COMMAND);
        NMS.look(npc.getEntity(), to.getYaw(), to.getPitch());
        Messaging.sendTr(sender, "citizens.commands.npc.moveto.teleported", npc.getName(), Util.prettyPrintLocation(to));
    }
    
    @Command(aliases = { "npc" }, modifiers = { "name", "hidename" }, usage = "name (-h(over))", desc = "Toggle nameplate visibility, or only show names on hover", min = 1, max = 1, flags = "h", permission = "citizens.npc.name")
    @Requirements(selected = true, ownership = true)
    public void name(final CommandContext args, final CommandSender sender, final NPC npc) {
        String old = npc.data().get(NPC.Metadata.NAMEPLATE_VISIBLE, true).toString();
        if (args.hasFlag('h')) {
            old = "hover";
        }
        else {
            old = (old.equals("hover") ? "true" : ("" + !Boolean.parseBoolean(old)));
        }
        npc.data().setPersistent(NPC.Metadata.NAMEPLATE_VISIBLE, old);
        npc.scheduleUpdate(NPC.NPCUpdate.PACKET);
        Messaging.sendTr(sender, "citizens.commands.npc.nameplate.set", old);
    }
    
    @Command(aliases = { "npc" }, desc = "Show basic NPC information", max = 0, permission = "citizens.npc.info")
    public void npc(final CommandContext args, final CommandSender sender, final NPC npc) {
        Messaging.send(sender, StringHelper.wrapHeader(npc.getName()));
        Messaging.send(sender, "    ID: [[" + npc.getId());
        final EntityType type = npc.getOrAddTrait(MobType.class).getType();
        Messaging.send(sender, "    UUID: [[" + npc.getUniqueId());
        Messaging.send(sender, "    Type: [[" + type);
        if (npc.isSpawned()) {
            final Location loc = npc.getEntity().getLocation();
            final String format = "    Spawned at [[%d, %d, %d, %.2f, %.2f (head %.2f)]] [[%s";
            Messaging.send(sender, String.format(format, loc.getBlockX(), loc.getBlockY(), loc.getBlockZ(), NMS.getYaw(npc.getEntity()), loc.getPitch(), NMS.getHeadYaw(npc.getEntity()), loc.getWorld().getName()));
        }
        Messaging.send(sender, "    Traits");
        for (final Trait trait : npc.getTraits()) {
            final String message = "     - [[" + trait.getName();
            Messaging.send(sender, message);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "ocelot (--type type) (-s(itting), -n(ot sitting))", desc = "Set the ocelot type of an NPC and whether it is sitting", modifiers = { "ocelot" }, min = 1, max = 1, requiresFlags = true, flags = "sn", permission = "citizens.npc.ocelot")
    @Requirements(selected = true, ownership = true, types = { EntityType.OCELOT })
    public void ocelot(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "type" }) final Ocelot.Type type) throws CommandException {
        final OcelotModifiers trait = npc.getOrAddTrait(OcelotModifiers.class);
        if (args.hasFlag('s')) {
            trait.setSitting(true);
        }
        else if (args.hasFlag('n')) {
            trait.setSitting(false);
        }
        if (args.hasValueFlag("type")) {
            if (type == null) {
                final String valid = Util.listValuesPretty((Enum<?>[])Ocelot.Type.values());
                throw new CommandException("citizens.commands.npc.ocelot.invalid-type", new Object[] { valid });
            }
            trait.setType(type);
            if (!trait.supportsOcelotType()) {
                Messaging.sendErrorTr(sender, "citizens.commands.npc.ocelot.deprecated", new Object[0]);
            }
        }
    }
    
    @Command(aliases = { "npc" }, usage = "owner [uuid|SERVER]", desc = "Set the owner of an NPC", modifiers = { "owner" }, min = 1, max = 2, permission = "citizens.npc.owner")
    public void owner(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final Owner ownerTrait = npc.getOrAddTrait(Owner.class);
        if (args.argsLength() == 1) {
            Messaging.sendTr(sender, "citizens.commands.npc.owner.owner", npc.getName(), ownerTrait.getOwnerId());
            return;
        }
        UUID uuid;
        if (args.getString(1).equalsIgnoreCase("SERVER")) {
            uuid = null;
        }
        else {
            final OfflinePlayer p;
            if ((p = Bukkit.getOfflinePlayer(args.getString(1))).hasPlayedBefore() || p.isOnline()) {
                uuid = p.getUniqueId();
            }
            else {
                uuid = UUID.fromString(args.getString(1));
            }
        }
        if (ownerTrait.isOwnedBy(uuid)) {
            throw new CommandException("citizens.commands.npc.owner.already-owner", new Object[] { uuid, npc.getName() });
        }
        ownerTrait.setOwner(uuid);
        final boolean serverOwner = uuid == null;
        Messaging.sendTr(sender, serverOwner ? "citizens.commands.npc.owner.set-server" : "citizens.commands.npc.owner.set", npc.getName(), uuid);
    }
    
    @Command(aliases = { "npc" }, usage = "packet --enabled [true|false]", desc = "Controls packet NPC settings", modifiers = { "packet" }, min = 1, max = 1, permission = "citizens.npc.packet")
    @Requirements(selected = true, ownership = true)
    public void packet(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "enabled" }) Boolean explicit) throws CommandException {
        if (explicit == null) {
            explicit = !npc.hasTrait(PacketNPC.class);
        }
        if (explicit) {
            npc.getOrAddTrait(PacketNPC.class);
            Messaging.sendTr(sender, "citizens.commands.npc.packet.enabled", npc.getName());
        }
        else {
            npc.removeTrait(PacketNPC.class);
            Messaging.sendTr(sender, "citizens.commands.npc.packet.disabled", npc.getName());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "painting (--art art)", desc = "Set painting modifiers", modifiers = { "painting" }, min = 1, max = 1, permission = "citizens.npc.painting")
    @Requirements(selected = true, ownership = true, types = { EntityType.PAINTING })
    public void painting(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "art" }) final Art art) throws CommandException {
        final PaintingTrait trait = npc.getOrAddTrait(PaintingTrait.class);
        if (art != null) {
            trait.setArt(art);
            Messaging.sendTr(sender, "citizens.commands.npc.painting.art-set", npc.getName(), Util.prettyEnum((Enum<?>)art));
            return;
        }
        throw new CommandUsageException();
    }
    
    @Command(aliases = { "npc" }, usage = "passive (--set [true|false])", desc = "Sets whether an NPC damages other entities or not", modifiers = { "passive" }, min = 1, max = 1, permission = "citizens.npc.passive")
    public void passive(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "set" }) final Boolean set) throws CommandException {
        final boolean passive = (set != null) ? set : (!npc.data().get(NPC.Metadata.DAMAGE_OTHERS, true));
        npc.data().setPersistent(NPC.Metadata.DAMAGE_OTHERS, passive);
        Messaging.sendTr(sender, passive ? "citizens.commands.npc.passive.set" : "citizens.commands.npc.passive.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "pathopt --avoid-water|aw [true|false] --stationary-ticks [ticks] --attack-range [range] --distance-margin [margin] --path-distance-margin [margin] --use-new-finder [true|false] --falling-distance [distance]", desc = "Sets an NPC's pathfinding options", modifiers = { "pathopt", "po", "patho" }, min = 1, max = 1, permission = "citizens.npc.pathfindingoptions")
    public void pathfindingOptions(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "avoid-water" }) final Boolean avoidwater, @Flag({ "open-doors" }) final Boolean opendoors, @Flag({ "stationary-ticks" }) final Integer stationaryTicks, @Flag({ "distance-margin" }) final Double distanceMargin, @Flag({ "path-distance-margin" }) final Double pathDistanceMargin, @Flag({ "attack-range" }) final Double attackRange, @Flag({ "use-new-finder" }) final Boolean useNewFinder, @Flag({ "falling-distance" }) final Integer fallingDistance) throws CommandException {
        String output = "";
        if (avoidwater != null) {
            npc.getNavigator().getDefaultParameters().avoidWater(avoidwater);
            output += Messaging.tr(((boolean)avoidwater) ? "citizens.commands.npc.pathopt.avoid-water-set" : "citizens.commands.npc.pathopt.avoid-water-unset", npc.getName());
        }
        if (opendoors != null) {
            npc.data().setPersistent(NPC.Metadata.PATHFINDER_OPEN_DOORS, opendoors);
            output += Messaging.tr(((boolean)opendoors) ? "citizens.commands.npc.pathopt.open-doors-set" : "citizens.commands.npc.pathopt.avoid-water-set", npc.getName());
        }
        if (stationaryTicks != null) {
            if (stationaryTicks < 0) {
                throw new CommandUsageException();
            }
            npc.getNavigator().getDefaultParameters().stationaryTicks(stationaryTicks);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.stationary-ticks-set", npc.getName(), stationaryTicks);
        }
        if (distanceMargin != null) {
            if (distanceMargin < 0.0) {
                throw new CommandUsageException();
            }
            npc.getNavigator().getDefaultParameters().distanceMargin(distanceMargin);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.distance-margin-set", npc.getName(), distanceMargin);
        }
        if (pathDistanceMargin != null) {
            if (pathDistanceMargin < 0.0) {
                throw new CommandUsageException();
            }
            npc.getNavigator().getDefaultParameters().pathDistanceMargin(pathDistanceMargin);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.path-distance-margin-set", npc.getName(), pathDistanceMargin);
        }
        if (attackRange != null) {
            if (attackRange < 0.0) {
                throw new CommandUsageException();
            }
            npc.getNavigator().getDefaultParameters().attackRange(attackRange);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.attack-range-set", npc.getName(), attackRange);
        }
        if (useNewFinder != null) {
            npc.getNavigator().getDefaultParameters().useNewPathfinder(useNewFinder);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.use-new-finder", npc.getName(), useNewFinder);
        }
        if (fallingDistance != null) {
            npc.data().set(NPC.Metadata.PATHFINDER_FALL_DISTANCE, fallingDistance);
            output = output + " " + Messaging.tr("citizens.commands.npc.pathopt.falling-distance-set", npc.getName(), fallingDistance);
        }
        if (output.isEmpty()) {
            throw new CommandUsageException();
        }
        Messaging.send(sender, output.trim());
    }
    
    @Command(aliases = { "npc" }, usage = "pathrange [range]", desc = "Sets an NPC's pathfinding range", modifiers = { "pathrange", "pathfindingrange", "prange" }, min = 2, max = 2, permission = "citizens.npc.pathfindingrange")
    public void pathfindingRange(final CommandContext args, final CommandSender sender, final NPC npc) {
        final double range = Math.max(1.0, args.getDouble(1));
        npc.getNavigator().getDefaultParameters().range((float)range);
        Messaging.sendTr(sender, "citizens.commands.npc.pathfindingrange.set", range);
    }
    
    @Command(aliases = { "npc" }, usage = "pathto me | here | cursor | [x] [y] [z]", desc = "Starts pathfinding to a certain location", modifiers = { "pathto" }, min = 2, max = 4, permission = "citizens.npc.pathto")
    public void pathto(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(value = 1, completions = { "me", "here", "cursor" }) final String option) throws CommandException {
        Location loc = npc.getStoredLocation();
        if (args.argsLength() == 2) {
            if (option.equalsIgnoreCase("me") || option.equalsIgnoreCase("here")) {
                loc = args.getSenderLocation();
            }
            else {
                if (!option.equalsIgnoreCase("cursor")) {
                    throw new CommandUsageException();
                }
                loc = ((Player)sender).getTargetBlockExact(32).getLocation();
            }
        }
        else {
            loc.setX(args.getDouble(1));
            loc.setY(args.getDouble(2));
            loc.setZ(args.getDouble(3));
        }
        npc.getNavigator().setTarget(loc);
    }
    
    @Command(aliases = { "npc" }, usage = "pausepathfinding --onrightclick [true|false] --when-player-within [range in blocks] --pauseticks [ticks]", desc = "Sets pathfinding pause", modifiers = { "pausepathfinding" }, min = 1, max = 1, permission = "citizens.npc.pausepathfinding")
    public void pausepathfinding(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "onrightclick" }) final Boolean rightclick, @Flag({ "when-player-within" }) final Double playerRange, @Flag({ "pauseticks" }) final Integer ticks) throws CommandException {
        final PausePathfindingTrait trait = npc.getOrAddTrait(PausePathfindingTrait.class);
        if (playerRange != null) {
            if (playerRange <= 0.0) {
                throw new CommandException("Invalid range");
            }
            trait.setPlayerRangeBlocks(playerRange);
            Messaging.sendTr(sender, "citizens.commands.npc.pausepathfinding.pause-range-set", npc.getName(), playerRange);
        }
        if (rightclick != null) {
            trait.setRightClick(rightclick);
            Messaging.sendTr(sender, ((boolean)rightclick) ? "citizens.commands.npc.pausepathfinding.rightclick-set" : "citizens.commands.npc.pausepathfinding.rightclick-set", npc.getName());
        }
        if (ticks != null) {
            trait.setPauseTicks(ticks);
            Messaging.sendTr(sender, "citizens.commands.npc.pausepathfinding.pause-ticks-set", npc.getName(), ticks);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "pickupitems (--set [true|false])", desc = "Allow NPC to pick up items", modifiers = { "pickupitems" }, min = 1, max = 1, permission = "citizens.npc.pickupitems")
    public void pickupitems(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "set" }) final Boolean set) throws CommandException {
        final boolean pickup = (set == null) ? (!npc.data().get(NPC.Metadata.PICKUP_ITEMS, !npc.isProtected())) : ((boolean)set);
        npc.data().setPersistent(NPC.Metadata.PICKUP_ITEMS, pickup);
        Messaging.sendTr(sender, pickup ? "citizens.commands.npc.pickupitems.set" : "citizens.commands.npc.pickupitems.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "panimate [animation]", desc = "Plays a player animation", modifiers = { "panimate" }, min = 2, max = 2, permission = "citizens.npc.panimate")
    @Requirements(selected = true, ownership = true, types = { EntityType.PLAYER })
    public void playerAnimate(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final PlayerAnimation animation) throws CommandException {
        if (animation == null) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.panimate.unknown-animation", Util.listValuesPretty(PlayerAnimation.values()));
            return;
        }
        animation.play((Player)npc.getEntity(), 64);
    }
    
    @Command(aliases = { "npc" }, usage = "playerfilter -a(llowlist) -e(mpty) -d(enylist) --add [uuid] --remove [uuid] --addgroup [group] --removegroup [group] -c(lear)", desc = "Sets the NPC filter", modifiers = { "playerfilter" }, min = 1, max = 1, flags = "adce", permission = "citizens.npc.playerfilter")
    public void playerfilter(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "add" }) final UUID add, @Flag({ "remove" }) final UUID remove, @Flag({ "removegroup" }) final String removegroup, @Flag({ "addgroup" }) final String addgroup) {
        final PlayerFilter trait = npc.getOrAddTrait(PlayerFilter.class);
        if (add != null) {
            trait.addPlayer(add);
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.added", add, npc.getName());
        }
        if (remove != null) {
            trait.removePlayer(remove);
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.removed", remove, npc.getName());
        }
        if (addgroup != null) {
            trait.addGroup(addgroup);
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.group-added", addgroup, npc.getName());
        }
        if (removegroup != null) {
            trait.removeGroup(removegroup);
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.group-removed", removegroup, npc.getName());
        }
        if (args.hasFlag('e')) {
            trait.setPlayers(Collections.emptySet());
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.emptied", npc.getName());
        }
        if (args.hasFlag('a')) {
            trait.setAllowlist();
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.allowlist-set", npc.getName());
        }
        if (args.hasFlag('d')) {
            trait.setDenylist();
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.denylist-set", npc.getName());
        }
        if (args.hasFlag('c')) {
            trait.clear();
            Messaging.sendTr(sender, "citizens.commands.npc.playerfilter.cleared", npc.getName());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "playerlist (-a(dd),r(emove))", desc = "Sets whether the NPC is put in the playerlist", modifiers = { "playerlist" }, min = 1, max = 1, flags = "ar", permission = "citizens.npc.playerlist")
    @Requirements(selected = true, ownership = true, types = { EntityType.PLAYER })
    public void playerlist(final CommandContext args, final CommandSender sender, final NPC npc) {
        boolean remove = !npc.data().get(NPC.Metadata.REMOVE_FROM_PLAYERLIST, Settings.Setting.REMOVE_PLAYERS_FROM_PLAYER_LIST.asBoolean());
        if (args.hasFlag('a')) {
            remove = false;
        }
        else if (args.hasFlag('r')) {
            remove = true;
        }
        npc.data().setPersistent(NPC.Metadata.REMOVE_FROM_PLAYERLIST, remove);
        if (npc.isSpawned()) {
            npc.despawn(DespawnReason.PENDING_RESPAWN);
            npc.spawn(npc.getOrAddTrait(CurrentLocation.class).getLocation(), SpawnReason.RESPAWN);
            NMS.addOrRemoveFromPlayerList(npc.getEntity(), remove);
        }
        Messaging.sendTr(sender, remove ? "citizens.commands.npc.playerlist.removed" : "citizens.commands.npc.playerlist.added", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "pose (--save [name] (-d) | --mirror [name] (-d) | --assume [name] | --remove [name] | --default [name]) (--yaw yaw) (--pitch pitch) (-a)", desc = "Manage NPC poses", flags = "ad", modifiers = { "pose" }, min = 1, max = 2, permission = "citizens.npc.pose")
    public void pose(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "save" }) final String save, @Flag({ "mirror" }) final String mirror, @Flag({ "assume" }) final String assume, @Flag({ "remove" }) final String remove, @Flag({ "default" }) final String defaultPose, @Flag({ "yaw" }) final Float yaw, @Flag({ "pitch" }) final Float pitch) throws CommandException {
        final Poses trait = npc.getOrAddTrait(Poses.class);
        if (save != null) {
            if (save.isEmpty()) {
                throw new CommandException("citizens.commands.npc.pose.invalid-name");
            }
            final Location loc = npc.getStoredLocation();
            if (yaw != null) {
                loc.setYaw((float)yaw);
            }
            if (pitch != null) {
                loc.setPitch((float)pitch);
            }
            if (!trait.addPose(save, loc, args.hasFlag('d'))) {
                throw new CommandException("citizens.commands.npc.pose.already-exists", new Object[] { save });
            }
            Messaging.sendTr(sender, "citizens.commands.npc.pose.added", new Object[0]);
        }
        else if (mirror != null) {
            if (mirror.isEmpty()) {
                throw new CommandException("citizens.commands.npc.pose.invalid-name");
            }
            if (args.getSenderLocation() == null) {
                throw new ServerCommandException();
            }
            if (!trait.addPose(mirror, args.getSenderLocation(), args.hasFlag('d'))) {
                throw new CommandException("citizens.commands.npc.pose.already-exists", new Object[] { mirror });
            }
            Messaging.sendTr(sender, "citizens.commands.npc.pose.added", new Object[0]);
        }
        else if (defaultPose != null) {
            if (!trait.hasPose(defaultPose)) {
                throw new CommandException("citizens.commands.npc.pose.missing", new Object[] { defaultPose });
            }
            trait.setDefaultPose(defaultPose);
            Messaging.sendTr(sender, "citizens.commands.npc.pose.default-pose-set", defaultPose);
        }
        else if (assume != null) {
            if (assume.isEmpty()) {
                throw new CommandException("citizens.commands.npc.pose.invalid-name");
            }
            if (!trait.hasPose(assume)) {
                throw new CommandException("citizens.commands.npc.pose.missing", new Object[] { assume });
            }
            trait.assumePose(assume);
        }
        else if (remove != null) {
            if (remove.isEmpty()) {
                throw new CommandException("citizens.commands.npc.pose.invalid-name");
            }
            if (!trait.removePose(remove)) {
                throw new CommandException("citizens.commands.npc.pose.missing", new Object[] { remove });
            }
            Messaging.sendTr(sender, "citizens.commands.npc.pose.removed", new Object[0]);
        }
        else if (!args.hasFlag('a')) {
            trait.describe(sender, args.getInteger(1, 1));
        }
        if (args.hasFlag('a')) {
            if (args.getSenderLocation() == null) {
                throw new ServerCommandException();
            }
            trait.assumePose(args.getSenderLocation());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "power", desc = "Toggle a creeper NPC as powered", modifiers = { "power" }, min = 1, max = 1, permission = "citizens.npc.power")
    @Requirements(selected = true, ownership = true, types = { EntityType.CREEPER })
    public void power(final CommandContext args, final CommandSender sender, final NPC npc) {
        Messaging.sendTr(sender, npc.getOrAddTrait(Powered.class).toggle() ? "citizens.commands.npc.powered.set" : "citizens.commands.npc.powered.stopped", new Object[0]);
    }
    
    @Command(aliases = { "npc" }, usage = "profession|prof [profession]", desc = "Set a NPC's profession", modifiers = { "profession", "prof" }, min = 2, max = 2, permission = "citizens.npc.profession")
    @Requirements(selected = true, ownership = true)
    public void profession(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Villager.Profession parsed) throws CommandException {
        final EntityType type = npc.getOrAddTrait(MobType.class).getType();
        if (type != EntityType.VILLAGER && !type.name().equals("ZOMBIE_VILLAGER")) {
            throw new RequirementMissingException(Messaging.tr("citizens.commands.requirements.disallowed-mobtype", type.name().toLowerCase().replace('_', ' ')));
        }
        if (parsed == null) {
            throw new CommandException("citizens.commands.npc.profession.invalid-profession", new Object[] { args.getString(1), Util.listValuesPretty((Enum<?>[])Villager.Profession.values()) });
        }
        npc.getOrAddTrait(VillagerProfession.class).setProfession(parsed);
        Messaging.sendTr(sender, "citizens.commands.npc.profession.set", npc.getName(), Util.prettyEnum((Enum<?>)parsed));
    }
    
    @Command(aliases = { "npc" }, usage = "rabbittype [type]", desc = "Set the Type of a Rabbit NPC", modifiers = { "rabbittype", "rbtype" }, min = 2, permission = "citizens.npc.rabbittype")
    @Requirements(selected = true, ownership = true, types = { EntityType.RABBIT })
    public void rabbitType(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Rabbit.Type type) throws CommandException {
        if (type == null) {
            throw new CommandException("citizens.commands.npc.rabbittype.invalid-type", new Object[] { Util.listValuesPretty((Enum<?>[])Rabbit.Type.values()) });
        }
        npc.getOrAddTrait(RabbitType.class).setType(type);
        Messaging.sendTr(sender, "citizens.commands.npc.rabbittype.type-set", npc.getName(), type.name());
    }
    
    @Command(aliases = { "npc" }, usage = "remove|rem (all|id|name| --owner [owner] | --eid [entity uuid] | --world [world])", desc = "Remove a NPC", modifiers = { "remove", "rem" }, min = 1, max = 2)
    @Requirements
    public void remove(final CommandContext args, final CommandSender sender, NPC npc, @Flag({ "owner" }) final String owner, @Flag({ "eid" }) final UUID eid, @Flag({ "world" }) final String world, @Arg(value = 1, completions = { "all" }) final String action) throws CommandException {
        if (owner != null) {
            final Player playerOwner = Bukkit.getPlayerExact(owner);
            for (final NPC rem : Lists.newArrayList((Iterable)CitizensAPI.getNPCRegistry())) {
                if (!rem.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                    continue;
                }
                if (playerOwner != null && rem.getOrAddTrait(Owner.class).isOwnedBy((CommandSender)playerOwner)) {
                    this.history.add(sender, new RemoveNPCHistoryItem(rem));
                    rem.destroy(sender);
                }
                else {
                    if (!rem.getOrAddTrait(Owner.class).isOwnedBy(owner)) {
                        continue;
                    }
                    this.history.add(sender, new RemoveNPCHistoryItem(rem));
                    rem.destroy(sender);
                }
            }
            Messaging.sendTr(sender, "citizens.commands.npc.remove.npcs-removed", new Object[0]);
            return;
        }
        if (world != null) {
            for (final NPC rem2 : Lists.newArrayList((Iterable)CitizensAPI.getNPCRegistry())) {
                final Location loc = rem2.getStoredLocation();
                if (loc != null && rem2.getOrAddTrait(Owner.class).isOwnedBy(sender) && loc.getWorld() != null && (loc.getWorld().getUID().toString().equals(world) || loc.getWorld().getName().equalsIgnoreCase(world))) {
                    this.history.add(sender, new RemoveNPCHistoryItem(rem2));
                    rem2.destroy(sender);
                }
            }
            Messaging.sendTr(sender, "citizens.commands.npc.remove.npcs-removed", new Object[0]);
            return;
        }
        if (eid != null) {
            final Entity entity = Bukkit.getServer().getEntity(eid);
            if (entity != null && (npc = CitizensAPI.getNPCRegistry().getNPC(entity)) != null && npc.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                this.history.add(sender, new RemoveNPCHistoryItem(npc));
                npc.destroy(sender);
                Messaging.sendTr(sender, "citizens.commands.npc.remove.removed", npc.getName(), npc.getId());
                return;
            }
            Messaging.sendErrorTr(sender, "citizens.notifications.npc-not-found", new Object[0]);
        }
        else if (args.argsLength() == 2) {
            if (!"all".equalsIgnoreCase(action)) {
                final NPCCommandSelector.Callback callback = npc1 -> {
                    if (npc1 == null) {
                        throw new CommandException("citizens.commands.requirements.must-have-selected");
                    }
                    else if (!(sender instanceof ConsoleCommandSender) && !npc1.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                        throw new CommandException("citizens.commands.requirements.must-be-owner");
                    }
                    else if (!sender.hasPermission("citizens.npc.remove") && !sender.hasPermission("citizens.admin")) {
                        throw new NoPermissionsException();
                    }
                    else {
                        this.history.add(sender, new RemoveNPCHistoryItem(npc1));
                        npc1.destroy(sender);
                        Messaging.sendTr(sender, "citizens.commands.npc.remove.removed", npc1.getName(), npc1.getId());
                        return;
                    }
                };
                NPCCommandSelector.startWithCallback(callback, CitizensAPI.getNPCRegistry(), sender, args, args.getString(1));
                return;
            }
            if (!sender.hasPermission("citizens.admin.remove.all") && !sender.hasPermission("citizens.admin")) {
                throw new NoPermissionsException();
            }
            for (final NPC rem2 : CitizensAPI.getNPCRegistry()) {
                this.history.add(sender, new RemoveNPCHistoryItem(rem2));
            }
            CitizensAPI.getNPCRegistry().deregisterAll();
            Messaging.sendTr(sender, "citizens.commands.npc.remove.removed-all", new Object[0]);
        }
        else {
            if (npc == null) {
                throw new CommandException("citizens.commands.requirements.must-have-selected");
            }
            if (!(sender instanceof ConsoleCommandSender) && !npc.getOrAddTrait(Owner.class).isOwnedBy(sender)) {
                throw new CommandException("citizens.commands.requirements.must-be-owner");
            }
            if (!sender.hasPermission("citizens.npc.remove") && !sender.hasPermission("citizens.admin")) {
                throw new NoPermissionsException();
            }
            this.history.add(sender, new RemoveNPCHistoryItem(npc));
            npc.destroy(sender);
            Messaging.sendTr(sender, "citizens.commands.npc.remove.removed", npc.getName(), npc.getId());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "rename [name]", desc = "Rename a NPC", modifiers = { "rename" }, min = 2, permission = "citizens.npc.rename")
    public void rename(final CommandContext args, final CommandSender sender, final NPC npc) {
        final String oldName = npc.getName();
        String newName = args.getJoinedStrings(1);
        final int nameLength = SpigotUtil.getMaxNameLength(npc.getOrAddTrait(MobType.class).getType());
        if (Placeholders.replace(Messaging.parseComponents(newName), sender, npc).length() > nameLength) {
            Messaging.sendErrorTr(sender, "citizens.commands.npc.create.npc-name-too-long", nameLength);
            newName = newName.substring(0, nameLength);
        }
        npc.setName(newName);
        Messaging.sendTr(sender, "citizens.commands.npc.rename.renamed", oldName, newName);
    }
    
    @Command(aliases = { "npc" }, usage = "respawn [delay]", desc = "Sets an NPC's respawn delay", modifiers = { "respawn" }, min = 1, max = 2, permission = "citizens.npc.respawn")
    public void respawn(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Duration delay) {
        if (delay != null) {
            npc.data().setPersistent(NPC.Metadata.RESPAWN_DELAY, Util.toTicks(delay));
            Messaging.sendTr(sender, "citizens.commands.npc.respawn.delay-set", Util.toTicks(delay));
        }
        else {
            Messaging.sendTr(sender, "citizens.commands.npc.respawn.describe", npc.data().get(NPC.Metadata.RESPAWN_DELAY, -1));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "rotate (--body [yaw]) (--head [yaw]) (--pitch [pitch]) (-s(mooth))", desc = "Rotate NPC", flags = "s", modifiers = { "rotate" }, min = 1, max = 1, permission = "citizens.npc.rotate")
    public void rotate(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "body" }) Float yaw, @Flag({ "head" }) final Float head, @Flag({ "pitch" }) Float pitch) {
        if (args.hasFlag('s')) {
            if (pitch == null) {
                pitch = npc.getStoredLocation().getPitch();
            }
            if (yaw == null) {
                if (head != null) {
                    yaw = head;
                }
                else {
                    yaw = NMS.getHeadYaw(npc.getEntity());
                }
            }
            npc.getOrAddTrait(RotationTrait.class).getPhysicalSession().rotateToHave(yaw, pitch);
            return;
        }
        if (yaw != null) {
            NMS.setBodyYaw(npc.getEntity(), yaw);
            if (npc.getEntity().getType() == EntityType.PLAYER) {
                NMS.sendPositionUpdate(npc.getEntity(), true, yaw, npc.getStoredLocation().getPitch(), null);
                PlayerAnimation.ARM_SWING.play((Player)npc.getEntity());
            }
        }
        if (pitch != null) {
            NMS.setPitch(npc.getEntity(), pitch);
        }
        if (head != null) {
            NMS.setHeadYaw(npc.getEntity(), head);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "scoreboard --addtag [tags] --removetag [tags]", desc = "Controls an NPC's scoreboard", modifiers = { "scoreboard" }, min = 1, max = 1, permission = "citizens.npc.scoreboard")
    public void scoreboard(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "addtag" }) final String addTag, @Flag({ "removetag" }) final String removeTag) {
        final ScoreboardTrait trait = npc.getOrAddTrait(ScoreboardTrait.class);
        String output = "";
        if (addTag != null) {
            for (final String tag : addTag.split(",")) {
                trait.addTag(tag);
            }
            output = output + " " + Messaging.tr("citizens.commands.npc.scoreboard.added-tags", addTag);
        }
        if (removeTag != null) {
            for (final String tag : removeTag.split(",")) {
                trait.removeTag(tag);
            }
            output = output + " " + Messaging.tr("citizens.commands.npc.scoreboard.removed-tags", removeTag);
        }
        if (!output.isEmpty()) {
            Messaging.send(sender, output.trim());
        }
    }
    
    @Command(aliases = { "npc" }, usage = "script --add [files] --remove [files]", desc = "Controls an NPC's scripts", modifiers = { "script" }, min = 1, max = 1, permission = "citizens.npc.script")
    public void script(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "add" }) final String add, @Flag({ "remove" }) final String remove) {
        final ScriptTrait trait = npc.getOrAddTrait(ScriptTrait.class);
        if (add != null) {
            final List<String> files = new ArrayList<String>();
            for (final String file : add.split(",")) {
                if (!trait.validateFile(file)) {
                    Messaging.sendErrorTr(sender, "citizens.commands.npc.script.invalid-file", file);
                    return;
                }
                files.add(file);
            }
            trait.addScripts(files);
        }
        if (remove != null) {
            trait.removeScripts(Arrays.asList(remove.split(",")));
        }
        Messaging.sendTr(sender, "citizens.commands.npc.script.current-scripts", npc.getName(), Joiner.on("]],[[ ").join((Iterable)trait.getScripts()));
    }
    
    @Command(aliases = { "npc" }, usage = "select|sel [id|name] (--range range) (--registry [name])", desc = "Select a NPC with the given ID or name", modifiers = { "select", "sel" }, min = 1, max = 2, permission = "citizens.npc.select")
    @Requirements
    public void select(final CommandContext args, final CommandSender sender, final NPC npc, @Flag(value = { "range" }, defValue = "10") final double range, @Flag({ "registry" }) final String registryName) throws CommandException {
        final NPCCommandSelector.Callback callback = toSelect -> {
            if (toSelect == null) {
                throw new CommandException("citizens.notifications.npc-not-found");
            }
            else if (npc != null && toSelect.getId() == npc.getId()) {
                throw new CommandException("citizens.commands.npc.select.already-selected");
            }
            else {
                this.selector.select(sender, toSelect);
                Messaging.sendWithNPC(sender, Settings.Setting.SELECTION_MESSAGE.asString(), toSelect);
                return;
            }
        };
        final NPCRegistry registry = (registryName != null) ? CitizensAPI.getNamedNPCRegistry(registryName) : CitizensAPI.getNPCRegistry();
        if (registry == null) {
            throw new CommandException("citizens.commands.errors.unknown-registry", new Object[] { args.getFlag("registry") });
        }
        if (args.argsLength() <= 1) {
            if (args.getSenderLocation() == null) {
                throw new ServerCommandException();
            }
            final Location location = args.getSenderLocation();
            final List<NPC> search = location.getWorld().getNearbyEntities(location, range, range, range).stream().map(e -> registry.getNPC(e)).filter(e -> e != null).collect((Collector<? super Object, ?, List<NPC>>)Collectors.toList());
            Collections.sort(search, (o1, o2) -> Double.compare(o1.getEntity().getLocation().distanceSquared(location), o2.getEntity().getLocation().distanceSquared(location)));
            final Iterator<NPC> iterator = search.iterator();
            if (iterator.hasNext()) {
                NPC test = iterator.next();
                if (test.hasTrait(ClickRedirectTrait.class)) {
                    test = test.getTraitNullable(ClickRedirectTrait.class).getRedirectNPC();
                }
                callback.run(test);
            }
        }
        else {
            NPCCommandSelector.startWithCallback(callback, registry, sender, args, args.getString(1));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "sheep (--color [color]) (--sheared [sheared])", desc = "Sets sheep modifiers", modifiers = { "sheep" }, min = 1, max = 1, permission = "citizens.npc.sheep")
    @Requirements(selected = true, ownership = true, types = { EntityType.SHEEP })
    public void sheep(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "color" }) final DyeColor color, @Flag({ "sheared" }) final Boolean sheared) throws CommandException {
        final SheepTrait trait = npc.getOrAddTrait(SheepTrait.class);
        boolean hasArg = false;
        if (sheared != null) {
            trait.setSheared(sheared);
            hasArg = true;
        }
        if (args.hasValueFlag("color")) {
            if (color != null) {
                trait.setColor(color);
                Messaging.sendTr(sender, "citizens.commands.npc.sheep.color-set", color.toString().toLowerCase());
            }
            else {
                Messaging.sendErrorTr(sender, "citizens.commands.npc.sheep.invalid-color", Util.listValuesPretty((Enum<?>[])DyeColor.values()));
            }
            hasArg = true;
        }
        if (!hasArg) {
            throw new CommandException();
        }
    }
    
    @Command(aliases = { "npc" }, usage = "shop (edit|show|delete) (name)", desc = "NPC shop edit/show", modifiers = { "shop" }, min = 1, max = 3, permission = "citizens.npc.shop")
    @Requirements(selected = false, ownership = true)
    public void shop(final CommandContext args, final Player sender, final NPC npc, @Arg(value = 1, completions = { "edit", "show", "delete" }) final String action) throws CommandException {
        if (args.argsLength() == 1) {
            if (npc != null) {
                npc.getOrAddTrait(ShopTrait.class).getDefaultShop().display(sender);
            }
            return;
        }
        ShopTrait.NPCShop shop = (npc != null) ? npc.getOrAddTrait(ShopTrait.class).getDefaultShop() : null;
        if (args.argsLength() == 3) {
            shop = this.shops.getShop(args.getString(2).toLowerCase());
        }
        if (shop == null) {
            throw new CommandUsageException();
        }
        if (action.equalsIgnoreCase("delete")) {
            if (args.argsLength() != 3) {
                throw new CommandUsageException();
            }
            if (!shop.canEdit(npc, sender)) {
                throw new NoPermissionsException();
            }
            this.shops.deleteShop(shop);
        }
        else if (action.equalsIgnoreCase("edit")) {
            if (!shop.canEdit(npc, sender)) {
                throw new NoPermissionsException();
            }
            shop.displayEditor((npc == null) ? null : npc.getOrAddTrait(ShopTrait.class), sender);
        }
        else {
            if (!action.equalsIgnoreCase("show")) {
                throw new CommandUsageException();
            }
            shop.display(sender);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "skin (-c(lear) -l(atest)) [name] (or --url [url] --file [file] (-s(lim)) or -t [uuid/name] [data] [signature])", desc = "Sets an NPC's skin name. Use -l to set the skin to always update to the latest", modifiers = { "skin" }, min = 1, max = 4, flags = "ctls", permission = "citizens.npc.skin")
    @Requirements(types = { EntityType.PLAYER }, selected = true, ownership = true)
    public void skin(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "url" }) final String url, @Flag({ "file" }) final String file) throws CommandException {
        String skinName = npc.getName();
        final SkinTrait trait = npc.getOrAddTrait(SkinTrait.class);
        if (args.hasFlag('c')) {
            trait.clearTexture();
        }
        else {
            if (url != null || file != null) {
                Messaging.sendTr(sender, "citizens.commands.npc.skin.fetching", file);
                Bukkit.getScheduler().runTaskAsynchronously(CitizensAPI.getPlugin(), () -> {
                    try {
                        final JSONObject data = null;
                        JSONObject data2;
                        if (file != null) {
                            final File skinsFolder = new File(CitizensAPI.getDataFolder(), "skins");
                            final File skin = new File(skinsFolder, file);
                            if (!skin.exists() || !skin.isFile() || skin.isHidden() || !skin.getParentFile().equals(skinsFolder)) {
                                Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), () -> Messaging.sendErrorTr(sender, "citizens.commands.npc.skin.invalid-file", file));
                                return;
                            }
                            else {
                                data2 = MojangSkinGenerator.generateFromPNG(Files.readAllBytes(skin.toPath()), args.hasFlag('s'));
                            }
                        }
                        else {
                            data2 = MojangSkinGenerator.generateFromURL(url, args.hasFlag('s'));
                        }
                        final String uuid = (String)data2.get((Object)"uuid");
                        final JSONObject texture = (JSONObject)data2.get((Object)"texture");
                        final String textureEncoded = (String)texture.get((Object)"value");
                        final String signature = (String)texture.get((Object)"signature");
                        Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), () -> {
                            try {
                                trait.setSkinPersistent(uuid, signature, textureEncoded);
                                Messaging.sendTr(sender, "citizens.commands.npc.skin.skin-url-set", npc.getName(), (url == null) ? file : url);
                            }
                            catch (final IllegalArgumentException e) {
                                Messaging.sendErrorTr(sender, "citizens.commands.npc.skin.error-setting-url", (url == null) ? file : url);
                            }
                        });
                    }
                    catch (final Throwable t) {
                        if (Messaging.isDebugging()) {
                            t.printStackTrace();
                        }
                        Bukkit.getScheduler().runTask(CitizensAPI.getPlugin(), () -> Messaging.sendErrorTr(sender, "citizens.commands.npc.skin.error-setting-url", (url == null) ? file : url));
                    }
                });
                return;
            }
            if (args.hasFlag('t')) {
                if (args.argsLength() != 4) {
                    throw new CommandException("citizens.commands.npc.skin.missing-skin");
                }
                trait.setSkinPersistent(args.getString(1), args.getString(3), args.getString(2));
                Messaging.sendTr(sender, "citizens.commands.npc.skin.set", npc.getName(), args.getString(1));
                return;
            }
            else {
                if (args.argsLength() != 2) {
                    throw new CommandException("citizens.commands.npc.skin.missing-skin");
                }
                if (args.hasFlag('l')) {
                    trait.setShouldUpdateSkins(true);
                }
                skinName = args.getString(1);
            }
        }
        Messaging.sendTr(sender, "citizens.commands.npc.skin.set", npc.getName(), skinName);
        trait.setSkinName(skinName, true);
    }
    
    @Command(aliases = { "npc" }, usage = "skinlayers (--cape [true|false]) (--hat [true|false]) (--jacket [true|false]) (--sleeves [true|false]) (--pants [true|false])", desc = "Sets an NPC's skin layers visibility.", modifiers = { "skinlayers" }, min = 1, max = 5, permission = "citizens.npc.skinlayers")
    @Requirements(types = { EntityType.PLAYER }, selected = true, ownership = true)
    public void skinLayers(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "cape" }) final Boolean cape, @Flag({ "hat" }) final Boolean hat, @Flag({ "jacket" }) final Boolean jacket, @Flag({ "sleeves" }) final Boolean sleeves, @Flag({ "pants" }) final Boolean pants) throws CommandException {
        final SkinLayers trait = npc.getOrAddTrait(SkinLayers.class);
        if (cape != null) {
            trait.setVisible(SkinLayers.Layer.CAPE, cape);
        }
        if (hat != null) {
            trait.setVisible(SkinLayers.Layer.HAT, hat);
        }
        if (jacket != null) {
            trait.setVisible(SkinLayers.Layer.JACKET, jacket);
        }
        if (sleeves != null) {
            trait.setVisible(SkinLayers.Layer.LEFT_SLEEVE, sleeves);
            trait.setVisible(SkinLayers.Layer.RIGHT_SLEEVE, sleeves);
        }
        if (pants != null) {
            trait.setVisible(SkinLayers.Layer.LEFT_PANTS, pants);
            trait.setVisible(SkinLayers.Layer.RIGHT_PANTS, pants);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.skin.layers-set", npc.getName(), trait.isVisible(SkinLayers.Layer.CAPE), trait.isVisible(SkinLayers.Layer.HAT), trait.isVisible(SkinLayers.Layer.JACKET), trait.isVisible(SkinLayers.Layer.LEFT_SLEEVE) || trait.isVisible(SkinLayers.Layer.RIGHT_SLEEVE), trait.isVisible(SkinLayers.Layer.LEFT_PANTS) || trait.isVisible(SkinLayers.Layer.RIGHT_PANTS));
    }
    
    @Command(aliases = { "npc" }, usage = "size [size]", desc = "Sets the NPC's size", modifiers = { "size" }, min = 1, max = 2, permission = "citizens.npc.size")
    @Requirements(selected = true, ownership = true, types = { EntityType.MAGMA_CUBE, EntityType.SLIME })
    public void slimeSize(final CommandContext args, final CommandSender sender, final NPC npc) {
        final SlimeSize trait = npc.getOrAddTrait(SlimeSize.class);
        if (args.argsLength() <= 1) {
            trait.describe(sender);
            return;
        }
        final int size = Math.max(-2, args.getInteger(1));
        trait.setSize(size);
        Messaging.sendTr(sender, "citizens.commands.npc.size.set", npc.getName(), size);
    }
    
    @Command(aliases = { "npc" }, usage = "sound (--death [death sound|d]) (--ambient [ambient sound|d]) (--hurt [hurt sound|d]) (-n(one)/-s(ilent)) (-d(efault))", desc = "Sets an NPC's played sounds", modifiers = { "sound" }, flags = "dns", min = 1, max = 1, permission = "citizens.npc.sound")
    @Requirements(selected = true, ownership = true, livingEntity = true)
    public void sound(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "death" }) final String death, @Flag({ "ambient" }) final String ambient, @Flag({ "hurt" }) final String hurt) throws CommandException {
        String ambientSound = npc.data().get(NPC.Metadata.AMBIENT_SOUND);
        String deathSound = npc.data().get(NPC.Metadata.DEATH_SOUND);
        String hurtSound = npc.data().get(NPC.Metadata.HURT_SOUND);
        if (args.getValueFlags().size() == 0 && args.getFlags().size() == 0) {
            Messaging.sendTr(sender, "citizens.commands.npc.sound.info", npc.getName(), ambientSound, hurtSound, deathSound);
            return;
        }
        if (args.hasFlag('n')) {
            deathSound = (ambientSound = (hurtSound = ""));
            npc.data().setPersistent(NPC.Metadata.SILENT, true);
        }
        if (args.hasFlag('s')) {
            npc.data().setPersistent(NPC.Metadata.SILENT, !npc.data().get(NPC.Metadata.SILENT, false));
        }
        if (args.hasFlag('d')) {
            deathSound = (ambientSound = (hurtSound = null));
            npc.data().setPersistent(NPC.Metadata.SILENT, false);
        }
        else {
            if (death != null) {
                deathSound = (death.equals("d") ? null : NMS.getSound(death));
            }
            if (ambient != null) {
                ambientSound = (ambient.equals("d") ? null : NMS.getSound(ambient));
            }
            if (hurt != null) {
                hurtSound = (hurt.equals("d") ? null : NMS.getSound(hurt));
            }
        }
        if (deathSound == null) {
            npc.data().remove(NPC.Metadata.DEATH_SOUND);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.DEATH_SOUND, deathSound);
        }
        if (hurtSound == null) {
            npc.data().remove(NPC.Metadata.HURT_SOUND);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.HURT_SOUND, hurtSound);
        }
        if (ambientSound == null) {
            npc.data().remove(NPC.Metadata.AMBIENT_SOUND);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.AMBIENT_SOUND, ambientSound);
        }
        if (ambientSound != null && ambientSound.isEmpty()) {
            ambientSound = "none";
        }
        if (hurtSound != null && hurtSound.isEmpty()) {
            hurtSound = "none";
        }
        if (deathSound != null && deathSound.isEmpty()) {
            deathSound = "none";
        }
        if ((!Strings.isNullOrEmpty(ambientSound) && !ambientSound.equals("none")) || (!Strings.isNullOrEmpty(deathSound) && !deathSound.equals("none")) || (!Strings.isNullOrEmpty(hurtSound) && !hurtSound.equals("none"))) {
            npc.data().setPersistent(NPC.Metadata.SILENT, false);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.sound.set", npc.getName(), ambientSound, hurtSound, deathSound);
    }
    
    @Command(aliases = { "npc" }, usage = "spawn (id|name) -l(oad chunks)", desc = "Spawn an existing NPC", modifiers = { "spawn" }, min = 1, max = 2, flags = "l", permission = "citizens.npc.spawn")
    @Requirements(ownership = true)
    public void spawn(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final NPCCommandSelector.Callback callback = respawn -> {
            if (respawn == null) {
                if (args.argsLength() > 1) {
                    new CommandException("citizens.commands.npc.spawn.missing-npc-id", new Object[] { args.getString(1) });
                    throw;
                }
                else {
                    throw new CommandException("citizens.commands.requirements.must-have-selected");
                }
            }
            else if (respawn.isSpawned()) {
                new CommandException("citizens.commands.npc.spawn.already-spawned", new Object[] { respawn.getName() });
                throw;
            }
            else {
                Location location = respawn.getOrAddTrait(CurrentLocation.class).getLocation();
                if (location == null || args.hasValueFlag("location")) {
                    if (args.getSenderLocation() == null) {
                        throw new CommandException("citizens.commands.npc.spawn.no-location");
                    }
                    else {
                        location = args.getSenderLocation();
                    }
                }
                if (args.hasFlag('l') && !Util.isLoaded(location)) {
                    location.getChunk().load();
                }
                if (respawn.spawn(location, SpawnReason.COMMAND)) {
                    this.selector.select(sender, respawn);
                    Messaging.sendTr(sender, "citizens.commands.npc.spawn.spawned", respawn.getName());
                }
                return;
            }
        };
        if (args.argsLength() > 1) {
            NPCCommandSelector.startWithCallback(callback, CitizensAPI.getNPCRegistry(), sender, args, args.getString(1));
        }
        else {
            callback.run(npc);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "speak [message] --target [npcid|player name] --range (range to look for entities to speak to in blocks)", desc = "Says a message from the NPC", modifiers = { "speak" }, min = 2, permission = "citizens.npc.speak")
    public void speak(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "type" }) final String type, @Flag({ "target" }) final String target, @Flag({ "range" }) final Float range) throws CommandException {
        final String message = args.getJoinedStrings(1);
        final SpeechContext context = new SpeechContext(message);
        if (target != null) {
            if (target.matches("\\d+")) {
                final NPC targetNPC = CitizensAPI.getNPCRegistry().getById(Integer.valueOf(args.getFlag("target")));
                if (targetNPC != null) {
                    context.addRecipient(targetNPC.getEntity());
                }
            }
            else {
                final Player player = Bukkit.getPlayerExact(target);
                if (player != null) {
                    context.addRecipient((LivingEntity)player);
                }
            }
        }
        if (range != null) {
            npc.getEntity().getNearbyEntities((double)range, (double)range, (double)range).forEach(e -> {
                if (!CitizensAPI.getNPCRegistry().isNPC(e)) {
                    context.addRecipient(e);
                }
                return;
            });
        }
        npc.getDefaultSpeechController().speak(context);
    }
    
    @Command(aliases = { "npc" }, usage = "speed [speed]", desc = "Sets the movement speed of an NPC as a percentage", modifiers = { "speed" }, min = 2, max = 2, permission = "citizens.npc.speed")
    public void speed(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final float newSpeed = (float)Math.abs(args.getDouble(1));
        npc.getNavigator().getDefaultParameters().speedModifier(newSpeed);
        Messaging.sendTr(sender, "citizens.commands.npc.speed.set", newSpeed);
    }
    
    @Command(aliases = { "npc" }, usage = "swim (--set [true|false])", desc = "Sets an NPC to swim or not", modifiers = { "swim" }, min = 1, max = 1, permission = "citizens.npc.swim")
    public void swim(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "set" }) final Boolean set) throws CommandException {
        final boolean swim = (set != null) ? set : (!npc.data().get(NPC.Metadata.SWIMMING, true));
        npc.data().setPersistent(NPC.Metadata.SWIMMING, swim);
        Messaging.sendTr(sender, swim ? "citizens.commands.npc.swim.set" : "citizens.commands.npc.swim.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "target [name|UUID] (-a[ggressive]) (-c[ancel])", desc = "Target a given entity", modifiers = { "target" }, flags = "ac", min = 1, max = 2, permission = "citizens.npc.target")
    public void target(final CommandContext args, final Player sender, final NPC npc) {
        if (args.hasFlag('c')) {
            npc.getNavigator().cancelNavigation();
            return;
        }
        Entity toTarget = (Entity)((args.argsLength() < 2) ? sender : Bukkit.getPlayer(args.getString(1)));
        if (toTarget == null) {
            toTarget = Bukkit.getEntity(UUID.fromString(args.getString(1)));
        }
        if (toTarget != null) {
            npc.getNavigator().setTarget(toTarget, args.hasFlag('a'));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "targetable (-t(emporary))", desc = "Toggles an NPC's targetability", modifiers = { "targetable" }, min = 1, max = 1, flags = "t", permission = "citizens.npc.targetable")
    public void targetable(final CommandContext args, final CommandSender sender, final NPC npc) {
        final boolean targetable = !npc.data().get(NPC.Metadata.TARGETABLE, npc.isProtected());
        if (args.hasFlag('t')) {
            npc.data().set(NPC.Metadata.TARGETABLE, targetable);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.TARGETABLE, targetable);
        }
        Messaging.sendTr(sender, targetable ? "citizens.commands.npc.targetable.set" : "citizens.commands.npc.targetable.unset", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "tp (-e(xact))", desc = "Teleport in front of an NPC", modifiers = { "tp", "teleport" }, min = 1, max = 1, flags = "e", permission = "citizens.npc.tp")
    public void tp(final CommandContext args, final Player player, final NPC npc) {
        Location to = npc.getOrAddTrait(CurrentLocation.class).getLocation();
        if (to == null) {
            Messaging.sendError((CommandSender)player, "citizens.commands.npc.tp.location-not-found");
            return;
        }
        if (!args.hasFlag('e')) {
            to = to.clone().add(to.getDirection().setY(0));
            to.setDirection(to.getDirection().multiply(-1)).setPitch(0.0f);
        }
        player.teleport(to, PlayerTeleportEvent.TeleportCause.COMMAND);
        Messaging.sendTr((CommandSender)player, "citizens.commands.npc.tp.teleported", npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "tphere (cursor) -c(enter) -f(ront)", desc = "Teleport a NPC to your location", flags = "cf", modifiers = { "tphere", "tph", "move" }, min = 1, max = 2, permission = "citizens.npc.tphere")
    public void tphere(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        Location to = args.getSenderLocation();
        if (to == null) {
            throw new ServerCommandException();
        }
        if (args.argsLength() > 1 && args.getString(1).equalsIgnoreCase("cursor")) {
            if (!(sender instanceof Player)) {
                throw new ServerCommandException();
            }
            final Block target = ((Player)sender).getTargetBlock((Set)null, 64);
            if (target == null) {
                throw new CommandException("citizens.commands.npc.tphere.missing-cursor-block");
            }
            to = target.getRelative(BlockFace.UP).getLocation();
        }
        if (!sender.hasPermission("citizens.npc.tphere.multiworld") && npc.getStoredLocation().getWorld() != args.getSenderLocation().getWorld()) {
            throw new CommandException("citizens.commands.npc.tphere.multiworld-not-allowed");
        }
        if (args.hasFlag('c')) {
            to = to.getBlock().getLocation();
            to.setX(to.getX() + 0.5);
            to.setZ(to.getZ() + 0.5);
        }
        if (args.hasFlag('f')) {
            to = to.clone().add(to.getDirection().setY(0));
            to.setDirection(to.getDirection().multiply(-1)).setPitch(0.0f);
        }
        if (!npc.isSpawned()) {
            final NPCTeleportEvent event = new NPCTeleportEvent(npc, to);
            Bukkit.getPluginManager().callEvent((Event)event);
            if (event.isCancelled()) {
                return;
            }
            npc.spawn(to, SpawnReason.COMMAND);
        }
        else {
            npc.teleport(to, PlayerTeleportEvent.TeleportCause.COMMAND);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.tphere.teleported", npc.getName(), Util.prettyPrintLocation(args.getSenderLocation()));
    }
    
    @Command(aliases = { "npc" }, usage = "tpto [player name|npc id] [player name|npc id]", desc = "Teleport an NPC or player to another NPC or player", modifiers = { "tpto" }, min = 2, max = 3, permission = "citizens.npc.tpto")
    @Requirements
    public void tpto(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        Entity from = null;
        Entity to = null;
        boolean firstWasPlayer = false;
        if (npc != null) {
            from = npc.getEntity();
        }
        try {
            final int id = args.getInteger(1);
            final NPC fromNPC = CitizensAPI.getNPCRegistry().getById(id);
            if (fromNPC != null) {
                if (args.argsLength() == 2) {
                    to = fromNPC.getEntity();
                }
                else {
                    from = fromNPC.getEntity();
                }
            }
        }
        catch (final NumberFormatException e) {
            if (args.argsLength() == 2) {
                to = (Entity)Bukkit.getPlayerExact(args.getString(1));
            }
            else {
                from = (Entity)Bukkit.getPlayerExact(args.getString(1));
            }
            firstWasPlayer = true;
        }
        if (args.argsLength() == 3) {
            try {
                final int id = args.getInteger(2);
                final NPC toNPC = CitizensAPI.getNPCRegistry().getById(id);
                if (toNPC != null) {
                    to = toNPC.getEntity();
                }
            }
            catch (final NumberFormatException e) {
                if (!firstWasPlayer) {
                    to = (Entity)Bukkit.getPlayerExact(args.getString(2));
                }
            }
        }
        if (from == null) {
            throw new CommandException("citizens.commands.npc.tpto.from-not-found");
        }
        if (to == null) {
            throw new CommandException("citizens.commands.npc.tpto.to-not-found");
        }
        from.teleport(to);
        Messaging.sendTr(sender, "citizens.commands.npc.tpto.success", new Object[0]);
    }
    
    @Command(aliases = { "npc" }, usage = "trackingrange [range]", desc = "Sets the tracking range", modifiers = { "trackingrange" }, min = 1, max = 2, permission = "citizens.npc.trackingrange")
    public void trackingrange(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final Integer range) {
        if (range == null) {
            npc.data().remove(NPC.Metadata.TRACKING_RANGE);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.TRACKING_RANGE, range);
        }
        Messaging.sendTr(sender, "citizens.commands.npc.trackingdistance.set", range);
    }
    
    @Command(aliases = { "npc" }, usage = "type [type]", desc = "Sets an NPC's entity type", modifiers = { "type" }, min = 2, max = 2, permission = "citizens.npc.type")
    public void type(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(1) final EntityType type) throws CommandException {
        if (type == null) {
            throw new CommandException("citizens.commands.npc.type.invalid", new Object[] { args.getString(1) });
        }
        npc.setBukkitEntityType(type);
        Messaging.sendTr(sender, "citizens.commands.npc.type.set", npc.getName(), args.getString(1));
    }
    
    @Command(aliases = { "npc" }, usage = "undo (all)", desc = "Undoes the last action (currently only create/remove supported)", modifiers = { "undo" }, min = 1, max = 2, permission = "citizens.npc.undo")
    @Requirements
    public void undo(final CommandContext args, final CommandSender sender, final NPC npc, @Arg(value = 1, completions = { "all" }) final String action) throws CommandException {
        if ("all".equalsIgnoreCase(action)) {
            while (this.history.undo(sender)) {}
        }
        else if (this.history.undo(sender)) {
            Messaging.sendTr(sender, "citizens.commands.npc.undo.successful", new Object[0]);
        }
        else {
            Messaging.sendTr(sender, "citizens.commands.npc.undo.unsuccessful", new Object[0]);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "useitem (-o(ffhand))", desc = "Sets an NPC to  be using their held items", modifiers = { "useitem" }, min = 1, max = 1, flags = "o", permission = "citizens.npc.useitem")
    public void useitem(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final boolean offhand = args.hasFlag('o');
        if (offhand) {
            npc.data().setPersistent(NPC.Metadata.USING_OFFHAND_ITEM, !npc.data().get(NPC.Metadata.USING_OFFHAND_ITEM, false));
            Messaging.sendTr(sender, "citizens.commands.npc.useitem.offhand-item-toggled", Boolean.toString(npc.data().get(NPC.Metadata.USING_OFFHAND_ITEM)));
        }
        else {
            npc.data().setPersistent(NPC.Metadata.USING_HELD_ITEM, !npc.data().get(NPC.Metadata.USING_HELD_ITEM, false));
            Messaging.sendTr(sender, "citizens.commands.npc.useitem.held-item-toggled", Boolean.toString(npc.data().get(NPC.Metadata.USING_HELD_ITEM)));
        }
    }
    
    @Command(aliases = { "npc" }, usage = "vulnerable (-t(emporary))", desc = "Toggles an NPC's vulnerability", modifiers = { "vulnerable" }, min = 1, max = 1, flags = "t", permission = "citizens.npc.vulnerable")
    public void vulnerable(final CommandContext args, final CommandSender sender, final NPC npc) {
        final boolean vulnerable = !npc.isProtected();
        if (args.hasFlag('t')) {
            npc.data().set(NPC.Metadata.DEFAULT_PROTECTED, vulnerable);
        }
        else {
            npc.data().setPersistent(NPC.Metadata.DEFAULT_PROTECTED, vulnerable);
        }
        final String key = vulnerable ? "citizens.commands.npc.vulnerable.stopped" : "citizens.commands.npc.vulnerable.set";
        Messaging.sendTr(sender, key, npc.getName());
    }
    
    @Command(aliases = { "npc" }, usage = "wander", desc = "Sets the NPC to wander around", modifiers = { "wander" }, min = 1, max = 1, permission = "citizens.npc.wander")
    public void wander(final CommandContext args, final CommandSender sender, final NPC npc) throws CommandException {
        final Waypoints trait = npc.getOrAddTrait(Waypoints.class);
        trait.setWaypointProvider(trait.getCurrentProviderName().equals("wander") ? "linear" : "wander");
        Messaging.sendTr(sender, "citizens.waypoints.set-provider", trait.getCurrentProviderName());
    }
    
    @Command(aliases = { "npc" }, usage = "wither (--invulnerable [true|false]) (--arrow-shield [true|false])", desc = "Sets wither modifiers", modifiers = { "wither" }, min = 1, requiresFlags = true, max = 1, permission = "citizens.npc.wither")
    @Requirements(selected = true, ownership = true, types = { EntityType.WITHER })
    public void wither(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "invulnerable" }) final Boolean invulnerable, @Flag({ "arrow-shield" }) final Boolean arrows) throws CommandException {
        final WitherTrait trait = npc.getOrAddTrait(WitherTrait.class);
        if (invulnerable != null) {
            trait.setInvulnerable(invulnerable);
        }
        if (arrows != null) {
            trait.setBlocksArrows(arrows);
        }
    }
    
    @Command(aliases = { "npc" }, usage = "wolf (-s(itting) a(ngry) t(amed) i(nfo)) --collar [hex rgb color|name]", desc = "Sets wolf modifiers", modifiers = { "wolf" }, min = 1, max = 1, requiresFlags = true, flags = "sati", permission = "citizens.npc.wolf")
    @Requirements(selected = true, ownership = true, types = { EntityType.WOLF })
    public void wolf(final CommandContext args, final CommandSender sender, final NPC npc, @Flag({ "collar" }) final String collar) throws CommandException {
        final WolfModifiers trait = npc.getOrAddTrait(WolfModifiers.class);
        if (args.hasFlag('a')) {
            trait.setAngry(!trait.isAngry());
        }
        if (args.hasFlag('s')) {
            trait.setSitting(!trait.isSitting());
        }
        if (args.hasFlag('t')) {
            trait.setTamed(!trait.isTamed());
        }
        if (collar != null) {
            final String unparsed = collar;
            DyeColor color = null;
            try {
                color = DyeColor.valueOf(unparsed.toUpperCase().replace(' ', '_'));
            }
            catch (final IllegalArgumentException e) {
                try {
                    final int rgb = Integer.parseInt(unparsed.replace("#", ""), 16);
                    color = DyeColor.getByColor(Color.fromRGB(rgb));
                }
                catch (final NumberFormatException ex) {
                    throw new CommandException("citizens.commands.npc.wolf.unknown-collar-color", new Object[] { unparsed });
                }
            }
            if (color == null) {
                throw new CommandException("citizens.commands.npc.wolf.collar-color-unsupported", new Object[] { unparsed });
            }
            trait.setCollarColor(color);
        }
        Messaging.sendTr(sender, "citizens.commands.wolf.traits-updated", npc.getName(), trait.isAngry(), trait.isSitting(), trait.isTamed(), trait.getCollarColor().name());
    }
}
