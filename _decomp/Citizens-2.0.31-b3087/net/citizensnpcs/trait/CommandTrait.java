// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.apache.logging.log4j.core.lookup.StrSubstitutor;
import com.google.common.collect.Sets;
import net.citizensnpcs.api.persistence.Persister;
import java.util.concurrent.TimeUnit;
import java.time.Duration;
import com.google.common.base.Splitter;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import org.bukkit.event.inventory.InventoryClickEvent;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import net.citizensnpcs.api.gui.MenuContext;
import org.bukkit.inventory.Inventory;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.util.Translator;
import net.citizensnpcs.api.util.DataKey;
import org.bukkit.permissions.PermissionAttachment;
import net.citizensnpcs.api.CitizensAPI;
import java.util.EnumSet;
import java.util.Collections;
import com.google.common.collect.Iterables;
import org.bukkit.event.Event;
import net.citizensnpcs.api.event.NPCCommandDispatchEvent;
import net.citizensnpcs.Settings;
import net.citizensnpcs.api.util.Messaging;
import net.citizensnpcs.util.StringHelper;
import org.bukkit.command.CommandSender;
import java.util.Iterator;
import java.util.Collection;
import org.bukkit.Bukkit;
import com.google.common.io.BaseEncoding;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.trait.shop.ItemAction;
import net.citizensnpcs.trait.shop.ExperienceAction;
import java.util.function.Function;
import org.bukkit.entity.Entity;
import net.citizensnpcs.trait.shop.MoneyAction;
import net.citizensnpcs.trait.shop.NPCShopAction;
import org.bukkit.entity.Player;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.UUID;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.Set;
import net.citizensnpcs.api.persistence.DelegatePersistence;
import net.citizensnpcs.api.persistence.Persist;
import java.util.Map;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("commandtrait")
public class CommandTrait extends Trait
{
    @Persist(keyType = Integer.class)
    @DelegatePersistence(NPCCommandPersister.class)
    private final Map<Integer, NPCCommand> commands;
    @Persist
    private double cost;
    @Persist
    private final Map<CommandTraitError, String> customErrorMessages;
    private final Map<String, Set<CommandTraitError>> executionErrors;
    @Persist
    private ExecutionMode executionMode;
    @Persist
    private int experienceCost;
    @Persist(valueType = Long.class)
    private final Map<String, Long> globalCooldowns;
    @Persist
    private boolean hideErrorMessages;
    @Persist
    private final List<ItemStack> itemRequirements;
    @Persist
    private boolean persistSequence;
    @Persist(keyType = UUID.class, reify = true, value = "cooldowns")
    private final Map<UUID, PlayerNPCCommand> playerTracking;
    @Persist
    private final List<String> temporaryPermissions;
    
    public CommandTrait() {
        super("commandtrait");
        this.commands = Maps.newHashMap();
        this.cost = -1.0;
        this.customErrorMessages = Maps.newEnumMap((Class)CommandTraitError.class);
        this.executionErrors = Maps.newHashMap();
        this.executionMode = ExecutionMode.LINEAR;
        this.experienceCost = -1;
        this.globalCooldowns = Maps.newHashMap();
        this.itemRequirements = Lists.newArrayList();
        this.persistSequence = false;
        this.playerTracking = Maps.newHashMap();
        this.temporaryPermissions = Lists.newArrayList();
    }
    
    public int addCommand(final NPCCommandBuilder builder) {
        final int id = this.getNewId();
        this.commands.put(id, builder.build(id));
        return id;
    }
    
    private NPCShopAction.Transaction chargeCommandCosts(final Player player, final Hand hand) {
        NPCShopAction action = null;
        if (this.cost > 0.0) {
            action = new MoneyAction(this.cost);
            if (!action.take((Entity)player, 1).isPossible()) {
                this.sendErrorMessage(player, CommandTraitError.MISSING_MONEY, null, this.cost);
            }
        }
        if (this.experienceCost > 0) {
            action = new ExperienceAction(this.experienceCost);
            if (!action.take((Entity)player, 1).isPossible()) {
                this.sendErrorMessage(player, CommandTraitError.MISSING_EXPERIENCE, null, this.experienceCost);
            }
        }
        if (this.itemRequirements.size() > 0) {
            action = new ItemAction(this.itemRequirements);
            if (!action.take((Entity)player, 1).isPossible()) {
                final ItemStack stack = this.itemRequirements.get(0);
                this.sendErrorMessage(player, CommandTraitError.MISSING_ITEM, null, Util.prettyEnum((Enum<?>)stack.getType()), stack.getAmount());
            }
        }
        return (action == null) ? NPCShopAction.Transaction.success() : action.take((Entity)player, 1);
    }
    
    public void clearHistory(final CommandTraitError which, final String raw) {
        if (which == CommandTraitError.ON_GLOBAL_COOLDOWN && raw != null) {
            this.globalCooldowns.remove(BaseEncoding.base64().encode(raw.getBytes()));
            return;
        }
        Player who = null;
        if (raw != null) {
            who = Bukkit.getPlayerExact(raw);
            if (who == null) {
                who = Bukkit.getPlayer(UUID.fromString(raw));
            }
        }
        final Collection<PlayerNPCCommand> toClear = Lists.newArrayList();
        if (who != null) {
            toClear.add(this.playerTracking.get(who.getUniqueId()));
        }
        else {
            toClear.addAll(this.playerTracking.values());
        }
        switch (which) {
            case MAXIMUM_TIMES_USED: {
                for (final PlayerNPCCommand tracked : toClear) {
                    tracked.nUsed.clear();
                }
                break;
            }
            case ON_COOLDOWN: {
                for (final PlayerNPCCommand tracked : toClear) {
                    tracked.lastUsed.clear();
                }
                break;
            }
            case ON_GLOBAL_COOLDOWN: {
                this.globalCooldowns.clear();
                break;
            }
            default: {}
        }
    }
    
    public void describe(final CommandSender sender) {
        final List<NPCCommand> left = Lists.newArrayList();
        final List<NPCCommand> right = Lists.newArrayList();
        for (final NPCCommand command : this.commands.values()) {
            if (command.hand == Hand.LEFT || command.hand == Hand.SHIFT_LEFT || command.hand == Hand.BOTH) {
                left.add(command);
            }
            if (command.hand == Hand.RIGHT || command.hand == Hand.SHIFT_RIGHT || command.hand == Hand.BOTH) {
                right.add(command);
            }
        }
        String output = "";
        if (this.cost > 0.0) {
            output = output + "Cost: " + StringHelper.wrap(this.cost);
        }
        if (this.experienceCost > 0) {
            output = output + " XP cost: " + StringHelper.wrap(this.experienceCost);
        }
        if (left.size() > 0) {
            output += Messaging.tr("citizens.commands.npc.command.left-hand-header", new Object[0]);
            for (final NPCCommand command2 : left) {
                output += this.describe(command2);
            }
        }
        if (right.size() > 0) {
            output += Messaging.tr("citizens.commands.npc.command.right-hand-header", new Object[0]);
            for (final NPCCommand command2 : right) {
                output += this.describe(command2);
            }
        }
        if (output.isEmpty()) {
            output = Messaging.tr("citizens.commands.npc.command.none-added", new Object[0]);
        }
        else {
            output = this.executionMode + " " + output;
        }
        Messaging.send(sender, output);
    }
    
    private String describe(final NPCCommand command) {
        String output = Messaging.tr("citizens.commands.npc.command.describe-format", command.command, StringHelper.wrap((command.cooldown != 0) ? command.cooldown : Settings.Setting.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()), command.id);
        if (command.globalCooldown > 0) {
            output = output + "[global " + StringHelper.wrap(command.globalCooldown) + "s]";
        }
        if (command.delay > 0) {
            output = output + "[delay " + StringHelper.wrap(command.delay) + "t]";
        }
        if (command.n > 0) {
            output = output + "[" + StringHelper.wrap(command.n) + " uses]";
        }
        if (command.op) {
            output += " -o";
        }
        if (command.player) {
            output += " -p";
        }
        return output;
    }
    
    public void dispatch(final Player player, final Hand handIn) {
        final Hand hand = player.isSneaking() ? ((handIn == Hand.LEFT) ? Hand.SHIFT_LEFT : Hand.SHIFT_RIGHT) : handIn;
        final NPCCommandDispatchEvent event = new NPCCommandDispatchEvent(this.npc, player);
        Bukkit.getServer().getPluginManager().callEvent((Event)event);
        if (event.isCancelled()) {
            return;
        }
        final Runnable task = new Runnable() {
            Boolean charged = null;
            
            @Override
            public void run() {
                final List<NPCCommand> commandList = Lists.newArrayList(Iterables.filter((Iterable)CommandTrait.this.commands.values(), command -> command.hand == hand || command.hand == Hand.BOTH));
                if (CommandTrait.this.executionMode == ExecutionMode.RANDOM) {
                    if (commandList.size() > 0) {
                        this.runCommand(player, commandList.get(Util.getFastRandom().nextInt(commandList.size())));
                    }
                    return;
                }
                int max = -1;
                if (CommandTrait.this.executionMode == ExecutionMode.SEQUENTIAL) {
                    Collections.sort(commandList, (o1, o2) -> Integer.compare(o1.id, o2.id));
                    max = ((commandList.size() > 0) ? commandList.get(commandList.size() - 1).id : -1);
                }
                if (CommandTrait.this.executionMode == ExecutionMode.LINEAR) {
                    CommandTrait.this.executionErrors.put(player.getUniqueId().toString(), EnumSet.noneOf(CommandTraitError.class));
                }
                for (final NPCCommand command : commandList) {
                    if (CommandTrait.this.executionMode == ExecutionMode.SEQUENTIAL) {
                        final PlayerNPCCommand info = CommandTrait.this.playerTracking.get(player.getUniqueId());
                        if (info != null && info.lastUsedHand != hand) {
                            info.lastUsedHand = hand;
                            info.lastUsedId = -1;
                        }
                        if (info != null && command.id <= info.lastUsedId) {
                            if (info.lastUsedId != max) {
                                continue;
                            }
                            info.lastUsedId = -1;
                        }
                    }
                    this.runCommand(player, command);
                    if (CommandTrait.this.executionMode == ExecutionMode.SEQUENTIAL) {
                        break;
                    }
                    if (this.charged != null && !this.charged) {
                        break;
                    }
                }
            }
            
            private void runCommand(final Player player, final NPCCommand command) {
                final Runnable runnable = () -> {
                    final Object val$hand = hand;
                    PlayerNPCCommand info = CommandTrait.this.playerTracking.get(player.getUniqueId());
                    if (info == null && (CommandTrait.this.executionMode == ExecutionMode.SEQUENTIAL || PlayerNPCCommand.requiresTracking(command))) {
                        CommandTrait.this.playerTracking;
                        player.getUniqueId();
                        info = new PlayerNPCCommand();
                        final Map<UUID, PlayerNPCCommand> map;
                        final UUID uuid;
                        final PlayerNPCCommand playerNPCCommand;
                        map.put(uuid, playerNPCCommand);
                    }
                    NPCShopAction.Transaction charge = null;
                    if (this.charged == null) {
                        charge = CommandTrait.this.chargeCommandCosts(player, hand);
                        if (!charge.isPossible()) {
                            this.charged = false;
                            return;
                        }
                    }
                    if (info != null && !info.canUse(CommandTrait.this, player, command)) {
                        return;
                    }
                    else {
                        if (this.charged == null) {
                            charge.run();
                        }
                        final PermissionAttachment attachment = player.addAttachment(CitizensAPI.getPlugin());
                        if (CommandTrait.this.temporaryPermissions.size() > 0) {
                            CommandTrait.this.temporaryPermissions.iterator();
                            final Iterator iterator;
                            while (iterator.hasNext()) {
                                final String permission = iterator.next();
                                attachment.setPermission(permission, true);
                            }
                        }
                        command.run(CommandTrait.this.npc, player);
                        attachment.remove();
                        return;
                    }
                };
                if (command.delay <= 0) {
                    runnable.run();
                }
                else {
                    Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), runnable, (long)command.delay);
                }
            }
        };
        if (Bukkit.isPrimaryThread()) {
            task.run();
        }
        else {
            Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), task);
        }
    }
    
    public String fillPlaceholder(final CommandSender sender, final String input) {
        return null;
    }
    
    public double getCost() {
        return this.cost;
    }
    
    public ExecutionMode getExecutionMode() {
        return this.executionMode;
    }
    
    public float getExperienceCost() {
        return (float)this.experienceCost;
    }
    
    private int getNewId() {
        int i;
        for (i = 0; this.commands.containsKey(i); ++i) {}
        return i;
    }
    
    public boolean hasCommandId(final int id) {
        return this.commands.containsKey(id);
    }
    
    public boolean isHideErrorMessages() {
        return this.hideErrorMessages;
    }
    
    public boolean persistSequence() {
        return this.persistSequence;
    }
    
    public void removeCommandById(final int id) {
        this.commands.remove(id);
    }
    
    @Override
    public void save(final DataKey key) {
        final Collection<NPCCommand> commands = this.commands.values();
        final Iterator<PlayerNPCCommand> itr = this.playerTracking.values().iterator();
        while (itr.hasNext()) {
            final PlayerNPCCommand playerCommand = itr.next();
            playerCommand.prune(this.globalCooldowns, commands);
            if (playerCommand.lastUsed.isEmpty() && playerCommand.nUsed.isEmpty() && (!this.persistSequence || playerCommand.lastUsedId == -1)) {
                itr.remove();
            }
        }
    }
    
    private void sendErrorMessage(final Player player, final CommandTraitError msg, final Function<String, String> transform, final Object... objects) {
        if (this.hideErrorMessages) {
            return;
        }
        final Set<CommandTraitError> sent = this.executionErrors.get(player.getUniqueId().toString());
        if (sent != null) {
            if (sent.contains(msg)) {
                return;
            }
            sent.add(msg);
        }
        String messageRaw = this.customErrorMessages.getOrDefault(msg, msg.setting.asString());
        if (transform != null) {
            messageRaw = transform.apply(messageRaw);
        }
        if (messageRaw != null && messageRaw.trim().length() > 0) {
            Messaging.send((CommandSender)player, Translator.format(messageRaw, objects));
        }
    }
    
    public void setCost(final double cost) {
        this.cost = cost;
    }
    
    public void setCustomErrorMessage(final CommandTraitError which, final String message) {
        this.customErrorMessages.put(which, message);
    }
    
    public void setExecutionMode(final ExecutionMode mode) {
        this.executionMode = mode;
    }
    
    public void setExperienceCost(final int experienceCost) {
        this.experienceCost = experienceCost;
    }
    
    public void setHideErrorMessages(final boolean hide) {
        this.hideErrorMessages = hide;
    }
    
    public void setPersistSequence(final boolean persistSequence) {
        this.persistSequence = persistSequence;
    }
    
    public void setTemporaryPermissions(final List<String> permissions) {
        this.temporaryPermissions.clear();
        this.temporaryPermissions.addAll(permissions);
    }
    
    public enum CommandTraitError
    {
        MAXIMUM_TIMES_USED(Settings.Setting.NPC_COMMAND_MAXIMUM_TIMES_USED_MESSAGE), 
        MISSING_EXPERIENCE(Settings.Setting.NPC_COMMAND_NOT_ENOUGH_EXPERIENCE_MESSAGE), 
        MISSING_ITEM(Settings.Setting.NPC_COMMAND_MISSING_ITEM_MESSAGE), 
        MISSING_MONEY(Settings.Setting.NPC_COMMAND_NOT_ENOUGH_MONEY_MESSAGE), 
        NO_PERMISSION(Settings.Setting.NPC_COMMAND_NO_PERMISSION_MESSAGE), 
        ON_COOLDOWN(Settings.Setting.NPC_COMMAND_ON_COOLDOWN_MESSAGE), 
        ON_GLOBAL_COOLDOWN(Settings.Setting.NPC_COMMAND_ON_GLOBAL_COOLDOWN_MESSAGE);
        
        private final Settings.Setting setting;
        
        private CommandTraitError(final Settings.Setting setting) {
            this.setting = setting;
        }
    }
    
    public enum ExecutionMode
    {
        LINEAR, 
        RANDOM, 
        SEQUENTIAL;
        
        @Override
        public String toString() {
            return this.name().charAt(0) + this.name().substring(1).toLowerCase();
        }
    }
    
    public enum Hand
    {
        BOTH, 
        LEFT, 
        RIGHT, 
        SHIFT_LEFT, 
        SHIFT_RIGHT;
    }
    
    @Menu(title = "Drag items for requirements", type = InventoryType.CHEST, dimensions = { 5, 9 })
    public static class ItemRequirementGUI extends InventoryMenuPage
    {
        private Inventory inventory;
        private CommandTrait trait;
        
        private ItemRequirementGUI() {
            throw new UnsupportedOperationException();
        }
        
        public ItemRequirementGUI(final CommandTrait trait) {
            this.trait = trait;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.inventory = ctx.getInventory();
            for (final ItemStack stack : this.trait.itemRequirements) {
                this.inventory.addItem(new ItemStack[] { stack.clone() });
            }
        }
        
        @Override
        public void onClick(final InventoryMenuSlot slot, final InventoryClickEvent event) {
            event.setCancelled(false);
        }
        
        @Override
        public void onClose(final HumanEntity player) {
            final List<ItemStack> requirements = Lists.newArrayList();
            for (final ItemStack stack : this.inventory.getContents()) {
                if (stack != null && stack.getType() != Material.AIR) {
                    requirements.add(stack);
                }
            }
            this.trait.itemRequirements.clear();
            this.trait.itemRequirements.addAll(requirements);
        }
    }
    
    private static class NPCCommand
    {
        String bungeeServer;
        String command;
        int cooldown;
        int delay;
        int globalCooldown;
        Hand hand;
        int id;
        String key;
        int n;
        boolean op;
        List<String> perms;
        boolean player;
        
        public NPCCommand(final int id, final String command, final Hand hand, final boolean player, final boolean op, final int cooldown, final List<String> perms, final int n, final int delay, final int globalCooldown) {
            this.id = id;
            this.command = command;
            this.hand = hand;
            this.player = player;
            this.op = op;
            this.cooldown = cooldown;
            this.perms = perms;
            this.n = n;
            this.delay = delay;
            this.globalCooldown = globalCooldown;
            final List<String> split = Splitter.on(' ').omitEmptyStrings().trimResults().limit(2).splitToList((CharSequence)command);
            this.bungeeServer = ((split.size() == 2 && split.get(0).equalsIgnoreCase("server")) ? split.get(1) : null);
        }
        
        public String getEncodedKey() {
            if (this.key != null) {
                return this.key;
            }
            return this.key = BaseEncoding.base64().encode(this.command.getBytes());
        }
        
        public void run(final NPC npc, final Player clicker) {
            Util.runCommand(npc, clicker, this.command, this.op, this.player);
        }
    }
    
    public static class NPCCommandBuilder
    {
        String command;
        int cooldown;
        int delay;
        int globalCooldown;
        Hand hand;
        int n;
        boolean op;
        List<String> perms;
        boolean player;
        
        public NPCCommandBuilder(final String command, final Hand hand) {
            this.n = -1;
            this.perms = Lists.newArrayList();
            this.command = command;
            this.hand = hand;
        }
        
        public NPCCommandBuilder addPerm(final String permission) {
            this.perms.add(permission);
            return this;
        }
        
        public NPCCommandBuilder addPerms(final List<String> perms) {
            this.perms.addAll(perms);
            return this;
        }
        
        private NPCCommand build(final int id) {
            return new NPCCommand(id, this.command, this.hand, this.player, this.op, this.cooldown, this.perms, this.n, this.delay, this.globalCooldown);
        }
        
        public NPCCommandBuilder command(final String command) {
            this.command = command;
            return this;
        }
        
        public NPCCommandBuilder cooldown(final Duration cd) {
            return this.cooldown(Util.convert(TimeUnit.SECONDS, cd));
        }
        
        public NPCCommandBuilder cooldown(final int cooldown) {
            this.cooldown = cooldown;
            return this;
        }
        
        public NPCCommandBuilder delay(final int delay) {
            this.delay = delay;
            return this;
        }
        
        public NPCCommandBuilder globalCooldown(final Duration cd) {
            return this.globalCooldown(Util.convert(TimeUnit.SECONDS, cd));
        }
        
        public NPCCommandBuilder globalCooldown(final int cooldown) {
            this.globalCooldown = cooldown;
            return this;
        }
        
        public NPCCommandBuilder n(final int n) {
            this.n = n;
            return this;
        }
        
        public NPCCommandBuilder op(final boolean op) {
            this.op = op;
            return this;
        }
        
        public NPCCommandBuilder player(final boolean player) {
            this.player = player;
            return this;
        }
    }
    
    private static class NPCCommandPersister implements Persister<NPCCommand>
    {
        public NPCCommandPersister() {
        }
        
        @Override
        public NPCCommand create(final DataKey root) {
            final List<String> perms = Lists.newArrayList();
            for (final DataKey key : root.getRelative("permissions").getIntegerSubKeys()) {
                perms.add(key.getString(""));
            }
            return new NPCCommand(Integer.parseInt(root.name()), root.getString("command"), Hand.valueOf(root.getString("hand")), Boolean.valueOf(root.getString("player")), Boolean.valueOf(root.getString("op")), root.getInt("cooldown"), perms, root.getInt("n"), root.getInt("delay"), root.getInt("globalcooldown"));
        }
        
        @Override
        public void save(final NPCCommand instance, final DataKey root) {
            root.setString("command", instance.command);
            root.setString("hand", instance.hand.name());
            root.setBoolean("player", instance.player);
            root.setBoolean("op", instance.op);
            root.setInt("cooldown", instance.cooldown);
            root.setInt("globalcooldown", instance.globalCooldown);
            root.setInt("n", instance.n);
            root.setInt("delay", instance.delay);
            for (int i = 0; i < instance.perms.size(); ++i) {
                root.setString("permissions." + i, instance.perms.get(i));
            }
        }
    }
    
    private static class PlayerNPCCommand
    {
        @Persist(valueType = Long.class)
        Map<String, Long> lastUsed;
        @Persist
        Hand lastUsedHand;
        @Persist
        int lastUsedId;
        @Persist
        Map<String, Integer> nUsed;
        
        public PlayerNPCCommand() {
            this.lastUsed = Maps.newHashMap();
            this.lastUsedId = -1;
            this.nUsed = Maps.newHashMap();
        }
        
        public boolean canUse(final CommandTrait trait, final Player player, final NPCCommand command) {
            for (final String perm : command.perms) {
                if (!player.hasPermission(perm)) {
                    trait.sendErrorMessage(player, CommandTraitError.NO_PERMISSION, null, new Object[0]);
                    return false;
                }
            }
            final long globalDelay = Settings.Setting.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds();
            final long currentTimeSec = System.currentTimeMillis() / 1000L;
            final String commandKey = command.getEncodedKey();
            if (this.lastUsed.containsKey(commandKey)) {
                final long deadline = this.lastUsed.get(commandKey).longValue() + ((command.cooldown != 0) ? command.cooldown : globalDelay);
                if (currentTimeSec < deadline) {
                    final long seconds = deadline - currentTimeSec;
                    trait.sendErrorMessage(player, CommandTraitError.ON_COOLDOWN, new TimeVariableFormatter(seconds, TimeUnit.SECONDS), seconds);
                    return false;
                }
                this.lastUsed.remove(commandKey);
            }
            if (command.globalCooldown > 0 && trait.globalCooldowns.containsKey(commandKey)) {
                final long deadline = trait.globalCooldowns.get(commandKey).longValue() + command.globalCooldown;
                if (currentTimeSec < deadline) {
                    final long seconds = deadline - currentTimeSec;
                    trait.sendErrorMessage(player, CommandTraitError.ON_GLOBAL_COOLDOWN, new TimeVariableFormatter(seconds, TimeUnit.SECONDS), seconds);
                    return false;
                }
                trait.globalCooldowns.remove(commandKey);
            }
            final int timesUsed = this.nUsed.getOrDefault(commandKey, 0);
            if (command.n > 0 && command.n <= timesUsed) {
                trait.sendErrorMessage(player, CommandTraitError.MAXIMUM_TIMES_USED, null, command.n);
                return false;
            }
            if (command.cooldown > 0 || globalDelay > 0L) {
                this.lastUsed.put(commandKey, currentTimeSec);
            }
            if (command.globalCooldown > 0) {
                trait.globalCooldowns.put(commandKey, currentTimeSec);
            }
            if (command.n > 0) {
                this.nUsed.put(commandKey, timesUsed + 1);
            }
            this.lastUsedId = command.id;
            return true;
        }
        
        public void prune(final Map<String, Long> globalCooldowns, final Collection<NPCCommand> commands) {
            final long currentTimeSec = System.currentTimeMillis() / 1000L;
            final Set<String> commandKeys = Sets.newHashSet();
            for (final NPCCommand command : commands) {
                final String commandKey = command.getEncodedKey();
                commandKeys.add(commandKey);
                Number number = this.lastUsed.get(commandKey);
                if (number != null && number.longValue() + ((command.cooldown != 0) ? command.cooldown : Settings.Setting.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds()) <= currentTimeSec) {
                    this.lastUsed.remove(commandKey);
                }
                if (globalCooldowns != null) {
                    number = globalCooldowns.get(commandKey);
                    if (number == null || number.longValue() + command.globalCooldown > currentTimeSec) {
                        continue;
                    }
                    globalCooldowns.remove(commandKey);
                }
            }
            Set<String> diff = Sets.newHashSet((Iterable)this.lastUsed.keySet());
            diff.removeAll(commandKeys);
            for (final String key : diff) {
                this.lastUsed.remove(key);
                this.nUsed.remove(key);
            }
            if (globalCooldowns != null) {
                diff = Sets.newHashSet((Iterable)globalCooldowns.keySet());
                diff.removeAll(commandKeys);
                for (final String key : diff) {
                    globalCooldowns.remove(key);
                }
            }
        }
        
        public static boolean requiresTracking(final NPCCommand command) {
            return command.globalCooldown > 0 || command.cooldown > 0 || command.n > 0 || (command.perms != null && command.perms.size() > 0) || Settings.Setting.NPC_COMMAND_GLOBAL_COMMAND_COOLDOWN.asSeconds() > 0;
        }
    }
    
    private static class TimeVariableFormatter implements Function<String, String>
    {
        private final Map<String, String> map;
        
        public TimeVariableFormatter(final long source, final TimeUnit unit) {
            this.map = Maps.newHashMapWithExpectedSize(5);
            final long seconds = TimeUnit.SECONDS.convert(source, unit);
            final long minutes = TimeUnit.MINUTES.convert(source, unit);
            final long hours = TimeUnit.HOURS.convert(source, unit);
            final long days = TimeUnit.DAYS.convert(source, unit);
            this.map.put("seconds", "" + seconds);
            this.map.put("seconds_over", "" + (seconds - TimeUnit.SECONDS.convert(minutes, TimeUnit.MINUTES)));
            this.map.put("minutes", "" + minutes);
            this.map.put("minutes_over", "" + (minutes - TimeUnit.MINUTES.convert(hours, TimeUnit.HOURS)));
            this.map.put("hours", "" + hours);
            this.map.put("hours_over", "" + (hours - TimeUnit.HOURS.convert(days, TimeUnit.DAYS)));
            this.map.put("days", "" + days);
        }
        
        @Override
        public String apply(final String t) {
            return StrSubstitutor.replace((Object)t, (Map)this.map, "{", "}");
        }
    }
}
