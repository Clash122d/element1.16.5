// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.apache.batik.bridge.InterruptedBridgeException;
import java.util.Collections;
import java.util.LinkedList;
import org.apache.batik.util.EventDispatcher;
import java.util.List;
import org.apache.batik.bridge.UpdateManager;
import org.apache.batik.bridge.BridgeContext;
import org.apache.batik.gvt.GraphicsNode;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.util.HaltingThread;

public class SVGLoadEventDispatcher extends HaltingThread
{
    protected SVGDocument svgDocument;
    protected GraphicsNode root;
    protected BridgeContext bridgeContext;
    protected UpdateManager updateManager;
    protected List listeners;
    protected Exception exception;
    static EventDispatcher.Dispatcher startedDispatcher;
    static EventDispatcher.Dispatcher completedDispatcher;
    static EventDispatcher.Dispatcher cancelledDispatcher;
    static EventDispatcher.Dispatcher failedDispatcher;
    
    public SVGLoadEventDispatcher(final GraphicsNode gn, final SVGDocument doc, final BridgeContext bc, final UpdateManager um) {
        this.listeners = Collections.synchronizedList(new LinkedList<Object>());
        this.svgDocument = doc;
        this.root = gn;
        this.bridgeContext = bc;
        this.updateManager = um;
    }
    
    @Override
    public void run() {
        final SVGLoadEventDispatcherEvent ev = new SVGLoadEventDispatcherEvent(this, this.root);
        try {
            this.fireEvent(SVGLoadEventDispatcher.startedDispatcher, ev);
            if (this.isHalted()) {
                this.fireEvent(SVGLoadEventDispatcher.cancelledDispatcher, ev);
                return;
            }
            this.updateManager.dispatchSVGLoadEvent();
            if (this.isHalted()) {
                this.fireEvent(SVGLoadEventDispatcher.cancelledDispatcher, ev);
                return;
            }
            this.fireEvent(SVGLoadEventDispatcher.completedDispatcher, ev);
        }
        catch (final InterruptedException e) {
            this.fireEvent(SVGLoadEventDispatcher.cancelledDispatcher, ev);
        }
        catch (final InterruptedBridgeException e2) {
            this.fireEvent(SVGLoadEventDispatcher.cancelledDispatcher, ev);
        }
        catch (final Exception e3) {
            this.exception = e3;
            this.fireEvent(SVGLoadEventDispatcher.failedDispatcher, ev);
        }
        catch (final ThreadDeath td) {
            this.exception = new Exception(td.getMessage());
            this.fireEvent(SVGLoadEventDispatcher.failedDispatcher, ev);
            throw td;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            this.exception = new Exception(t.getMessage());
            this.fireEvent(SVGLoadEventDispatcher.failedDispatcher, ev);
        }
    }
    
    public UpdateManager getUpdateManager() {
        return this.updateManager;
    }
    
    public Exception getException() {
        return this.exception;
    }
    
    public void addSVGLoadEventDispatcherListener(final SVGLoadEventDispatcherListener l) {
        this.listeners.add(l);
    }
    
    public void removeSVGLoadEventDispatcherListener(final SVGLoadEventDispatcherListener l) {
        this.listeners.remove(l);
    }
    
    public void fireEvent(final EventDispatcher.Dispatcher dispatcher, final Object event) {
        EventDispatcher.fireEvent(dispatcher, this.listeners, event, true);
    }
    
    static {
        SVGLoadEventDispatcher.startedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGLoadEventDispatcherListener)listener).svgLoadEventDispatchStarted((SVGLoadEventDispatcherEvent)event);
            }
        };
        SVGLoadEventDispatcher.completedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGLoadEventDispatcherListener)listener).svgLoadEventDispatchCompleted((SVGLoadEventDispatcherEvent)event);
            }
        };
        SVGLoadEventDispatcher.cancelledDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGLoadEventDispatcherListener)listener).svgLoadEventDispatchCancelled((SVGLoadEventDispatcherEvent)event);
            }
        };
        SVGLoadEventDispatcher.failedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((SVGLoadEventDispatcherListener)listener).svgLoadEventDispatchFailed((SVGLoadEventDispatcherEvent)event);
            }
        };
    }
}
