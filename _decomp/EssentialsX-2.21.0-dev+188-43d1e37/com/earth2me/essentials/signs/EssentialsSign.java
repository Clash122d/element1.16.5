// 
// Decompiled by Procyon v0.6.0
// 

package com.earth2me.essentials.signs;

import java.util.HashSet;
import com.earth2me.essentials.MetaItemStack;
import com.earth2me.essentials.CommandSource;
import org.bukkit.inventory.ItemStack;
import com.earth2me.essentials.Trade;
import com.earth2me.essentials.utils.NumberUtil;
import net.ess3.api.MaxMoneyException;
import net.ess3.api.events.SignBreakEvent;
import net.ess3.api.events.SignInteractEvent;
import org.bukkit.entity.Player;
import com.earth2me.essentials.utils.FormatUtil;
import net.ess3.provider.SignDataProvider;
import net.ess3.api.TranslatableException;
import com.earth2me.essentials.User;
import com.earth2me.essentials.ChargeException;
import org.bukkit.event.Event;
import net.ess3.api.IUser;
import net.ess3.api.events.SignCreateEvent;
import com.earth2me.essentials.utils.AdventureUtil;
import com.earth2me.essentials.I18n;
import java.util.Locale;
import org.bukkit.event.block.SignChangeEvent;
import org.bukkit.block.data.Directional;
import org.bukkit.material.Sign;
import com.earth2me.essentials.utils.VersionUtil;
import java.util.Iterator;
import org.bukkit.ChatColor;
import net.ess3.api.IEssentials;
import com.earth2me.essentials.utils.MaterialUtil;
import org.bukkit.block.BlockFace;
import org.bukkit.block.Block;
import org.bukkit.Material;
import java.util.Set;
import java.math.BigDecimal;

public class EssentialsSign
{
    private static final String SIGN_OWNER_KEY = "sign-owner";
    protected static final BigDecimal MINTRANSACTION;
    private static final Set<Material> EMPTY_SET;
    protected final transient String signName;
    
    public EssentialsSign(final String signName) {
        this.signName = signName;
    }
    
    protected static boolean checkIfBlockBreaksSigns(final Block block) {
        final Block sign = block.getRelative(BlockFace.UP);
        if (MaterialUtil.isSignPost(sign.getType()) && isValidSign(new BlockSign(sign))) {
            return true;
        }
        final BlockFace[] array;
        final BlockFace[] directions = array = new BlockFace[] { BlockFace.NORTH, BlockFace.EAST, BlockFace.SOUTH, BlockFace.WEST };
        for (final BlockFace blockFace : array) {
            final Block signBlock = block.getRelative(blockFace);
            Label_0157: {
                if (!MaterialUtil.isWallSign(signBlock.getType())) {
                    if (!MaterialUtil.isWallHangingSign(signBlock.getType())) {
                        break Label_0157;
                    }
                }
                try {
                    if (getWallSignFacing(signBlock) == blockFace && isValidSign(new BlockSign(signBlock))) {
                        return true;
                    }
                }
                catch (final NullPointerException ex) {}
            }
        }
        return false;
    }
    
    @Deprecated
    public static boolean isValidSign(final ISign sign) {
        return sign.getLine(0).matches("§1\\[.*]");
    }
    
    public static boolean isValidSign(final IEssentials ess, final ISign sign) {
        if (!sign.getLine(0).matches("§1\\[.*]")) {
            return false;
        }
        final String signName = ChatColor.stripColor(sign.getLine(0)).replaceAll("[^a-zA-Z]", "");
        for (final EssentialsSign essSign : ess.getSettings().enabledSigns()) {
            if (essSign.getName().equalsIgnoreCase(signName)) {
                return true;
            }
        }
        return false;
    }
    
    private static BlockFace getWallSignFacing(final Block block) {
        if (VersionUtil.PRE_FLATTENING) {
            final Sign signMat = (Sign)block.getState().getData();
            return signMat.getFacing();
        }
        final Directional signData = (Directional)block.getState().getBlockData();
        return signData.getFacing();
    }
    
    protected final boolean onSignCreate(final SignChangeEvent event, final IEssentials ess) {
        final ISign sign = new EventSign(event);
        final User user = ess.getUser(event.getPlayer());
        if (!user.isAuthorized("essentials.signs." + this.signName.toLowerCase(Locale.ENGLISH) + ".create") && !user.isAuthorized("essentials.signs.create." + this.signName.toLowerCase(Locale.ENGLISH))) {
            return true;
        }
        sign.setLine(0, AdventureUtil.miniToLegacy(I18n.tlLiteral("signFormatFail", this.signName)));
        final SignCreateEvent signEvent = new SignCreateEvent(sign, this, user);
        ess.getServer().getPluginManager().callEvent((Event)signEvent);
        if (signEvent.isCancelled()) {
            if (ess.getSettings().isDebug()) {
                ess.getLogger().info("SignCreateEvent cancelled for sign " + signEvent.getEssentialsSign().getName());
            }
            return false;
        }
        try {
            final boolean ret = this.onSignCreate(sign, user, this.getUsername(user), ess);
            if (ret) {
                sign.setLine(0, this.getSuccessName(ess));
            }
            return ret;
        }
        catch (final ChargeException | SignException ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            this.setOwnerData(ess, user, sign);
            return true;
        }
    }
    
    public String getSuccessName(final IEssentials ess) {
        final String successName = this.getSuccessName();
        if (successName == null) {
            ess.getLogger().severe("signFormatSuccess message must use the {0} argument.");
        }
        return successName;
    }
    
    public String getSuccessName() {
        String successName = AdventureUtil.miniToLegacy(I18n.tlLiteral("signFormatSuccess", this.signName));
        if (successName.isEmpty() || !successName.contains(this.signName)) {
            successName = null;
        }
        return successName;
    }
    
    public String getTemplateName() {
        return AdventureUtil.miniToLegacy(I18n.tlLiteral("signFormatTemplate", this.signName));
    }
    
    public String getName() {
        return this.signName;
    }
    
    public String getUsername(final User user) {
        return user.getName().substring(0, Math.min(user.getName().length(), 13));
    }
    
    public void setOwner(final IEssentials ess, final User user, final ISign signProvider, final int nameIndex, final String namePrefix) {
        this.setOwnerData(ess, user, signProvider);
        signProvider.setLine(nameIndex, namePrefix + this.getUsername(user));
    }
    
    public void setOwnerData(final IEssentials ess, final User user, final ISign signProvider) {
        final SignDataProvider dataProvider = ess.provider(SignDataProvider.class);
        if (dataProvider == null) {
            return;
        }
        final org.bukkit.block.Sign sign = (org.bukkit.block.Sign)signProvider.getBlock().getState();
        dataProvider.setSignData(sign, "sign-owner", user.getUUID().toString());
    }
    
    public boolean isOwner(final IEssentials ess, final User user, final ISign signProvider, final int nameIndex, final String namePrefix) {
        final SignDataProvider dataProvider = ess.provider(SignDataProvider.class);
        final org.bukkit.block.Sign sign = (org.bukkit.block.Sign)signProvider.getBlock().getState();
        if (dataProvider == null || dataProvider.getSignData(sign, "sign-owner") == null) {
            final boolean isLegacyOwner = FormatUtil.stripFormat(signProvider.getLine(nameIndex)).equalsIgnoreCase(this.getUsername(user));
            if (dataProvider != null && isLegacyOwner) {
                dataProvider.setSignData(sign, "sign-owner", user.getUUID().toString());
            }
            return isLegacyOwner;
        }
        if (user.getUUID().toString().equals(dataProvider.getSignData(sign, "sign-owner"))) {
            signProvider.setLine(nameIndex, namePrefix + this.getUsername(user));
            return true;
        }
        return false;
    }
    
    protected final boolean onSignInteract(final Block block, final Player player, final IEssentials ess) {
        final ISign sign = new BlockSign(block);
        final User user = ess.getUser(player);
        if (user.checkSignThrottle()) {
            return false;
        }
        try {
            if (user.getBase().isDead() || (!user.isAuthorized("essentials.signs." + this.signName.toLowerCase(Locale.ENGLISH) + ".use") && !user.isAuthorized("essentials.signs.use." + this.signName.toLowerCase(Locale.ENGLISH)))) {
                return false;
            }
            final SignInteractEvent signEvent = new SignInteractEvent(sign, this, user);
            ess.getServer().getPluginManager().callEvent((Event)signEvent);
            return !signEvent.isCancelled() && this.onSignInteract(sign, user, this.getUsername(user), ess);
        }
        catch (final Exception ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            return false;
        }
    }
    
    protected final boolean onSignBreak(final Block block, final Player player, final IEssentials ess) throws MaxMoneyException {
        final ISign sign = new BlockSign(block);
        final User user = ess.getUser(player);
        try {
            if (!user.isAuthorized("essentials.signs." + this.signName.toLowerCase(Locale.ENGLISH) + ".break") && !user.isAuthorized("essentials.signs.break." + this.signName.toLowerCase(Locale.ENGLISH))) {
                return false;
            }
            final SignBreakEvent signEvent = new SignBreakEvent(sign, this, user);
            ess.getServer().getPluginManager().callEvent((Event)signEvent);
            return !signEvent.isCancelled() && this.onSignBreak(sign, user, this.getUsername(user), ess);
        }
        catch (final SignException ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            return false;
        }
    }
    
    protected boolean onSignCreate(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        return true;
    }
    
    protected boolean onSignInteract(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, ChargeException, MaxMoneyException {
        return true;
    }
    
    protected boolean onSignBreak(final ISign sign, final User player, final String username, final IEssentials ess) throws SignException, MaxMoneyException {
        return true;
    }
    
    protected final boolean onBlockPlace(final Block block, final Player player, final IEssentials ess) {
        final User user = ess.getUser(player);
        try {
            return this.onBlockPlace(block, user, this.getUsername(user), ess);
        }
        catch (final ChargeException | SignException ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            return false;
        }
    }
    
    protected final boolean onBlockInteract(final Block block, final Player player, final IEssentials ess) {
        final User user = ess.getUser(player);
        try {
            return this.onBlockInteract(block, user, this.getUsername(user), ess);
        }
        catch (final ChargeException | SignException ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            return false;
        }
    }
    
    protected final boolean onBlockBreak(final Block block, final Player player, final IEssentials ess) throws MaxMoneyException {
        final User user = ess.getUser(player);
        try {
            return this.onBlockBreak(block, user, this.getUsername(user), ess);
        }
        catch (final SignException ex) {
            this.showError(ess, user.getSource(), ex, this.signName);
            return false;
        }
    }
    
    protected boolean onBlockBreak(final Block block, final IEssentials ess) {
        return true;
    }
    
    protected boolean onBlockExplode(final Block block, final IEssentials ess) {
        return true;
    }
    
    protected boolean onBlockBurn(final Block block, final IEssentials ess) {
        return true;
    }
    
    protected boolean onBlockIgnite(final Block block, final IEssentials ess) {
        return true;
    }
    
    protected boolean onBlockPush(final Block block, final IEssentials ess) {
        return true;
    }
    
    protected boolean onBlockPlace(final Block block, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        return true;
    }
    
    protected boolean onBlockInteract(final Block block, final User player, final String username, final IEssentials ess) throws SignException, ChargeException {
        return true;
    }
    
    protected boolean onBlockBreak(final Block block, final User player, final String username, final IEssentials ess) throws SignException, MaxMoneyException {
        return true;
    }
    
    public Set<Material> getBlocks() {
        return EssentialsSign.EMPTY_SET;
    }
    
    public boolean areHeavyEventRequired() {
        return false;
    }
    
    private String getSignText(final ISign sign, final int lineNumber) {
        return sign.getLine(lineNumber).trim();
    }
    
    protected final void validateTrade(final ISign sign, final int index, final IEssentials ess) throws SignException {
        final String line = this.getSignText(sign, index);
        if (line.isEmpty()) {
            return;
        }
        final Trade trade = this.getTrade(sign, index, 0, ess);
        final BigDecimal money = trade.getMoney();
        if (money != null) {
            sign.setLine(index, NumberUtil.shortCurrency(money, ess));
        }
    }
    
    protected final void validateTrade(final ISign sign, final int amountIndex, final int itemIndex, final User player, final IEssentials ess) throws SignException {
        final String itemType = this.getSignText(sign, itemIndex);
        if (itemType.equalsIgnoreCase("exp") || itemType.equalsIgnoreCase("xp")) {
            final int amount = this.getIntegerPositive(this.getSignText(sign, amountIndex));
            sign.setLine(amountIndex, Integer.toString(amount));
            sign.setLine(itemIndex, "exp");
            return;
        }
        final Trade trade = this.getTrade(sign, amountIndex, itemIndex, player, ess);
        final ItemStack item = trade.getItemStack();
        sign.setLine(amountIndex, Integer.toString(item.getAmount()));
        sign.setLine(itemIndex, itemType);
    }
    
    protected final Trade getTrade(final ISign sign, final int amountIndex, final int itemIndex, final User player, final IEssentials ess) throws SignException {
        return this.getTrade(sign, amountIndex, itemIndex, player, false, ess);
    }
    
    protected final Trade getTrade(final ISign sign, final int amountIndex, final int itemIndex, final User player, final boolean allowId, final IEssentials ess) throws SignException {
        final String itemType = this.getSignText(sign, itemIndex);
        if (itemType.equalsIgnoreCase("exp") || itemType.equalsIgnoreCase("xp")) {
            final int amount = this.getIntegerPositive(this.getSignText(sign, amountIndex));
            return new Trade(amount, ess);
        }
        final ItemStack item = this.getItemStack(itemType, 1, allowId, ess);
        final int amount2 = Math.min(this.getIntegerPositive(this.getSignText(sign, amountIndex)), item.getType().getMaxStackSize() * player.getBase().getInventory().getSize());
        if (item.getType() == Material.AIR || amount2 < 1) {
            throw new SignException("moreThanZero", new Object[0]);
        }
        item.setAmount(amount2);
        return new Trade(item, ess);
    }
    
    protected final void validateInteger(final ISign sign, final int index) throws SignException {
        final String line = this.getSignText(sign, index);
        if (line.isEmpty()) {
            throw new SignException("emptySignLine", new Object[] { index + 1 });
        }
        final int quantity = this.getIntegerPositive(line);
        sign.setLine(index, Integer.toString(quantity));
    }
    
    protected final int getIntegerPositive(final String line) throws SignException {
        final int quantity = this.getInteger(line);
        if (quantity < 1) {
            throw new SignException("moreThanZero", new Object[0]);
        }
        return quantity;
    }
    
    protected final int getInteger(final String line) throws SignException {
        try {
            return Integer.parseInt(line);
        }
        catch (final NumberFormatException ex) {
            throw new SignException("invalidSign", new Object[0]);
        }
    }
    
    protected final ItemStack getItemStack(final String itemName, final int quantity, final IEssentials ess) throws SignException {
        return this.getItemStack(itemName, quantity, false, ess);
    }
    
    protected final ItemStack getItemStack(final String itemName, final int quantity, final boolean allowId, final IEssentials ess) throws SignException {
        if (allowId && ess.getSettings().allowOldIdSigns()) {
            final Material newMaterial = ess.getItemDb().getFromLegacy(itemName);
            if (newMaterial != null) {
                return new ItemStack(newMaterial, quantity);
            }
        }
        try {
            final ItemStack item = ess.getItemDb().get(itemName);
            item.setAmount(quantity);
            return item;
        }
        catch (final Exception ex) {
            if (ex instanceof TranslatableException) {
                final TranslatableException te = (TranslatableException)ex;
                throw new SignException(ex, te.getTlKey(), te.getArgs());
            }
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
    }
    
    protected final ItemStack getItemMeta(final ItemStack item, final String meta, final IEssentials ess) throws SignException {
        return this.getItemMeta(null, item, meta, ess);
    }
    
    protected final ItemStack getItemMeta(final CommandSource source, final ItemStack item, final String meta, final IEssentials ess) throws SignException {
        ItemStack stack = item;
        try {
            if (!meta.isEmpty()) {
                final MetaItemStack metaStack = new MetaItemStack(stack);
                final boolean allowUnsafe = ess.getSettings().allowUnsafeEnchantments();
                metaStack.addStringMeta(source, allowUnsafe, meta, ess);
                stack = metaStack.getItemStack();
            }
        }
        catch (final Exception ex) {
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
        return stack;
    }
    
    protected final BigDecimal getMoney(final String line, final IEssentials ess) throws SignException {
        final boolean isMoney = line.matches("^[^0-9-.]?[.0-9]+[^0-9-.]?$");
        return isMoney ? this.getBigDecimalPositive(line, ess) : null;
    }
    
    protected final BigDecimal getBigDecimalPositive(final String line, final IEssentials ess) throws SignException {
        final BigDecimal quantity = this.getBigDecimal(line, ess);
        if (quantity.compareTo(EssentialsSign.MINTRANSACTION) < 0) {
            throw new SignException("moreThanZero", new Object[0]);
        }
        return quantity;
    }
    
    protected final BigDecimal getBigDecimal(final String line, final IEssentials ess) throws SignException {
        try {
            return new BigDecimal(NumberUtil.sanitizeCurrencyString(line, ess));
        }
        catch (final ArithmeticException | NumberFormatException ex) {
            throw new SignException(ex, "errorWithMessage", new Object[] { ex.getMessage() });
        }
    }
    
    protected final Trade getTrade(final ISign sign, final int index, final IEssentials ess) throws SignException {
        return this.getTrade(sign, index, 1, ess);
    }
    
    protected final Trade getTrade(final ISign sign, final int index, final int decrement, final IEssentials ess) throws SignException {
        return this.getTrade(sign, index, decrement, false, ess);
    }
    
    protected final Trade getTrade(final ISign sign, final int index, final int decrement, final boolean allowId, final IEssentials ess) throws SignException {
        final String line = this.getSignText(sign, index);
        if (line.isEmpty()) {
            return new Trade(this.signName.toLowerCase(Locale.ENGLISH) + "sign", ess);
        }
        final BigDecimal money = this.getMoney(line, ess);
        if (money != null) {
            return new Trade(money, ess);
        }
        final String[] split = line.split("[ :]+", 2);
        if (split.length != 2) {
            throw new SignException("invalidCharge", new Object[0]);
        }
        final int quantity = this.getIntegerPositive(split[0]);
        final String item = split[1].toLowerCase(Locale.ENGLISH);
        if (item.equalsIgnoreCase("times")) {
            sign.setLine(index, quantity - decrement + " times");
            sign.updateSign();
            return new Trade(this.signName.toLowerCase(Locale.ENGLISH) + "sign", ess);
        }
        if (item.equalsIgnoreCase("exp") || item.equalsIgnoreCase("xp")) {
            sign.setLine(index, quantity + " exp");
            return new Trade(quantity, ess);
        }
        final ItemStack stack = this.getItemStack(item, quantity, allowId, ess);
        sign.setLine(index, quantity + " " + item);
        return new Trade(stack, ess);
    }
    
    private void showError(final IEssentials ess, final CommandSource sender, final Throwable exception, final String signName) {
        ess.showError(sender, exception, "\\ sign: " + signName);
    }
    
    static {
        MINTRANSACTION = new BigDecimal("0.01");
        EMPTY_SET = new HashSet<Material>();
    }
    
    static class EventSign implements ISign
    {
        private final transient SignChangeEvent event;
        private final transient Block block;
        private transient org.bukkit.block.Sign sign;
        
        EventSign(final SignChangeEvent event) {
            this.event = event;
            this.block = event.getBlock();
            this.sign = (org.bukkit.block.Sign)this.block.getState();
        }
        
        @Override
        public final String getLine(final int index) {
            final StringBuilder builder = new StringBuilder();
            for (final char c : this.event.getLine(index).toCharArray()) {
                if (c < '\uf700' || c > '\uf747') {
                    builder.append(c);
                }
            }
            return builder.toString();
        }
        
        @Override
        public final void setLine(final int index, final String text) {
            this.event.setLine(index, text);
            this.sign.setLine(index, text);
            this.updateSign();
        }
        
        @Override
        public Block getBlock() {
            return this.block;
        }
        
        @Override
        public void updateSign() {
            this.sign.update();
            this.sign = (org.bukkit.block.Sign)this.block.getState();
        }
    }
    
    static class BlockSign implements ISign
    {
        private final transient Block block;
        private transient org.bukkit.block.Sign sign;
        
        BlockSign(final Block block) {
            this.block = block;
            this.sign = this.getSign();
        }
        
        @Override
        public final String getLine(final int index) {
            final StringBuilder builder = new StringBuilder();
            for (final char c : this.getSign().getLine(index).toCharArray()) {
                if (c < '\uf700' || c > '\uf747') {
                    builder.append(c);
                }
            }
            return builder.toString();
        }
        
        @Override
        public final void setLine(final int index, final String text) {
            this.sign.setLine(index, text);
            this.updateSign();
        }
        
        @Override
        public final Block getBlock() {
            return this.block;
        }
        
        private org.bukkit.block.Sign getSign() {
            return (org.bukkit.block.Sign)this.block.getState();
        }
        
        @Override
        public final void updateSign() {
            this.sign.update();
            this.sign = this.getSign();
        }
    }
    
    public interface ISign
    {
        String getLine(final int index);
        
        void setLine(final int index, final String text);
        
        Block getBlock();
        
        void updateSign();
    }
}
