// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange;

import lombok.Generated;
import java.util.Optional;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.UserSellsMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.SellMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.BuyMenuService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.GroupDonateService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.OrderService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql.OrderExchangeSqlService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.sql.CoinExchangeSqlService;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.DonateRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.repository.CategoryMenuRepository;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.UserSellsMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.SellMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.BuyMenuConfig;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu.ExchangeMenuConfig;

public final class ElementDonationExchangeAPI
{
    private static ElementDonationExchange elementDonationExchange;
    private static ExchangeMenuConfig exchangeMenuConfig;
    private static BuyMenuConfig buyMenuConfig;
    private static SellMenuConfig sellMenuConfig;
    private static UserSellsMenuConfig userSellsMenuConfig;
    private static CategoryMenuRepository categoryMenuRepository;
    private static DonateRepository donateRepository;
    private static CoinExchangeSqlService coinExchangeSqlService;
    private static OrderExchangeSqlService orderExchangeSqlService;
    private static OrderService orderService;
    private static CoinExchangeService coinExchangeService;
    private static GroupDonateService groupDonateService;
    private static BuyMenuService buyMenuService;
    private static SellMenuService sellMenuService;
    private static UserSellsMenuService userSellsMenuService;
    
    public static <T> Optional<T> getProvider(final Class<T> component) {
        return ElementDonationExchangeAPI.elementDonationExchange.getDiApplication().get((Class)component);
    }
    
    @Generated
    private ElementDonationExchangeAPI() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }
    
    @Generated
    public static ExchangeMenuConfig getExchangeMenuConfig() {
        return ElementDonationExchangeAPI.exchangeMenuConfig;
    }
    
    @Generated
    public static BuyMenuConfig getBuyMenuConfig() {
        return ElementDonationExchangeAPI.buyMenuConfig;
    }
    
    @Generated
    public static SellMenuConfig getSellMenuConfig() {
        return ElementDonationExchangeAPI.sellMenuConfig;
    }
    
    @Generated
    public static UserSellsMenuConfig getUserSellsMenuConfig() {
        return ElementDonationExchangeAPI.userSellsMenuConfig;
    }
    
    @Generated
    public static CategoryMenuRepository getCategoryMenuRepository() {
        return ElementDonationExchangeAPI.categoryMenuRepository;
    }
    
    @Generated
    public static DonateRepository getDonateRepository() {
        return ElementDonationExchangeAPI.donateRepository;
    }
    
    @Generated
    public static CoinExchangeSqlService getCoinExchangeSqlService() {
        return ElementDonationExchangeAPI.coinExchangeSqlService;
    }
    
    @Generated
    public static OrderExchangeSqlService getOrderExchangeSqlService() {
        return ElementDonationExchangeAPI.orderExchangeSqlService;
    }
    
    @Generated
    public static OrderService getOrderService() {
        return ElementDonationExchangeAPI.orderService;
    }
    
    @Generated
    public static CoinExchangeService getCoinExchangeService() {
        return ElementDonationExchangeAPI.coinExchangeService;
    }
    
    @Generated
    public static GroupDonateService getGroupDonateService() {
        return ElementDonationExchangeAPI.groupDonateService;
    }
    
    @Generated
    public static BuyMenuService getBuyMenuService() {
        return ElementDonationExchangeAPI.buyMenuService;
    }
    
    @Generated
    public static SellMenuService getSellMenuService() {
        return ElementDonationExchangeAPI.sellMenuService;
    }
    
    @Generated
    public static UserSellsMenuService getUserSellsMenuService() {
        return ElementDonationExchangeAPI.userSellsMenuService;
    }
}
