// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.asynchttpclient.webdav;

import java.net.SocketAddress;
import org.slf4j.LoggerFactory;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.Response;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.netty.NettyResponse;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.w3c.dom.Element;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import org.xml.sax.SAXException;
import org.w3c.dom.Document;
import java.io.InputStream;
import java.util.Collections;
import java.util.ArrayList;
import io.netty.handler.codec.http.HttpHeaders;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseStatus;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.HttpResponseBodyPart;
import java.util.List;
import javax.xml.parsers.DocumentBuilderFactory;
import org.slf4j.Logger;
import ru.elementcraft.commons.__libraries__.org.asynchttpclient.AsyncHandler;

public abstract class WebDavCompletionHandlerBase<T> implements AsyncHandler<T>
{
    private static final Logger LOGGER;
    private static final DocumentBuilderFactory DOCUMENT_BUILDER_FACTORY;
    private final List<HttpResponseBodyPart> bodyParts;
    private HttpResponseStatus status;
    private HttpHeaders headers;
    
    public WebDavCompletionHandlerBase() {
        this.bodyParts = Collections.synchronizedList(new ArrayList<HttpResponseBodyPart>());
    }
    
    @Override
    public final State onBodyPartReceived(final HttpResponseBodyPart content) {
        this.bodyParts.add(content);
        return State.CONTINUE;
    }
    
    @Override
    public final State onStatusReceived(final HttpResponseStatus status) {
        this.status = status;
        return State.CONTINUE;
    }
    
    @Override
    public final State onHeadersReceived(final HttpHeaders headers) {
        this.headers = headers;
        return State.CONTINUE;
    }
    
    private Document readXMLResponse(final InputStream stream) {
        Document document;
        try {
            document = WebDavCompletionHandlerBase.DOCUMENT_BUILDER_FACTORY.newDocumentBuilder().parse(stream);
            this.parse(document);
        }
        catch (final SAXException | IOException | ParserConfigurationException e) {
            WebDavCompletionHandlerBase.LOGGER.error(e.getMessage(), (Throwable)e);
            throw new RuntimeException(e);
        }
        return document;
    }
    
    private void parse(final Document document) {
        final Element element = document.getDocumentElement();
        final NodeList statusNode = element.getElementsByTagName("status");
        for (int i = 0; i < statusNode.getLength(); ++i) {
            final Node node = statusNode.item(i);
            final String value = node.getFirstChild().getNodeValue();
            final int statusCode = Integer.parseInt(value.substring(value.indexOf(" "), value.lastIndexOf(" ")).trim());
            final String statusText = value.substring(value.lastIndexOf(" "));
            this.status = new HttpStatusWrapper(this.status, statusText, statusCode);
        }
    }
    
    @Override
    public final T onCompleted() throws Exception {
        if (this.status != null) {
            Document document = null;
            if (this.status.getStatusCode() == 207) {
                document = this.readXMLResponse(new NettyResponse(this.status, this.headers, this.bodyParts).getResponseBodyAsStream());
            }
            return this.onCompleted(new WebDavResponse(new NettyResponse(this.status, this.headers, this.bodyParts), document));
        }
        throw new IllegalStateException("Status is null");
    }
    
    @Override
    public void onThrowable(final Throwable t) {
        WebDavCompletionHandlerBase.LOGGER.debug(t.getMessage(), t);
    }
    
    public abstract T onCompleted(final WebDavResponse p0) throws Exception;
    
    static {
        LOGGER = LoggerFactory.getLogger((Class)WebDavCompletionHandlerBase.class);
        DOCUMENT_BUILDER_FACTORY = DocumentBuilderFactory.newInstance();
        if (Boolean.getBoolean("ru.elementcraft.commons.__libraries__.org.asynchttpclient.webdav.enableDtd")) {
            try {
                WebDavCompletionHandlerBase.DOCUMENT_BUILDER_FACTORY.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            }
            catch (final ParserConfigurationException e) {
                WebDavCompletionHandlerBase.LOGGER.error("Failed to disable doctype declaration");
                throw new ExceptionInInitializerError(e);
            }
        }
    }
    
    private static class HttpStatusWrapper extends HttpResponseStatus
    {
        private final HttpResponseStatus wrapped;
        private final String statusText;
        private final int statusCode;
        
        HttpStatusWrapper(final HttpResponseStatus wrapper, final String statusText, final int statusCode) {
            super(wrapper.getUri());
            this.wrapped = wrapper;
            this.statusText = statusText;
            this.statusCode = statusCode;
        }
        
        @Override
        public int getStatusCode() {
            return (this.statusText == null) ? this.wrapped.getStatusCode() : this.statusCode;
        }
        
        @Override
        public String getStatusText() {
            return (this.statusText == null) ? this.wrapped.getStatusText() : this.statusText;
        }
        
        @Override
        public String getProtocolName() {
            return this.wrapped.getProtocolName();
        }
        
        @Override
        public int getProtocolMajorVersion() {
            return this.wrapped.getProtocolMajorVersion();
        }
        
        @Override
        public int getProtocolMinorVersion() {
            return this.wrapped.getProtocolMinorVersion();
        }
        
        @Override
        public String getProtocolText() {
            return this.wrapped.getStatusText();
        }
        
        @Override
        public SocketAddress getRemoteAddress() {
            return this.wrapped.getRemoteAddress();
        }
        
        @Override
        public SocketAddress getLocalAddress() {
            return this.wrapped.getLocalAddress();
        }
    }
}
