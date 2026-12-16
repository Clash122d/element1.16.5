// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service;

import ru.cwcode.tkach.locale.Placeholders;
import java.util.Arrays;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.cwutils.numbers.NumbersUtils;
import java.util.regex.Pattern;
import java.util.stream.Stream;
import java.util.List;
import net.luckperms.api.model.user.User;
import java.util.function.Predicate;
import java.util.regex.Matcher;
import java.util.Objects;
import java.util.function.Function;
import net.luckperms.api.node.types.PermissionNode;
import net.luckperms.api.node.NodeType;
import net.luckperms.api.node.types.InheritanceNode;
import java.util.Comparator;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupUserSellsDonateIngredient;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupSellDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.GroupDonate;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.GroupBuyDonateIngredient;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.data.Order;
import net.luckperms.api.LuckPerms;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.DonateRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.GeneralConfig;
import lombok.Generated;
import java.util.logging.Logger;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class GroupDonateService
{
    @Generated
    private static final Logger log;
    private GeneralConfig generalConfig;
    private DonateRepository donateRepository;
    private LuckPerms luckPerms;
    
    private GroupDonateService() {
    }
    
    public GroupBuyDonateIngredient getGroupBuyDonateIngredient(final Order order) {
        final String playerName = order.getPlayerName();
        final String recipientName = order.getRecipientName();
        final int coinsPrice = order.getDonate().calculateCoinsPrice(recipientName, order.getParams());
        final int moneyCost = order.getMoneyOffered();
        return new GroupBuyDonateIngredient(order, playerName, recipientName, coinsPrice, moneyCost);
    }
    
    public GroupSellDonateIngredient getGroupSellDonateIngredient(final GroupDonate groupDonate, final String playerName) {
        final int coinsPrice = groupDonate.calculateCoinsPrice(playerName, new String[0]);
        final int moneyCost = coinsPrice * this.generalConfig.getMoneyPerCoin();
        final Map<Integer, Integer> variants = new LinkedHashMap<Integer, Integer>();
        for (final Map.Entry<Integer, Integer> entry : groupDonate.getVariants().entrySet()) {
            final String time = String.valueOf(entry.getKey());
            final int price = groupDonate.calculateCoinsPrice(playerName, time);
            variants.put(entry.getKey(), price);
        }
        return new GroupSellDonateIngredient(groupDonate, coinsPrice, moneyCost, variants);
    }
    
    public GroupUserSellsDonateIngredient getGroupUserSellsDonateIngredient(final Order order) {
        final String playerName = order.getPlayerName();
        final String recipientName = order.getRecipientName();
        final int coinsPrice = order.getDonate().calculateCoinsPrice(recipientName, order.getParams());
        final int moneyOffered = order.getMoneyOffered();
        return new GroupUserSellsDonateIngredient(order, playerName, recipientName, coinsPrice, moneyOffered);
    }
    
    public int calculateCoinsPrice(final GroupDonate groupDonate, final String recipientName, final String[] params) {
        final String group = groupDonate.getGroup();
        final int coinsPrice = groupDonate.getCoinsPrice(recipientName, params);
        int discount = 0;
        final User user = this.luckPerms.getUserManager().getUser(recipientName);
        if (user == null) {
            GroupDonateService.log.severe("calculating coins price error: luckperms user %s not found".formatted(recipientName));
            return coinsPrice;
        }
        final List<GroupDonate> donates = this.donateRepository.getDonates(GroupDonate.class).stream().sorted(Comparator.comparingInt(GroupDonate::getPriority).reversed()).toList();
        for (final GroupDonate currentDonate : donates) {
            final InheritanceNode currentGroupNode = user.getNodes(NodeType.INHERITANCE).stream().filter(node -> node.getGroupName().equalsIgnoreCase(currentDonate.getGroup())).findFirst().orElse(null);
            if (currentGroupNode == null) {
                continue;
            }
            if (currentDonate.getPriority() > groupDonate.getPriority()) {
                return 0;
            }
            if (!currentGroupNode.hasExpiry()) {
                final int price = currentDonate.getCoinsPrice();
                if (discount < price) {
                    discount = price;
                    break;
                }
                break;
            }
            else {
                final Stream map = user.getNodes(NodeType.PERMISSION).stream().map(PermissionNode::getPermission);
                final Pattern donatePattern = this.generalConfig.getDonatePattern();
                Objects.requireNonNull(donatePattern);
                final int time = map.map(donatePattern::matcher).filter(Matcher::matches).filter(m -> m.group(2).equalsIgnoreCase(group)).mapToInt(m -> Integer.parseInt(m.group(1))).findFirst().orElse(0);
                final int price2 = currentDonate.getCoinsPrice(recipientName, time);
                if (discount >= price2) {
                    continue;
                }
                discount = price2;
            }
        }
        return Math.max(coinsPrice - discount, 0);
    }
    
    public int getCoinsPrice(final GroupDonate groupDonate, final String recipientName, final String[] params) {
        if (params.length != 1) {
            return groupDonate.getCoinsPrice();
        }
        if (!NumbersUtils.isInteger(params[0])) {
            return groupDonate.getCoinsPrice();
        }
        final int time = Integer.parseInt(params[0]);
        return groupDonate.getCoinsPrice(recipientName, time);
    }
    
    public List<String> getCommands(final GroupDonate groupDonate, final String recipientName, final String[] params) {
        final String group = groupDonate.getGroup();
        final Placeholders placeholders = Placeholder.add("recipient", recipientName).add("group", group);
        final boolean isForever = params.length != 1 || !NumbersUtils.isInteger(params[0]);
        if (isForever) {
            return Arrays.asList(groupDonate.getCommand().getLegacySection(placeholders).split(";"));
        }
        final int time = Integer.parseInt(params[0]);
        placeholders.add("group", group).add("time", time);
        return Arrays.asList(groupDonate.getTimedCommand().getLegacySection(placeholders).split(";"));
    }
    
    static {
        log = Logger.getLogger(GroupDonateService.class.getName());
    }
}
