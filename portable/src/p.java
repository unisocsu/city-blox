import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.Font;
import javax.microedition.lcdui.Graphics;
import javax.microedition.lcdui.Image;
import javax.microedition.midlet.MIDlet;

/**
 * Portable replacement for the Nokia FullCanvas game surface.
 *
 * Uses only MIDP 2.0 Canvas/Command APIs. Softkey labels are still painted
 * into the game surface for runtimes that expose commands as softkeys; the
 * actual command dispatch is handled by the standard CommandListener API.
 */
public final class p extends Canvas implements m, CommandListener {
    protected GameMIDlet a = null;
    private boolean b = false;
    private boolean c = false;
    private Command d = null;
    private Command e = null;
    private Image f = null;
    private Image g = null;
    private Font h = Font.getFont(Font.FACE_SYSTEM, Font.STYLE_BOLD,
                                 Font.SIZE_SMALL);

    public p() {
        setCommandListener(this);
    }

    public final void a(GameMIDlet gameMIDlet) {
        this.a = gameMIDlet;
    }

    public final void paint(Graphics graphics) {
        try {
            if (this.a != null) {
                this.a.d(graphics);
                this.a(graphics);
            }
        } catch (Throwable ignored) {
        }
    }

    protected final void keyPressed(int keyCode) {
        try {
            if (this.a == null) {
                return;
            }
            if (keyCode == -6) {
                if (this.d != null) {
                    this.a.b(this.d);
                }
            } else if (keyCode == -7) {
                if (this.e != null) {
                    this.a.b(this.e);
                }
            } else if (keyCode != -11 && keyCode != -12) {
                this.a.m(keyCode);
            }
        } catch (Throwable ignored) {
        }
    }

    protected final void keyRepeated(int keyCode) {
        try {
            if (keyCode != -11 && keyCode != -12 && this.a != null) {
                this.a.n(keyCode);
            }
        } catch (Throwable ignored) {
        }
    }

    protected final void keyReleased(int keyCode) {
        try {
            if (keyCode != -11 && keyCode != -12 && this.a != null) {
                this.a.f(keyCode);
            }
        } catch (Throwable ignored) {
        }
    }

    protected final void hideNotify() {
        try {
            if (!this.c && this.a != null) {
                this.a.pauseApp();
            }
        } catch (Throwable ignored) {
        }
    }

    protected final void showNotify() {
        try {
            if (this.a == null) {
                return;
            }
            if (!this.b) {
                this.a.s();
            } else {
                this.b = false;
            }
        } catch (Throwable ignored) {
        }
    }

    public final void a(boolean visible) {
        if (visible) {
            this.c = false;
            this.b = true;
            if (this.a != null) {
                Display.getDisplay((MIDlet)this.a).setCurrent(this);
            }
        } else {
            this.c = true;
        }
    }

    public final void a(Command command, Image image) {
        if (command == null) {
            return;
        }
        this.removeTrackedCommand(command);
        if (isRightCommand(command)) {
            this.e = command;
            this.g = image;
        } else {
            this.d = command;
            this.f = image;
        }
        addCommand(command);
        setCommandListener(this);
        repaint();
    }

    public final void a(Command command) {
        if (command == null) {
            return;
        }
        removeCommand(command);
        if (command == this.d) {
            this.d = null;
            this.f = null;
        }
        if (command == this.e) {
            this.e = null;
            this.g = null;
        }
        repaint();
    }

    public final void commandAction(Command command, Displayable displayable) {
        if (this.a != null) {
            this.a.b(command);
        }
    }

    private boolean isRightCommand(Command command) {
        int type = command.getCommandType();
        return type == 2 || type == 3 || type == 6 || type == 7;
    }

    private void removeTrackedCommand(Command command) {
        if (command == this.d) {
            removeCommand(this.d);
            this.d = null;
            this.f = null;
        }
        if (command == this.e) {
            removeCommand(this.e);
            this.e = null;
            this.g = null;
        }
    }

    private void a(Graphics graphics) {
        int baseline = getHeight() - 2;
        graphics.setClip(0, getHeight() - (this.h.getHeight() + 6),
                         getWidth(), this.h.getHeight() + 6);
        graphics.setFont(this.h);
        if (this.d != null) {
            if (this.f != null) {
                graphics.drawImage(this.f, 2, baseline, Graphics.LEFT | Graphics.BOTTOM);
            } else {
                drawLabel(graphics, this.d.getLabel(), getWidth() >> 1,
                          baseline, Graphics.HCENTER | Graphics.BOTTOM);
            }
        }
        if (this.e != null) {
            if (this.g != null) {
                graphics.drawImage(this.g, getWidth() - 2, baseline,
                                   Graphics.RIGHT | Graphics.BOTTOM);
            } else {
                drawLabel(graphics, this.e.getLabel(), getWidth() - 3,
                          baseline, Graphics.RIGHT | Graphics.BOTTOM);
            }
        }
    }

    private void drawLabel(Graphics graphics, String label, int x, int y,
                           int anchor) {
        graphics.setColor(0x000000);
        graphics.drawString(label, x - 1, y, anchor);
        graphics.drawString(label, x + 1, y, anchor);
        graphics.drawString(label, x, y - 1, anchor);
        graphics.drawString(label, x, y + 1, anchor);
        graphics.setColor(0xFFFFFF);
        graphics.drawString(label, x, y, anchor);
    }

    public String getKeyName(int keyCode) {
        return String.valueOf(keyCode);
    }
}
