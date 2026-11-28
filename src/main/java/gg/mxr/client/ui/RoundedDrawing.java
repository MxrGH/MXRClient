package gg.mxr.client.ui;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class RoundedDrawing {
    private RoundedDrawing() {}
    public static void fill(GuiGraphicsExtractor g, int x, int y, int width, int height, int radius, int color) {
        if (width <= 0 || height <= 0) return;
        int r = Math.max(0, Math.min(radius, Math.min(width / 2, height / 2)));
        if (r == 0) { g.fill(x, y, x + width, y + height, color); return; }
        g.fill(x + r, y, x + width - r, y + height, color);
        g.fill(x, y + r, x + width, y + height - r, color);
        for (int row = 0; row < r; row++) {
            int inset = (int) Math.ceil(r - Math.sqrt((double) r * r - (double) (r - row) * (r - row)));
            g.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
            g.fill(x + inset, y + height - row - 1, x + width - inset, y + height - row, color);
        }
    }
}
