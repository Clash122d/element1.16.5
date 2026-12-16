// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.messaging.reqresp;

import me.lucko.helper.promise.Promise;
import me.lucko.helper.terminable.Terminable;

public interface ReqRespChannel<Req, Resp> extends Terminable
{
    Promise<Resp> request(final Req p0);
    
    void responseHandler(final ResponseHandler<Req, Resp> p0);
    
    void asyncResponseHandler(final AsyncResponseHandler<Req, Resp> p0);
    
    public interface AsyncResponseHandler<Req, Resp>
    {
        Promise<Resp> response(final Req p0);
    }
    
    public interface ResponseHandler<Req, Resp>
    {
        Resp response(final Req p0);
    }
}
