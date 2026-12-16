// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.stars.StarTransactions;

public class GetStarTransactionsResponse extends BaseResponse
{
    private StarTransactions result;
    
    public StarTransactions result() {
        return this.result;
    }
    
    @Override
    public String toString() {
        return "GetStarTransactionsResponse{result=" + Objects.toString(this.result) + '}';
    }
}
