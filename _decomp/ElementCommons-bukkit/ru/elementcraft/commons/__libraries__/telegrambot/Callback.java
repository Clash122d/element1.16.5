// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.telegrambot.response.BaseResponse;
import ru.elementcraft.commons.__libraries__.telegrambot.request.BaseRequest;

public interface Callback<T extends BaseRequest<T, R>, R extends BaseResponse>
{
    void onResponse(final T p0, final R p1);
    
    void onFailure(final T p0, final IOException p1);
}
