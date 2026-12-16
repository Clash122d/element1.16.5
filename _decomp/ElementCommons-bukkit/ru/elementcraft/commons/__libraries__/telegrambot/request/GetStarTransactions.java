// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.request;

import ru.elementcraft.commons.__libraries__.telegrambot.response.GetStarTransactionsResponse;

public class GetStarTransactions extends BaseRequest<GetStarTransactions, GetStarTransactionsResponse>
{
    public GetStarTransactions() {
        super(GetStarTransactionsResponse.class);
    }
    
    public GetStarTransactions offset(final Integer offset) {
        this.add("offset", offset);
        return this;
    }
    
    public GetStarTransactions limit(final Integer limit) {
        this.add("limit", limit);
        return this;
    }
}
