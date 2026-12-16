// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.telegrambot.response;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.telegrambot.model.business.BusinessConnection;

public class GetBusinessConnectionResponse extends BaseResponse
{
    private BusinessConnection result;
    
    public BusinessConnection businessConnection() {
        return this.result;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof GetBusinessConnectionResponse)) {
            return false;
        }
        final GetBusinessConnectionResponse that = (GetBusinessConnectionResponse)o;
        return Objects.equals(this.result, that.result);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.result);
    }
    
    @Override
    public String toString() {
        return "GetBusinessConnectionResponse{result=" + this.result + '}';
    }
}
