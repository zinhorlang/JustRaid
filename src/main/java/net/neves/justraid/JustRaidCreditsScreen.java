package net.neves.justraid;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class JustRaidCreditsScreen extends Screen {
    private final Screen parent;

    public JustRaidCreditsScreen(Screen parent) {
        super(Text.literal("JustRaid Credits"));
        this.parent = parent;
    }

    @Override
    protected void init() {
        addDrawableChild(ButtonWidget.builder(Text.literal("Voltar"), button -> this.client.setScreen(parent))
                .dimensions(this.width / 2 - 95, this.height / 2 + 35, 190, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Use a plain dark backdrop instead of the blur pipeline for Android compatibility.
        context.fill(0, 0, this.width, this.height, 0xD9000000);
        int cx = this.width / 2;
        int cy = this.height / 2;
        context.fill(cx - 125, cy - 55, cx + 125, cy + 75, 0xE6101420);
        context.fill(cx - 125, cy - 55, cx + 125, cy - 53, 0xFF258BFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("JUSTRAID"), cx, cy - 35, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Neves"), cx, cy - 5, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Owner"), cx, cy + 12, 0xFF65AFFF);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
