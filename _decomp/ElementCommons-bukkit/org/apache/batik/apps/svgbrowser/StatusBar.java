// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.util.Locale;
import java.awt.Dimension;
import javax.swing.border.Border;
import javax.swing.border.BevelBorder;
import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import javax.swing.JPanel;

public class StatusBar extends JPanel
{
    protected static final String RESOURCES = "org.apache.batik.apps.svgbrowser.resources.StatusBarMessages";
    protected static ResourceBundle bundle;
    protected static ResourceManager rManager;
    protected JLabel xPosition;
    protected JLabel yPosition;
    protected JLabel zoom;
    protected JLabel message;
    protected String mainMessage;
    protected String temporaryMessage;
    protected DisplayThread displayThread;
    
    public StatusBar() {
        super(new BorderLayout(5, 5));
        JPanel p = new JPanel(new BorderLayout(0, 0));
        this.add("West", p);
        this.xPosition = new JLabel();
        final BevelBorder bb = new BevelBorder(1, this.getBackground().brighter().brighter(), this.getBackground(), this.getBackground().darker().darker(), this.getBackground());
        this.xPosition.setBorder(bb);
        this.xPosition.setPreferredSize(new Dimension(110, 16));
        p.add("West", this.xPosition);
        (this.yPosition = new JLabel()).setBorder(bb);
        this.yPosition.setPreferredSize(new Dimension(110, 16));
        p.add("Center", this.yPosition);
        (this.zoom = new JLabel()).setBorder(bb);
        this.zoom.setPreferredSize(new Dimension(70, 16));
        p.add("East", this.zoom);
        p = new JPanel(new BorderLayout(0, 0));
        (this.message = new JLabel()).setBorder(bb);
        p.add(this.message);
        this.add(p);
        this.setMainMessage(StatusBar.rManager.getString("Panel.default_message"));
    }
    
    public void setXPosition(final float x) {
        this.xPosition.setText("x: " + x);
    }
    
    public void setWidth(final float w) {
        this.xPosition.setText(StatusBar.rManager.getString("Position.width_letters") + " " + w);
    }
    
    public void setYPosition(final float y) {
        this.yPosition.setText("y: " + y);
    }
    
    public void setHeight(final float h) {
        this.yPosition.setText(StatusBar.rManager.getString("Position.height_letters") + " " + h);
    }
    
    public void setZoom(float f) {
        f = ((f > 0.0f) ? f : (-f));
        if (f == 1.0f) {
            this.zoom.setText("1:1");
        }
        else if (f >= 1.0f) {
            String s = Float.toString(f);
            if (s.length() > 6) {
                s = s.substring(0, 6);
            }
            this.zoom.setText("1:" + s);
        }
        else {
            String s = Float.toString(1.0f / f);
            if (s.length() > 6) {
                s = s.substring(0, 6);
            }
            this.zoom.setText(s + ":1");
        }
    }
    
    public void setMessage(final String s) {
        this.setPreferredSize(new Dimension(0, this.getPreferredSize().height));
        if (this.displayThread != null) {
            this.displayThread.finish();
        }
        this.temporaryMessage = s;
        final Thread old = this.displayThread;
        (this.displayThread = new DisplayThread(old)).start();
    }
    
    public void setMainMessage(final String s) {
        this.mainMessage = s;
        this.message.setText(this.mainMessage = s);
        if (this.displayThread != null) {
            this.displayThread.finish();
            this.displayThread = null;
        }
        this.setPreferredSize(new Dimension(0, this.getPreferredSize().height));
    }
    
    static {
        StatusBar.bundle = ResourceBundle.getBundle("org.apache.batik.apps.svgbrowser.resources.StatusBarMessages", Locale.getDefault());
        StatusBar.rManager = new ResourceManager(StatusBar.bundle);
    }
    
    protected class DisplayThread extends Thread
    {
        static final long DEFAULT_DURATION = 5000L;
        long duration;
        Thread toJoin;
        
        public DisplayThread(final StatusBar this$0) {
            this(this$0, 5000L, null);
        }
        
        public DisplayThread(final StatusBar this$0, final long duration) {
            this(this$0, duration, null);
        }
        
        public DisplayThread(final StatusBar this$0, final Thread toJoin) {
            this(this$0, 5000L, toJoin);
        }
        
        public DisplayThread(final long duration, final Thread toJoin) {
            this.duration = duration;
            this.toJoin = toJoin;
            this.setPriority(1);
        }
        
        public synchronized void finish() {
            this.duration = 0L;
            this.notifyAll();
        }
        
        @Override
        public void run() {
            synchronized (this) {
                if (this.toJoin != null) {
                    while (this.toJoin.isAlive()) {
                        try {
                            this.toJoin.join();
                        }
                        catch (final InterruptedException ie) {}
                    }
                    this.toJoin = null;
                }
                StatusBar.this.message.setText(StatusBar.this.temporaryMessage);
                long lTime = System.currentTimeMillis();
                while (this.duration > 0L) {
                    try {
                        this.wait(this.duration);
                    }
                    catch (final InterruptedException ex) {}
                    final long cTime = System.currentTimeMillis();
                    this.duration -= cTime - lTime;
                    lTime = cTime;
                }
                StatusBar.this.message.setText(StatusBar.this.mainMessage);
            }
        }
    }
}
