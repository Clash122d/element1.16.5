// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.coin.executor;

import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class CoinInfoCommand extends AutowiredExecutor
{
    private static CoinExchangeService coinExchangeService;
    
    public void onExecute(final String playerName) {
        CoinInfoCommand.coinExchangeService.getCoins(playerName).thenAccept(coins -> {
            if (coins <= 0) {
                this.sender().sendMessage((Component)Component.text("\u0423 \u0438\u0433\u0440\u043e\u043a\u0430 %s \u043d\u0435\u0442 \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u043e\u0432".formatted(playerName)));
            }
            else {
                this.sender().sendMessage((Component)Component.text("\u0411\u0430\u043b\u0430\u043d\u0441: %s \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u043e\u0432".formatted(coins)));
            }
        });
    }
}
