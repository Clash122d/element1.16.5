// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.command.coin.executor;

import net.kyori.adventure.text.Component;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.service.CoinExchangeService;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class CoinTakeCommand extends AutowiredExecutor
{
    private static CoinExchangeService coinExchangeService;
    
    public void onExecute(final String playerName, final Integer amount) {
        CoinTakeCommand.coinExchangeService.takeCoins(playerName, amount).thenAccept(isTaken -> {
            if (!isTaken) {
                this.sender().sendMessage((Component)Component.text("\u041d\u0435 \u0443\u0434\u0430\u043b\u043e\u0441\u044c \u0441\u043f\u0438\u0441\u0430\u0442\u044c \u0431\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u044b \u0443 \u0438\u0433\u0440\u043e\u043a\u0430 %s".formatted(playerName)));
            }
            else {
                this.sender().sendMessage((Component)Component.text("\u0411\u0438\u0440\u0436\u0430-\u043a\u043e\u0438\u043d\u044b \u0443\u0441\u043f\u0435\u0448\u043d\u043e \u0441\u043f\u0438\u0441\u0430\u043d\u044b!"));
            }
        });
    }
}
