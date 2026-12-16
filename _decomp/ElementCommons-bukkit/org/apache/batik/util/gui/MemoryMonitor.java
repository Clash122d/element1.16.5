// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui;

import java.awt.EventQueue;
import java.awt.BasicStroke;
import java.awt.geom.Line2D;
import java.util.Iterator;
import java.util.LinkedList;
import java.awt.geom.GeneralPath;
import java.awt.Stroke;
import java.awt.Shape;
import java.awt.Paint;
import java.awt.geom.Rectangle2D;
import java.awt.RenderingHints;
import java.awt.geom.AffineTransform;
import java.awt.Graphics2D;
import java.awt.Graphics;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;
import javax.swing.JComponent;
import java.util.List;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.awt.Insets;
import java.awt.GridBagLayout;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import java.util.Locale;
import org.apache.batik.util.gui.resource.MissingListenerException;
import javax.swing.Action;
import java.awt.event.WindowListener;
import java.awt.event.WindowEvent;
import java.awt.event.WindowAdapter;
import org.apache.batik.util.gui.resource.ButtonFactory;
import java.awt.LayoutManager;
import javax.swing.JPanel;
import java.awt.FlowLayout;
import javax.swing.border.Border;
import javax.swing.BorderFactory;
import java.awt.Component;
import java.util.HashMap;
import java.util.Map;
import org.apache.batik.util.resources.ResourceManager;
import java.util.ResourceBundle;
import org.apache.batik.util.gui.resource.ActionMap;
import javax.swing.JFrame;

public class MemoryMonitor extends JFrame implements ActionMap
{
    protected static final String RESOURCE = "org.apache.batik.util.gui.resources.MemoryMonitorMessages";
    protected static ResourceBundle bundle;
    protected static ResourceManager resources;
    protected Map listeners;
    protected Panel panel;
    
    public MemoryMonitor() {
        this(1000L);
    }
    
    public MemoryMonitor(final long time) {
        super(MemoryMonitor.resources.getString("Frame.title"));
        (this.listeners = new HashMap()).put("CollectButtonAction", new CollectButtonAction());
        this.listeners.put("CloseButtonAction", new CloseButtonAction());
        this.panel = new Panel(time);
        this.getContentPane().add(this.panel);
        this.panel.setBorder(BorderFactory.createTitledBorder(BorderFactory.createEtchedBorder(), MemoryMonitor.resources.getString("Frame.border_title")));
        final JPanel p = new JPanel(new FlowLayout(2));
        final ButtonFactory bf = new ButtonFactory(MemoryMonitor.bundle, this);
        p.add(bf.createJButton("CollectButton"));
        p.add(bf.createJButton("CloseButton"));
        this.getContentPane().add(p, "South");
        this.pack();
        this.addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(final WindowEvent e) {
                final RepaintThread t = MemoryMonitor.this.panel.getRepaintThread();
                if (!t.isAlive()) {
                    t.start();
                }
                else {
                    t.safeResume();
                }
            }
            
            @Override
            public void windowClosing(final WindowEvent ev) {
                MemoryMonitor.this.panel.getRepaintThread().safeSuspend();
            }
            
            @Override
            public void windowDeiconified(final WindowEvent e) {
                MemoryMonitor.this.panel.getRepaintThread().safeResume();
            }
            
            @Override
            public void windowIconified(final WindowEvent e) {
                MemoryMonitor.this.panel.getRepaintThread().safeSuspend();
            }
        });
    }
    
    @Override
    public Action getAction(final String key) throws MissingListenerException {
        return this.listeners.get(key);
    }
    
    static {
        MemoryMonitor.bundle = ResourceBundle.getBundle("org.apache.batik.util.gui.resources.MemoryMonitorMessages", Locale.getDefault());
        MemoryMonitor.resources = new ResourceManager(MemoryMonitor.bundle);
    }
    
    protected static class CollectButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            System.gc();
        }
    }
    
    protected class CloseButtonAction extends AbstractAction
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            MemoryMonitor.this.panel.getRepaintThread().safeSuspend();
            MemoryMonitor.this.dispose();
        }
    }
    
    public static class Panel extends JPanel
    {
        protected RepaintThread repaintThread;
        
        public Panel() {
            this(1000L);
        }
        
        public Panel(final long time) {
            super(new GridBagLayout());
            final ExtendedGridBagConstraints constraints = new ExtendedGridBagConstraints();
            constraints.insets = new Insets(5, 5, 5, 5);
            final List l = new ArrayList();
            JPanel p = new JPanel(new BorderLayout());
            p.setBorder(BorderFactory.createLoweredBevelBorder());
            JComponent c = new Usage();
            p.add(c);
            constraints.weightx = 0.3;
            constraints.weighty = 1.0;
            constraints.setGridBounds(0, 0, constraints.fill = 1, 1);
            this.add(p, constraints);
            l.add(c);
            p = new JPanel(new BorderLayout());
            p.setBorder(BorderFactory.createLoweredBevelBorder());
            c = new History();
            p.add(c);
            constraints.weightx = 0.7;
            constraints.setGridBounds(1, 0, 1, 1);
            this.add(p, constraints);
            l.add(c);
            this.repaintThread = new RepaintThread(time, l);
        }
        
        public RepaintThread getRepaintThread() {
            return this.repaintThread;
        }
    }
    
    public static class Usage extends JPanel implements MemoryChangeListener
    {
        public static final int PREFERRED_WIDTH = 90;
        public static final int PREFERRED_HEIGHT = 100;
        protected static final String UNITS;
        protected static final String TOTAL;
        protected static final String USED;
        protected static final boolean POSTFIX;
        protected static final int FONT_SIZE = 9;
        protected static final int BLOCK_MARGIN = 10;
        protected static final int BLOCKS = 15;
        protected static final double BLOCK_WIDTH = 70.0;
        protected static final double BLOCK_HEIGHT = 3.8666666666666667;
        protected static final int[] BLOCK_TYPE;
        protected Color[] usedColors;
        protected Color[] freeColors;
        protected Font font;
        protected Color textColor;
        protected long totalMemory;
        protected long freeMemory;
        
        public Usage() {
            this.usedColors = new Color[] { Color.red, new Color(255, 165, 0), Color.green };
            this.freeColors = new Color[] { new Color(130, 0, 0), new Color(130, 90, 0), new Color(0, 130, 0) };
            this.font = new Font("SansSerif", 1, 9);
            this.textColor = Color.green;
            this.setBackground(Color.black);
            this.setPreferredSize(new Dimension(90, 100));
        }
        
        @Override
        public void memoryStateChanged(final long total, final long free) {
            this.totalMemory = total;
            this.freeMemory = free;
        }
        
        public void setTextColor(final Color c) {
            this.textColor = c;
        }
        
        public void setLowUsedMemoryColor(final Color c) {
            this.usedColors[2] = c;
        }
        
        public void setMediumUsedMemoryColor(final Color c) {
            this.usedColors[1] = c;
        }
        
        public void setHighUsedMemoryColor(final Color c) {
            this.usedColors[0] = c;
        }
        
        public void setLowFreeMemoryColor(final Color c) {
            this.freeColors[2] = c;
        }
        
        public void setMediumFreeMemoryColor(final Color c) {
            this.freeColors[1] = c;
        }
        
        public void setHighFreeMemoryColor(final Color c) {
            this.freeColors[0] = c;
        }
        
        @Override
        protected void paintComponent(final Graphics g) {
            super.paintComponent(g);
            final Graphics2D g2d = (Graphics2D)g;
            final Dimension dim = this.getSize();
            final double sx = dim.width / 90.0;
            final double sy = dim.height / 100.0;
            g2d.transform(AffineTransform.getScaleInstance(sx, sy));
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            final int nfree = (int)Math.round(15.0 * this.freeMemory / this.totalMemory);
            for (int i = 0; i < nfree; ++i) {
                final Rectangle2D rect = new Rectangle2D.Double(10.0, i * 3.8666666666666667 + i + 9.0 + 5.0, 70.0, 3.8666666666666667);
                g2d.setPaint(this.freeColors[Usage.BLOCK_TYPE[i]]);
                g2d.fill(rect);
            }
            for (int i = nfree; i < 15; ++i) {
                final Rectangle2D rect = new Rectangle2D.Double(10.0, i * 3.8666666666666667 + i + 9.0 + 5.0, 70.0, 3.8666666666666667);
                g2d.setPaint(this.usedColors[Usage.BLOCK_TYPE[i]]);
                g2d.fill(rect);
            }
            g2d.setPaint(this.textColor);
            g2d.setFont(this.font);
            final long total = this.totalMemory / 1024L;
            final long used = (this.totalMemory - this.freeMemory) / 1024L;
            String totalText;
            String usedText;
            if (Usage.POSTFIX) {
                totalText = total + Usage.UNITS + " " + Usage.TOTAL;
                usedText = used + Usage.UNITS + " " + Usage.USED;
            }
            else {
                totalText = Usage.TOTAL + " " + total + Usage.UNITS;
                usedText = Usage.USED + " " + used + Usage.UNITS;
            }
            g2d.drawString(totalText, 10, 10);
            g2d.drawString(usedText, 10, 97);
        }
        
        static {
            UNITS = MemoryMonitor.resources.getString("Usage.units");
            TOTAL = MemoryMonitor.resources.getString("Usage.total");
            USED = MemoryMonitor.resources.getString("Usage.used");
            POSTFIX = MemoryMonitor.resources.getBoolean("Usage.postfix");
            BLOCK_TYPE = new int[] { 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2 };
        }
    }
    
    public static class History extends JPanel implements MemoryChangeListener
    {
        public static final int PREFERRED_WIDTH = 200;
        public static final int PREFERRED_HEIGHT = 100;
        protected static final Stroke GRID_LINES_STROKE;
        protected static final Stroke CURVE_STROKE;
        protected static final Stroke BORDER_STROKE;
        protected Color gridLinesColor;
        protected Color curveColor;
        protected Color borderColor;
        protected List data;
        protected int xShift;
        protected long totalMemory;
        protected long freeMemory;
        protected GeneralPath path;
        
        public History() {
            this.gridLinesColor = new Color(0, 130, 0);
            this.curveColor = Color.yellow;
            this.borderColor = Color.green;
            this.data = new LinkedList();
            this.xShift = 0;
            this.path = new GeneralPath();
            this.setBackground(Color.black);
            this.setPreferredSize(new Dimension(200, 100));
        }
        
        @Override
        public void memoryStateChanged(final long total, final long free) {
            this.totalMemory = total;
            this.freeMemory = free;
            this.data.add(this.totalMemory - this.freeMemory);
            if (this.data.size() > 190) {
                this.data.remove(0);
                this.xShift = (this.xShift + 1) % 10;
            }
            final Iterator it = this.data.iterator();
            final GeneralPath p = new GeneralPath();
            long l = it.next();
            p.moveTo(5.0f, (this.totalMemory - l) / (float)this.totalMemory * 80.0f + 10.0f);
            int i = 6;
            while (it.hasNext()) {
                l = it.next();
                p.lineTo((float)i, (this.totalMemory - l) / (float)this.totalMemory * 80.0f + 10.0f);
                ++i;
            }
            this.path = p;
        }
        
        @Override
        protected void paintComponent(final Graphics g) {
            super.paintComponent(g);
            final Graphics2D g2d = (Graphics2D)g;
            g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            final Dimension dim = this.getSize();
            final double sx = dim.width / 200.0;
            final double sy = dim.height / 100.0;
            g2d.transform(AffineTransform.getScaleInstance(sx, sy));
            g2d.setPaint(this.gridLinesColor);
            g2d.setStroke(History.GRID_LINES_STROKE);
            for (int i = 1; i < 20; ++i) {
                final int lx = i * 10 + 5 - this.xShift;
                g2d.draw(new Line2D.Double(lx, 5.0, lx, 95.0));
            }
            for (int i = 1; i < 9; ++i) {
                final int ly = i * 10 + 5;
                g2d.draw(new Line2D.Double(5.0, ly, 195.0, ly));
            }
            g2d.setPaint(this.curveColor);
            g2d.setStroke(History.CURVE_STROKE);
            g2d.draw(this.path);
            g2d.setStroke(History.BORDER_STROKE);
            g2d.setPaint(this.borderColor);
            g2d.draw(new Rectangle2D.Double(5.0, 5.0, 190.0, 90.0));
        }
        
        static {
            GRID_LINES_STROKE = new BasicStroke(1.0f);
            CURVE_STROKE = new BasicStroke(2.0f, 1, 1);
            BORDER_STROKE = new BasicStroke(2.0f);
        }
    }
    
    public static class RepaintThread extends Thread
    {
        protected long timeout;
        protected List components;
        protected Runtime runtime;
        protected boolean suspended;
        protected UpdateRunnable updateRunnable;
        
        public RepaintThread(final long timeout, final List components) {
            this.runtime = Runtime.getRuntime();
            this.timeout = timeout;
            this.components = components;
            this.updateRunnable = this.createUpdateRunnable();
            this.setPriority(1);
        }
        
        @Override
        public void run() {
            while (true) {
                try {
                    while (true) {
                        synchronized (this.updateRunnable) {
                            if (!this.updateRunnable.inEventQueue) {
                                EventQueue.invokeLater(this.updateRunnable);
                            }
                            this.updateRunnable.inEventQueue = true;
                        }
                        Thread.sleep(this.timeout);
                        synchronized (this) {
                            while (this.suspended) {
                                this.wait();
                            }
                        }
                    }
                }
                catch (final InterruptedException e) {
                    continue;
                }
                break;
            }
        }
        
        protected UpdateRunnable createUpdateRunnable() {
            return new UpdateRunnable();
        }
        
        public synchronized void safeSuspend() {
            if (!this.suspended) {
                this.suspended = true;
            }
        }
        
        public synchronized void safeResume() {
            if (this.suspended) {
                this.suspended = false;
                this.notify();
            }
        }
        
        protected class UpdateRunnable implements Runnable
        {
            public boolean inEventQueue;
            
            protected UpdateRunnable() {
                this.inEventQueue = false;
            }
            
            @Override
            public void run() {
                final long free = RepaintThread.this.runtime.freeMemory();
                final long total = RepaintThread.this.runtime.totalMemory();
                for (final Object component : RepaintThread.this.components) {
                    final Component c = (Component)component;
                    ((MemoryChangeListener)c).memoryStateChanged(total, free);
                    c.repaint();
                }
                synchronized (this) {
                    this.inEventQueue = false;
                }
            }
        }
    }
    
    public interface MemoryChangeListener
    {
        void memoryStateChanged(final long p0, final long p1);
    }
}
