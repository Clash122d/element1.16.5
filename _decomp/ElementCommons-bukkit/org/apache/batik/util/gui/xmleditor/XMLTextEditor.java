// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.batik.util.gui.xmleditor;

import javax.swing.text.Element;
import javax.swing.undo.CannotRedoException;
import javax.swing.undo.CannotUndoException;
import javax.swing.event.UndoableEditEvent;
import javax.swing.event.UndoableEditListener;
import java.awt.Color;
import javax.swing.text.EditorKit;
import javax.swing.undo.UndoManager;
import javax.swing.JEditorPane;

public class XMLTextEditor extends JEditorPane
{
    protected UndoManager undoManager;
    
    public XMLTextEditor() {
        final XMLEditorKit kit = new XMLEditorKit();
        this.setEditorKitForContentType("text/xml", kit);
        this.setContentType("text/xml");
        this.setBackground(Color.white);
        this.undoManager = new UndoManager();
        final UndoableEditListener undoableEditHandler = new UndoableEditListener() {
            @Override
            public void undoableEditHappened(final UndoableEditEvent e) {
                XMLTextEditor.this.undoManager.addEdit(e.getEdit());
            }
        };
        this.getDocument().addUndoableEditListener(undoableEditHandler);
    }
    
    @Override
    public void setText(final String t) {
        super.setText(t);
        this.undoManager.discardAllEdits();
    }
    
    public void undo() {
        try {
            this.undoManager.undo();
        }
        catch (final CannotUndoException ex) {}
    }
    
    public void redo() {
        try {
            this.undoManager.redo();
        }
        catch (final CannotRedoException ex) {}
    }
    
    public void gotoLine(final int line) {
        final Element element = this.getDocument().getDefaultRootElement().getElement(line);
        if (element == null) {
            return;
        }
        final int pos = element.getStartOffset();
        this.setCaretPosition(pos);
    }
}
