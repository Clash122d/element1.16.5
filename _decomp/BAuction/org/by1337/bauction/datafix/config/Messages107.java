// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.datafix.config;

import org.bukkit.configuration.InvalidConfigurationException;
import java.io.IOException;
import java.util.Map;
import org.by1337.blib.configuration.YamlConfig;
import java.io.File;
import org.by1337.bauction.Main;

public class Messages107
{
    public void update() throws IOException, InvalidConfigurationException {
        final File messages = new File(String.valueOf(Main.getInstance().getDataFolder()) + "/message.yml");
        if (!messages.exists()) {
            return;
        }
        final Map<String, String> map = MessagesUpdater.getMessagesFromPlugin();
        final YamlConfig config = new YamlConfig(messages);
        map.put("successful_loading", config.getContext().getAsString("successful_loading", (String)map.get("successful_loading")));
        map.put("plugin_reload", config.getContext().getAsString("plugin_reload", (String)map.get("successful_loading")));
        map.put("must_be_player", config.getContext().getAsString("must_be_player", (String)map.get("plugin_reload")));
        map.put("item_in_hand_required", config.getContext().getAsString("item_in_hand_required", (String)map.get("must_be_player")));
        map.put("price_tag", config.getContext().getAsString("price_tag", (String)map.get("item_in_hand_required")));
        map.put("quantity_tag", config.getContext().getAsString("quantity_tag", (String)map.get("price_tag")));
        map.put("sale_time_tag", config.getContext().getAsString("sale_time_tag", (String)map.get("quantity_tag")));
        map.put("successful_listing", config.getContext().getAsString("successful_listing", (String)map.get("sale_time_tag")));
        map.put("cannot_trade_air", config.getContext().getAsString("cannot_trade_air", (String)map.get("successful_listing")));
        map.put("successful_single_listing", config.getContext().getAsString("successful_single_listing", (String)map.get("cannot_trade_air")));
        map.put("tags_required", config.getContext().getAsString("tags_required", (String)map.get("successful_single_listing")));
        map.put("start_entering_item_name", config.getContext().getAsString("start_entering_item_name", (String)map.get("tags_required")));
        map.put("auction_item_limit_reached", config.getContext().getAsString("auction_item_limit_reached", (String)map.get("start_entering_item_name")));
        map.put("error_occurred", config.getContext().getAsString("error_occurred", (String)map.get("auction_item_limit_reached")));
        map.put("not_item_owner", config.getContext().getAsString("not_item_owner", (String)map.get("error_occurred")));
        map.put("item_already_sold_or_removed", config.getContext().getAsString("item_already_sold_or_removed", (String)map.get("not_item_owner")));
        map.put("item_not_found", config.getContext().getAsString("item_not_found", (String)map.get("item_already_sold_or_removed")));
        map.put("item_owner", config.getContext().getAsString("item_owner", (String)map.get("item_not_found")));
        map.put("quantity_limit_exceeded", config.getContext().getAsString("quantity_limit_exceeded", (String)map.get("item_owner")));
        map.put("successful_item_retrieval", config.getContext().getAsString("successful_item_retrieval", (String)map.get("quantity_limit_exceeded")));
        map.put("insufficient_balance", config.getContext().getAsString("insufficient_balance", (String)map.get("successful_item_retrieval")));
        map.put("item_sold_to_buyer", config.getContext().getAsString("item_sold_to_buyer", (String)map.get("insufficient_balance")));
        map.put("successful_purchase", config.getContext().getAsString("successful_purchase", (String)map.get("item_sold_to_buyer")));
        map.put("something_went_wrong", config.getContext().getAsString("something_went_wrong", (String)map.get("successful_purchase")));
        map.put("price_not_specified", config.getContext().getAsString("price_not_specified", (String)map.get("something_went_wrong")));
        map.put("insufficient_balance_for_purchase", config.getContext().getAsString("insufficient_balance_for_purchase", (String)map.get("price_not_specified")));
        map.put("item_no_longer_exists", config.getContext().getAsString("item_no_longer_exists", (String)map.get("insufficient_balance_for_purchase")));
        map.put("has_no_external_time", config.getContext().getAsString("has_no_external_time", (String)map.get("item_no_longer_exists")));
        config.getContext().set("successful_loading", (Object)null);
        config.getContext().set("plugin_reload", (Object)null);
        config.getContext().set("must_be_player", (Object)null);
        config.getContext().set("item_in_hand_required", (Object)null);
        config.getContext().set("price_tag", (Object)null);
        config.getContext().set("quantity_tag", (Object)null);
        config.getContext().set("sale_time_tag", (Object)null);
        config.getContext().set("successful_listing", (Object)null);
        config.getContext().set("cannot_trade_air", (Object)null);
        config.getContext().set("successful_single_listing", (Object)null);
        config.getContext().set("tags_required", (Object)null);
        config.getContext().set("start_entering_item_name", (Object)null);
        config.getContext().set("auction_item_limit_reached", (Object)null);
        config.getContext().set("error_occurred", (Object)null);
        config.getContext().set("not_item_owner", (Object)null);
        config.getContext().set("item_already_sold_or_removed", (Object)null);
        config.getContext().set("item_not_found", (Object)null);
        config.getContext().set("item_owner", (Object)null);
        config.getContext().set("quantity_limit_exceeded", (Object)null);
        config.getContext().set("successful_item_retrieval", (Object)null);
        config.getContext().set("insufficient_balance", (Object)null);
        config.getContext().set("item_sold_to_buyer", (Object)null);
        config.getContext().set("successful_purchase", (Object)null);
        config.getContext().set("something_went_wrong", (Object)null);
        config.getContext().set("price_not_specified", (Object)null);
        config.getContext().set("insufficient_balance_for_purchase", (Object)null);
        config.getContext().set("item_no_longer_exists", (Object)null);
        config.getContext().set("has_no_external_time", (Object)null);
        config.getContext().set("messages", (Object)map);
        config.save();
    }
}
