// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.swing.gvt;

import org.apache.batik.bridge.InterruptedBridgeException;
import java.awt.image.BufferedImage;
import java.util.Collections;
import java.util.LinkedList;
import org.apache.batik.util.EventDispatcher;
import java.util.List;
import java.awt.geom.AffineTransform;
import java.awt.Shape;
import org.apache.batik.gvt.renderer.ImageRenderer;
import org.apache.batik.util.HaltingThread;

public class GVTTreeRenderer extends HaltingThread
{
    protected ImageRenderer renderer;
    protected Shape areaOfInterest;
    protected int width;
    protected int height;
    protected AffineTransform user2DeviceTransform;
    protected boolean doubleBuffering;
    protected List listeners;
    static EventDispatcher.Dispatcher prepareDispatcher;
    static EventDispatcher.Dispatcher startedDispatcher;
    static EventDispatcher.Dispatcher cancelledDispatcher;
    static EventDispatcher.Dispatcher completedDispatcher;
    static EventDispatcher.Dispatcher failedDispatcher;
    
    public GVTTreeRenderer(final ImageRenderer r, final AffineTransform usr2dev, final boolean dbuffer, final Shape aoi, final int width, final int height) {
        this.listeners = Collections.synchronizedList(new LinkedList<Object>());
        this.renderer = r;
        this.areaOfInterest = aoi;
        this.user2DeviceTransform = usr2dev;
        this.doubleBuffering = dbuffer;
        this.width = width;
        this.height = height;
    }
    
    @Override
    public void run() {
        GVTTreeRendererEvent ev = new GVTTreeRendererEvent(this, null);
        try {
            this.fireEvent(GVTTreeRenderer.prepareDispatcher, ev);
            this.renderer.setTransform(this.user2DeviceTransform);
            this.renderer.setDoubleBuffered(this.doubleBuffering);
            this.renderer.updateOffScreen(this.width, this.height);
            this.renderer.clearOffScreen();
            if (this.isHalted()) {
                this.fireEvent(GVTTreeRenderer.cancelledDispatcher, ev);
                return;
            }
            ev = new GVTTreeRendererEvent(this, this.renderer.getOffScreen());
            this.fireEvent(GVTTreeRenderer.startedDispatcher, ev);
            if (this.isHalted()) {
                this.fireEvent(GVTTreeRenderer.cancelledDispatcher, ev);
                return;
            }
            this.renderer.repaint(this.areaOfInterest);
            if (this.isHalted()) {
                this.fireEvent(GVTTreeRenderer.cancelledDispatcher, ev);
                return;
            }
            ev = new GVTTreeRendererEvent(this, this.renderer.getOffScreen());
            this.fireEvent(GVTTreeRenderer.completedDispatcher, ev);
        }
        catch (final NoClassDefFoundError e) {}
        catch (final InterruptedBridgeException e2) {
            this.fireEvent(GVTTreeRenderer.cancelledDispatcher, ev);
        }
        catch (final ThreadDeath td) {
            this.fireEvent(GVTTreeRenderer.failedDispatcher, ev);
            throw td;
        }
        catch (final Throwable t) {
            t.printStackTrace();
            this.fireEvent(GVTTreeRenderer.failedDispatcher, ev);
        }
    }
    
    public void fireEvent(final EventDispatcher.Dispatcher dispatcher, final Object event) {
        EventDispatcher.fireEvent(dispatcher, this.listeners, event, true);
    }
    
    public void addGVTTreeRendererListener(final GVTTreeRendererListener l) {
        this.listeners.add(l);
    }
    
    public void removeGVTTreeRendererListener(final GVTTreeRendererListener l) {
        this.listeners.remove(l);
    }
    
    static {
        GVTTreeRenderer.prepareDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeRendererListener)listener).gvtRenderingPrepare((GVTTreeRendererEvent)event);
            }
        };
        GVTTreeRenderer.startedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeRendererListener)listener).gvtRenderingStarted((GVTTreeRendererEvent)event);
            }
        };
        GVTTreeRenderer.cancelledDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeRendererListener)listener).gvtRenderingCancelled((GVTTreeRendererEvent)event);
            }
        };
        GVTTreeRenderer.completedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeRendererListener)listener).gvtRenderingCompleted((GVTTreeRendererEvent)event);
            }
        };
        GVTTreeRenderer.failedDispatcher = new EventDispatcher.Dispatcher() {
            @Override
            public void dispatch(final Object listener, final Object event) {
                ((GVTTreeRendererListener)listener).gvtRenderingFailed((GVTTreeRendererEvent)event);
            }
        };
    }
}
