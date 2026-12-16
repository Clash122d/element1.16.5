// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.apps.svgbrowser;

import java.awt.event.ActionEvent;
import javax.swing.JRadioButtonMenuItem;
import javax.swing.AbstractButton;
import javax.swing.JMenuItem;
import java.util.ArrayList;
import javax.swing.JMenuBar;
import java.awt.event.ActionListener;
import javax.swing.ButtonGroup;
import java.util.List;
import javax.swing.JMenu;

public class LocalHistory
{
    protected JSVGViewerFrame svgFrame;
    protected JMenu menu;
    protected int index;
    protected List visitedURIs;
    protected int currentURI;
    protected ButtonGroup group;
    protected ActionListener actionListener;
    protected int state;
    protected static final int STABLE_STATE = 0;
    protected static final int BACK_PENDING_STATE = 1;
    protected static final int FORWARD_PENDING_STATE = 2;
    protected static final int RELOAD_PENDING_STATE = 3;
    
    public LocalHistory(final JMenuBar mb, final JSVGViewerFrame svgFrame) {
        this.visitedURIs = new ArrayList();
        this.currentURI = -1;
        this.group = new ButtonGroup();
        this.actionListener = new RadioListener();
        this.svgFrame = svgFrame;
        for (int mc = mb.getMenuCount(), i = 0; i < mc; ++i) {
            final JMenu m = mb.getMenu(i);
            for (int ic = m.getItemCount(), j = 0; j < ic; ++j) {
                final JMenuItem mi = m.getItem(j);
                if (mi != null) {
                    final String s = mi.getText();
                    if ("@@@".equals(s)) {
                        (this.menu = m).remove(this.index = j);
                        return;
                    }
                }
            }
        }
        throw new IllegalArgumentException("No '@@@' marker found");
    }
    
    public void back() {
        this.update();
        this.state = 1;
        this.currentURI -= 2;
        this.svgFrame.showSVGDocument(this.visitedURIs.get(this.currentURI + 1));
    }
    
    public boolean canGoBack() {
        return this.currentURI > 0;
    }
    
    public void forward() {
        this.update();
        this.state = 2;
        this.svgFrame.showSVGDocument(this.visitedURIs.get(this.currentURI + 1));
    }
    
    public boolean canGoForward() {
        return this.currentURI < this.visitedURIs.size() - 1;
    }
    
    public void reload() {
        this.update();
        this.state = 3;
        --this.currentURI;
        this.svgFrame.showSVGDocument(this.visitedURIs.get(this.currentURI + 1));
    }
    
    public void update(final String uri) {
        if (this.currentURI < -1) {
            throw new IllegalStateException("Unexpected currentURI:" + this.currentURI);
        }
        this.state = 0;
        if (++this.currentURI < this.visitedURIs.size()) {
            if (!this.visitedURIs.get(this.currentURI).equals(uri)) {
                final int len = this.menu.getItemCount();
                for (int i = len - 1; i >= this.index + this.currentURI + 1; --i) {
                    final JMenuItem mi = this.menu.getItem(i);
                    this.group.remove(mi);
                    this.menu.remove(i);
                }
                this.visitedURIs = this.visitedURIs.subList(0, this.currentURI + 1);
            }
            final JMenuItem mi2 = this.menu.getItem(this.index + this.currentURI);
            this.group.remove(mi2);
            this.menu.remove(this.index + this.currentURI);
            this.visitedURIs.set(this.currentURI, uri);
        }
        else {
            if (this.visitedURIs.size() >= 15) {
                this.visitedURIs.remove(0);
                final JMenuItem mi2 = this.menu.getItem(this.index);
                this.group.remove(mi2);
                this.menu.remove(this.index);
                --this.currentURI;
            }
            this.visitedURIs.add(uri);
        }
        String text = uri;
        int i = uri.lastIndexOf(47);
        if (i == -1) {
            i = uri.lastIndexOf(92);
        }
        if (i != -1) {
            text = uri.substring(i + 1);
        }
        final JMenuItem mi = new JRadioButtonMenuItem(text);
        mi.setToolTipText(uri);
        mi.setActionCommand(uri);
        mi.addActionListener(this.actionListener);
        this.group.add(mi);
        mi.setSelected(true);
        this.menu.insert(mi, this.index + this.currentURI);
    }
    
    protected void update() {
        switch (this.state) {
            case 1: {
                this.currentURI += 2;
                break;
            }
            case 3: {
                ++this.currentURI;
                break;
            }
        }
    }
    
    protected class RadioListener implements ActionListener
    {
        @Override
        public void actionPerformed(final ActionEvent e) {
            final String uri = e.getActionCommand();
            LocalHistory.this.currentURI = this.getItemIndex((JMenuItem)e.getSource()) - 1;
            LocalHistory.this.svgFrame.showSVGDocument(uri);
        }
        
        public int getItemIndex(final JMenuItem item) {
            for (int ic = LocalHistory.this.menu.getItemCount(), i = LocalHistory.this.index; i < ic; ++i) {
                if (LocalHistory.this.menu.getItem(i) == item) {
                    return i - LocalHistory.this.index;
                }
            }
            throw new IllegalArgumentException("MenuItem is not from my menu!");
        }
    }
}
