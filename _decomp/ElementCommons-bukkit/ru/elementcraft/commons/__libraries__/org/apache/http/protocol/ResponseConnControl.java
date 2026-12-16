// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.http.protocol;

import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpException;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpRequest;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpEntity;
import ru.elementcraft.commons.__libraries__.org.apache.http.Header;
import ru.elementcraft.commons.__libraries__.org.apache.http.ProtocolVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpVersion;
import ru.elementcraft.commons.__libraries__.org.apache.http.util.Args;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponse;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.ThreadingBehavior;
import ru.elementcraft.commons.__libraries__.org.apache.http.annotation.Contract;
import ru.elementcraft.commons.__libraries__.org.apache.http.HttpResponseInterceptor;

@Contract(threading = ThreadingBehavior.IMMUTABLE)
public class ResponseConnControl implements HttpResponseInterceptor
{
    @Override
    public void process(final HttpResponse response, final HttpContext context) throws HttpException, IOException {
        Args.notNull(response, "HTTP response");
        final HttpCoreContext corecontext = HttpCoreContext.adapt(context);
        final int status = response.getStatusLine().getStatusCode();
        if (status == 400 || status == 408 || status == 411 || status == 413 || status == 414 || status == 503 || status == 501) {
            response.setHeader("Connection", "Close");
            return;
        }
        final Header explicit = response.getFirstHeader("Connection");
        if (explicit != null && "Close".equalsIgnoreCase(explicit.getValue())) {
            return;
        }
        final HttpEntity entity = response.getEntity();
        if (entity != null) {
            final ProtocolVersion ver = response.getStatusLine().getProtocolVersion();
            if (entity.getContentLength() < 0L && (!entity.isChunked() || ver.lessEquals(HttpVersion.HTTP_1_0))) {
                response.setHeader("Connection", "Close");
                return;
            }
        }
        final HttpRequest request = corecontext.getRequest();
        if (request != null) {
            final Header header = request.getFirstHeader("Connection");
            if (header != null) {
                response.setHeader("Connection", header.getValue());
            }
            else if (request.getProtocolVersion().lessEquals(HttpVersion.HTTP_1_0)) {
                response.setHeader("Connection", "Close");
            }
        }
    }
}
