// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import java.io.InterruptedIOException;
import org.w3c.dom.svg.SVGDocument;
import java.util.Collections;
import java.util.LinkedList;
import org.apache.batik.util.EventDispatcher;
import java.util.List;
import org.apache.batik.bridge.DocumentLoader;
import org.apache.batik.util.HaltingThread;

public class SVGDocumentLoader extends HaltingThread
{
    protected String url;
    protected DocumentLoader loader;
    protected Exception exception;
    protected List listeners;
    static EventDispatcher.Dispatcher startedDispatcher;
    static EventDispatcher.Dispatcher completedDispatcher;
    static EventDispatcher.Dispatcher cancelledDispatcher;
    static EventDispatcher.Dispatcher failedDispatcher;
    
    public SVGDocumentLoader(final String u, final DocumentLoader l) {
        this.listeners = Collections.synchronizedList(new LinkedList<Object>());
        this.url = u;
        this.loader = l;
    }
    
    @Override
    public void run() {
        SVGDocumentLoaderEvent evt = new SVGDocumentLoaderEvent(this, null);
        try {
            this.fireEvent(SVGDocumentLoader.startedDispatcher, evt);
            if (this.isHalted()) {
                this.fireEvent(SVGDocumentLoader.cancelledDispatcher, evt);
                return;
            }
            final SVGDocument svgDocument = (SVGDocument)this.loader.loadDocument(this.url);
            if (this.isHalted()) {
                this.fireEvent(SVGDocumentLoader.cancelledDispatcher, evt);
                return;
            }
            evt = new SVGDocumentLoaderEvent(this, svgDocument);
            this.fireEvent(SVGDocumentLoader.completedDispatcher, evt);
        }
        catch (final InterruptedIOException e) {
            this.fireEvent(SVGDocumentLoader.cancelledDispatcher, evt);
        }
        catch (final Exception e2) {
            this.exception = e2;
            this.fireEvent(SVGDocumentLoader.failedDispatcher, evt);
        }
        catch (final ThreadDeath td) {
            this.exception = new Exception(td.getMessage());
            this.fireEvent(SVGDocumentLoader.failedDispatcher, evt);
            throw td;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            this.exception = new Exception(t.getMessage());
            this.fireEvent(SVGDocumentLoader.failedDispatcher, evt);
        }
    }
    
    public Exception getException() {
        return this.exception;
    }
    
    public void addSVGDocumentLoaderListener(final SVGDocumentLoaderListener l) {
        this.listeners.add(l);
    }
    
    public void removeSVGDocumentLoaderListener(final SVGDocumentLoaderListener l) {
        this.listeners.remove(l);
    }
    
    public void fireEvent(final EventDispatcher.Dispatcher dispatcher, final Object event) {
        EventDispatcher.fireEvent(dispatcher, this.listeners, event, true);
    }
    
    static {
        SVGDocumentLoader.startedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGDocumentLoaderListener)listener).documentLoadingStarted((SVGDocumentLoaderEvent)event);
            }
        };
        SVGDocumentLoader.completedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGDocumentLoaderListener)listener).documentLoadingCompleted((SVGDocumentLoaderEvent)event);
            }
        };
        SVGDocumentLoader.cancelledDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGDocumentLoaderListener)listener).documentLoadingCancelled((SVGDocumentLoaderEvent)event);
            }
        };
        SVGDocumentLoader.failedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGDocumentLoaderListener)listener).documentLoadingFailed((SVGDocumentLoaderEvent)event);
            }
        };
    }
}
