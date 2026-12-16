// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.svg;

import org.apache.batik.bridge.BridgeException;
import org.apache.batik.bridge.InterruptedBridgeException;
import org.w3c.dom.Document;
import org.apache.batik.bridge.GVTBuilder;
import org.apache.batik.bridge.DynamicGVTBuilder;
import org.apache.batik.gvt.GraphicsNode;
import java.util.Collections;
import java.util.LinkedList;
import org.apache.batik.util.EventDispatcher;
import java.util.List;
import org.apache.batik.bridge.BridgeContext;
import org.w3c.dom.svg.SVGDocument;
import org.apache.batik.util.HaltingThread;

public class GVTTreeBuilder extends HaltingThread
{
    protected SVGDocument svgDocument;
    protected BridgeContext bridgeContext;
    protected List listeners;
    protected Exception exception;
    static EventDispatcher.Dispatcher startedDispatcher;
    static EventDispatcher.Dispatcher completedDispatcher;
    static EventDispatcher.Dispatcher cancelledDispatcher;
    static EventDispatcher.Dispatcher failedDispatcher;
    
    public GVTTreeBuilder(final SVGDocument doc, final BridgeContext bc) {
        this.listeners = Collections.synchronizedList(new LinkedList<Object>());
        this.svgDocument = doc;
        this.bridgeContext = bc;
    }
    
    @Override
    public void run() {
        GVTTreeBuilderEvent ev = new GVTTreeBuilderEvent(this, null);
        try {
            this.fireEvent(GVTTreeBuilder.startedDispatcher, ev);
            if (this.isHalted()) {
                this.fireEvent(GVTTreeBuilder.cancelledDispatcher, ev);
                return;
            }
            GVTBuilder builder = null;
            if (this.bridgeContext.isDynamic()) {
                builder = new DynamicGVTBuilder();
            }
            else {
                builder = new GVTBuilder();
            }
            final GraphicsNode gvtRoot = builder.build(this.bridgeContext, this.svgDocument);
            if (this.isHalted()) {
                this.fireEvent(GVTTreeBuilder.cancelledDispatcher, ev);
                return;
            }
            ev = new GVTTreeBuilderEvent(this, gvtRoot);
            this.fireEvent(GVTTreeBuilder.completedDispatcher, ev);
        }
        catch (final InterruptedBridgeException e) {
            this.fireEvent(GVTTreeBuilder.cancelledDispatcher, ev);
        }
        catch (final BridgeException e2) {
            this.exception = e2;
            ev = new GVTTreeBuilderEvent(this, e2.getGraphicsNode());
            this.fireEvent(GVTTreeBuilder.failedDispatcher, ev);
        }
        catch (final Exception e3) {
            this.exception = e3;
            this.fireEvent(GVTTreeBuilder.failedDispatcher, ev);
        }
        catch (final ThreadDeath td) {
            this.exception = new Exception(td.getMessage());
            this.fireEvent(GVTTreeBuilder.failedDispatcher, ev);
            throw td;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            this.exception = new Exception(t.getMessage());
            this.fireEvent(GVTTreeBuilder.failedDispatcher, ev);
        }
    }
    
    public Exception getException() {
        return this.exception;
    }
    
    public void addGVTTreeBuilderListener(final GVTTreeBuilderListener l) {
        this.listeners.add(l);
    }
    
    public void removeGVTTreeBuilderListener(final GVTTreeBuilderListener l) {
        this.listeners.remove(l);
    }
    
    public void fireEvent(final EventDispatcher.Dispatcher dispatcher, final Object event) {
        EventDispatcher.fireEvent(dispatcher, this.listeners, event, true);
    }
    
    static {
        GVTTreeBuilder.startedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeBuilderListener)listener).gvtBuildStarted((GVTTreeBuilderEvent)event);
            }
        };
        GVTTreeBuilder.completedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeBuilderListener)listener).gvtBuildCompleted((GVTTreeBuilderEvent)event);
            }
        };
        GVTTreeBuilder.cancelledDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeBuilderListener)listener).gvtBuildCancelled((GVTTreeBuilderEvent)event);
            }
        };
        GVTTreeBuilder.failedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeBuilderListener)listener).gvtBuildFailed((GVTTreeBuilderEvent)event);
            }
        };
    }
}
