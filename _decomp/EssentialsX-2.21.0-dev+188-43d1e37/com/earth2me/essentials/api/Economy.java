// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.api;

import com.earth2me.essentials.utils.NumberUtil;
import org.bukkit.Location;
import com.earth2me.essentials.Trade;
import net.ess3.api.events.UserBalanceUpdateEvent;
import net.ess3.api.MaxMoneyException;
import java.math.BigDecimal;
import org.bukkit.entity.Player;
import com.earth2me.essentials.User;
import com.earth2me.essentials.userstorage.ModernUserMap;
import com.earth2me.essentials.config.EssentialsUserConfiguration;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.UUID;
import com.google.common.base.Charsets;
import com.earth2me.essentials.utils.StringUtil;
import java.io.File;
import net.ess3.api.IEssentials;
import java.math.MathContext;

public class Economy
{
    public static final MathContext MATH_CONTEXT;
    private static IEssentials ess;
    private static final String WARN_CALL_BEFORE_LOAD = "Essentials API is called before Essentials is loaded.";
    private static final String WARN_EXISTING_NPC_CREATE = "Account creation was requested for NPC account {0}, but account already exists (UUID: {1}). Not creating an account.";
    private static final String WARN_PLAYER_UUID_NO_NAME = "Found player {0} by UUID {1} but not by their actual name. They may have changed their username.";
    private static final String WARN_NPC_RECREATE_1 = "Account creation was requested for NPC user {0}, but an account file with UUID {1} already exists.";
    private static final String WARN_NPC_RECREATE_2 = "Essentials will create a new account as requested by the other plugin, but this is almost certainly a bug and should be reported.";
    
    protected Economy() {
    }
    
    public static void setEss(final IEssentials aEss) {
        Economy.ess = aEss;
    }
    
    private static void createNPCFile(final String unsanitizedName) {
        final File folder = new File(Economy.ess.getDataFolder(), "userdata");
        final String name = Economy.ess.getSettings().isSafeUsermap() ? StringUtil.safeString(unsanitizedName) : unsanitizedName;
        if (!folder.exists() && !folder.mkdirs()) {
            throw new RuntimeException("Error while creating userdata directory!");
        }
        final UUID npcUUID = UUID.nameUUIDFromBytes(("NPC:" + name).getBytes(Charsets.UTF_8));
        final File npcFile = new File(folder, npcUUID + ".yml");
        if (npcFile.exists()) {
            Economy.ess.getLogger().log(Level.SEVERE, MessageFormat.format("Account creation was requested for NPC user {0}, but an account file with UUID {1} already exists.", name, npcUUID.toString()), new RuntimeException());
            Economy.ess.getLogger().log(Level.SEVERE, "Essentials will create a new account as requested by the other plugin, but this is almost certainly a bug and should be reported.");
        }
        final EssentialsUserConfiguration npcConfig = new EssentialsUserConfiguration(name, npcUUID, npcFile);
        npcConfig.load();
        npcConfig.setProperty("npc", true);
        npcConfig.setProperty("last-account-name", name);
        npcConfig.setProperty("npc-name", unsanitizedName);
        npcConfig.setProperty("money", Economy.ess.getSettings().getStartingBalance());
        npcConfig.blockingSave();
        ((ModernUserMap)Economy.ess.getUsers()).addCachedNpcName(npcUUID, name);
        Economy.ess.getUsers().getUser(npcUUID);
    }
    
    private static void deleteNPC(final String name) {
        final User user = Economy.ess.getUser(name);
        user.reset();
    }
    
    private static User getUserByName(final String name) {
        if (Economy.ess == null) {
            throw new RuntimeException("Essentials API is called before Essentials is loaded.");
        }
        if (name == null) {
            throw new IllegalArgumentException("Economy username cannot be null");
        }
        User user = Economy.ess.getUser(name);
        if (user == null) {
            final Player player = Economy.ess.getServer().getPlayerExact(name);
            if (player != null) {
                user = Economy.ess.getUser(player.getUniqueId());
                if (user != null) {
                    Economy.ess.getLogger().log(Level.INFO, MessageFormat.format("Found player {0} by UUID {1} but not by their actual name. They may have changed their username.", name, player.getUniqueId().toString()), new RuntimeException());
                }
            }
        }
        if (user == null) {
            user = getUserByUUID(UUID.nameUUIDFromBytes(("NPC:" + StringUtil.safeString(name)).getBytes(Charsets.UTF_8)));
        }
        return user;
    }
    
    private static User getUserByUUID(final UUID uuid) {
        if (Economy.ess == null) {
            throw new RuntimeException("Essentials API is called before Essentials is loaded.");
        }
        if (uuid == null) {
            throw new IllegalArgumentException("Economy uuid cannot be null");
        }
        return Economy.ess.getUser(uuid);
    }
    
    @Deprecated
    public static double getMoney(final String name) throws UserDoesNotExistException {
        final BigDecimal exactAmount = getMoneyExact(name);
        double amount = exactAmount.doubleValue();
        if (new BigDecimal(amount).compareTo(exactAmount) > 0) {
            amount = Math.nextAfter(amount, Double.NEGATIVE_INFINITY);
        }
        return amount;
    }
    
    @Deprecated
    public static BigDecimal getMoneyExact(final String name) throws UserDoesNotExistException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return getMoneyExact(user);
    }
    
    public static BigDecimal getMoneyExact(final UUID uuid) throws UserDoesNotExistException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        return getMoneyExact(user);
    }
    
    public static BigDecimal getMoneyExact(final User user) {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        return user.getMoney();
    }
    
    @Deprecated
    public static void setMoney(final String name, final double balance) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        try {
            setMoney(name, BigDecimal.valueOf(balance));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to set balance of " + name + " to " + balance + ": " + e.getMessage(), e);
        }
    }
    
    @Deprecated
    public static void setMoney(final String name, final BigDecimal balance) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        setMoney(user, balance);
    }
    
    public static void setMoney(final UUID uuid, final BigDecimal balance) throws NoLoanPermittedException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        setMoney(user, balance);
    }
    
    public static void setMoney(final User user, final BigDecimal balance) throws NoLoanPermittedException, MaxMoneyException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        if (balance.compareTo(Economy.ess.getSettings().getMinMoney()) < 0) {
            throw new NoLoanPermittedException();
        }
        if (balance.signum() < 0 && !user.isAuthorized("essentials.eco.loan")) {
            throw new NoLoanPermittedException();
        }
        user.setMoney(balance, UserBalanceUpdateEvent.Cause.API);
        Trade.log("API", "Set", "API", user.getName(), new Trade(balance, Economy.ess), null, null, null, balance, Economy.ess);
    }
    
    @Deprecated
    public static void add(final String name, final double amount) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        try {
            add(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to add " + amount + " to balance of " + name + ": " + e.getMessage(), e);
        }
    }
    
    @Deprecated
    public static void add(final String name, final BigDecimal amount) throws UserDoesNotExistException, NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        add(user, amount);
    }
    
    public static void add(final UUID uuid, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        add(user, amount);
    }
    
    public static void add(final User user, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        final BigDecimal result = getMoneyExact(user).add(amount, Economy.MATH_CONTEXT);
        setMoney(user, result);
        Trade.log("API", "Add", "API", user.getName(), new Trade(amount, Economy.ess), null, null, null, result, Economy.ess);
    }
    
    @Deprecated
    public static void subtract(final String name, final double amount) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        try {
            substract(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to subtract " + amount + " of balance of " + name + ": " + e.getMessage(), e);
        }
    }
    
    @Deprecated
    public static void substract(final String name, final BigDecimal amount) throws UserDoesNotExistException, NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        final BigDecimal result = getMoneyExact(name).subtract(amount, Economy.MATH_CONTEXT);
        setMoney(name, result);
        Trade.log("API", "Subtract", "API", name, new Trade(amount, Economy.ess), null, null, null, result, Economy.ess);
    }
    
    public static void subtract(final UUID uuid, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        subtract(user, amount);
    }
    
    public static void subtract(final User user, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        final BigDecimal result = getMoneyExact(user).subtract(amount, Economy.MATH_CONTEXT);
        setMoney(user, result);
        Trade.log("API", "Subtract", "API", user.getName(), new Trade(amount, Economy.ess), null, null, null, result, Economy.ess);
    }
    
    @Deprecated
    public static void divide(final String name, final double amount) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        try {
            divide(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to divide balance of " + name + " by " + amount + ": " + e.getMessage(), e);
        }
    }
    
    @Deprecated
    public static void divide(final String name, final BigDecimal amount) throws UserDoesNotExistException, NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        divide(user, amount);
    }
    
    public static void divide(final UUID uuid, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        divide(user, amount);
    }
    
    public static void divide(final User user, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        final BigDecimal result = getMoneyExact(user).divide(amount, Economy.MATH_CONTEXT);
        setMoney(user, result);
        Trade.log("API", "Divide", "API", user.getName(), new Trade(amount, Economy.ess), null, null, null, result, Economy.ess);
    }
    
    @Deprecated
    public static void multiply(final String name, final double amount) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        try {
            multiply(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to multiply balance of " + name + " by " + amount + ": " + e.getMessage(), e);
        }
    }
    
    @Deprecated
    public static void multiply(final String name, final BigDecimal amount) throws UserDoesNotExistException, NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        multiply(user, amount);
    }
    
    public static void multiply(final UUID uuid, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        multiply(user, amount);
    }
    
    public static void multiply(final User user, final BigDecimal amount) throws NoLoanPermittedException, ArithmeticException, MaxMoneyException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        final BigDecimal result = getMoneyExact(user).multiply(amount, Economy.MATH_CONTEXT);
        setMoney(user, result);
        Trade.log("API", "Multiply", "API", user.getName(), new Trade(amount, Economy.ess), null, null, null, result, Economy.ess);
    }
    
    @Deprecated
    public static void resetBalance(final String name) throws UserDoesNotExistException, NoLoanPermittedException, MaxMoneyException {
        if (Economy.ess == null) {
            throw new RuntimeException("Essentials API is called before Essentials is loaded.");
        }
        setMoney(name, Economy.ess.getSettings().getStartingBalance());
        Trade.log("API", "Reset", "API", name, new Trade(BigDecimal.ZERO, Economy.ess), null, null, null, Economy.ess.getSettings().getStartingBalance(), Economy.ess);
    }
    
    public static void resetBalance(final UUID uuid) throws NoLoanPermittedException, UserDoesNotExistException, MaxMoneyException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        resetBalance(user);
    }
    
    public static void resetBalance(final User user) throws NoLoanPermittedException, MaxMoneyException {
        if (Economy.ess == null) {
            throw new RuntimeException("Essentials API is called before Essentials is loaded.");
        }
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        setMoney(user, Economy.ess.getSettings().getStartingBalance());
        Trade.log("API", "Reset", "API", user.getName(), new Trade(BigDecimal.ZERO, Economy.ess), null, null, null, Economy.ess.getSettings().getStartingBalance(), Economy.ess);
    }
    
    @Deprecated
    public static boolean hasEnough(final String name, final double amount) throws UserDoesNotExistException {
        try {
            return hasEnough(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to compare balance of " + name + " with " + amount + ": " + e.getMessage(), e);
            return false;
        }
    }
    
    @Deprecated
    public static boolean hasEnough(final String name, final BigDecimal amount) throws UserDoesNotExistException, ArithmeticException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return hasEnough(user, amount);
    }
    
    public static boolean hasEnough(final UUID uuid, final BigDecimal amount) throws ArithmeticException, UserDoesNotExistException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        return hasEnough(user, amount);
    }
    
    public static boolean hasEnough(final User user, final BigDecimal amount) throws ArithmeticException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        return amount.compareTo(getMoneyExact(user)) <= 0;
    }
    
    @Deprecated
    public static boolean hasMore(final String name, final double amount) throws UserDoesNotExistException {
        try {
            return hasMore(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to compare balance of " + name + " with " + amount + ": " + e.getMessage(), e);
            return false;
        }
    }
    
    @Deprecated
    public static boolean hasMore(final String name, final BigDecimal amount) throws UserDoesNotExistException, ArithmeticException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return hasMore(user, amount);
    }
    
    public static boolean hasMore(final UUID uuid, final BigDecimal amount) throws ArithmeticException, UserDoesNotExistException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        return hasMore(user, amount);
    }
    
    public static boolean hasMore(final User user, final BigDecimal amount) throws ArithmeticException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        return amount.compareTo(getMoneyExact(user)) < 0;
    }
    
    @Deprecated
    public static boolean hasLess(final String name, final double amount) throws UserDoesNotExistException {
        try {
            return hasLess(name, BigDecimal.valueOf(amount));
        }
        catch (final ArithmeticException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to compare balance of " + name + " with " + amount + ": " + e.getMessage(), e);
            return false;
        }
    }
    
    @Deprecated
    public static boolean hasLess(final String name, final BigDecimal amount) throws UserDoesNotExistException, ArithmeticException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return hasLess(user, amount);
    }
    
    public static boolean hasLess(final UUID uuid, final BigDecimal amount) throws ArithmeticException, UserDoesNotExistException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        return hasLess(user, amount);
    }
    
    public static boolean hasLess(final User user, final BigDecimal amount) throws ArithmeticException {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        return amount.compareTo(getMoneyExact(user)) > 0;
    }
    
    @Deprecated
    public static boolean isNegative(final String name) throws UserDoesNotExistException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return isNegative(user);
    }
    
    public static boolean isNegative(final UUID uuid) throws UserDoesNotExistException {
        final User user = getUserByUUID(uuid);
        if (user == null) {
            throw new UserDoesNotExistException(uuid);
        }
        return isNegative(user);
    }
    
    public static boolean isNegative(final User user) {
        if (user == null) {
            throw new IllegalArgumentException("Economy user cannot be null");
        }
        return getMoneyExact(user).signum() < 0;
    }
    
    @Deprecated
    public static String format(final double amount) {
        try {
            return format(BigDecimal.valueOf(amount));
        }
        catch (final NumberFormatException e) {
            Economy.ess.getLogger().log(Level.WARNING, "Failed to display " + amount + ": " + e.getMessage(), e);
            return "NaN";
        }
    }
    
    public static String format(final BigDecimal amount) {
        if (Economy.ess == null) {
            throw new RuntimeException("Essentials API is called before Essentials is loaded.");
        }
        return NumberUtil.displayCurrency(amount, Economy.ess);
    }
    
    @Deprecated
    public static boolean playerExists(final String name) {
        return getUserByName(name) != null;
    }
    
    public static boolean playerExists(final UUID uuid) {
        return getUserByUUID(uuid) != null;
    }
    
    public static boolean isNPC(final String name) throws UserDoesNotExistException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        return user.isNPC();
    }
    
    public static boolean createNPC(final String name) {
        final User user = getUserByName(name);
        if (user == null) {
            createNPCFile(name);
            return true;
        }
        Economy.ess.getLogger().log(Level.WARNING, MessageFormat.format("Account creation was requested for NPC account {0}, but account already exists (UUID: {1}). Not creating an account.", name, user.getConfigUUID()), new RuntimeException());
        return false;
    }
    
    public static void removeNPC(final String name) throws UserDoesNotExistException {
        final User user = getUserByName(name);
        if (user == null) {
            throw new UserDoesNotExistException(name);
        }
        deleteNPC(name);
    }
    
    static {
        MATH_CONTEXT = MathContext.DECIMAL128;
    }
}
