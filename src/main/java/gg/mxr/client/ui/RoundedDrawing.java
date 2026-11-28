package gg.mxr.client.ui;

import net.minecraft.client.gui.GuiGraphics;

public final class RoundedDrawing {
    private RoundedDrawing() {}

    public static void fill(GuiGraphics graphics, int x, int y, int width, int height, int radius, int color) {
        if (width <= 0 || height <= 0) return;
        int r = Math.max(0, Math.min(radius, Math.min(width / 2, height / 2)));
        if (r == 0) {
            graphics.fill(x, y, x + width, y + height, color);
            return;
        }

        graphics.fill(x + r, y, x + width - r, y + height, color);
        for (int row = 0; row < r; row++) {
            int inset = (int) Math.ceil(r - Math.sqrt((double) r * r - (double) (r - row) * (r - row)));
            graphics.fill(x + inset, y + row, x + width - inset, y + row + 1, color);
            graphics.fill(x + inset, y + height - row - 1, x + width - inset, y + height - row, color);
        }
        graphics.fill(x, y + r, x + width, y + height - r, color);
    }
}
