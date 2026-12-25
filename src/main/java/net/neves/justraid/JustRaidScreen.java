package net.neves.justraid;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public final class JustRaidScreen extends Screen {
    private boolean hudDemo = false;
    private boolean cosmeticsDemo = false;
    private boolean animationsDemo = false;

    public JustRaidScreen() {
        super(Text.literal("JustRaid"));
    }

    @Override
    protected void init() {
        int centerX = this.width / 2;
        int startY = this.height / 2 - 54;
        int buttonWidth = 190;
        int left = centerX - buttonWidth / 2;

        addDrawableChild(ButtonWidget.builder(
                Text.literal("HUD: " + (hudDemo ? "ON" : "OFF")),
                button -> {
                    hudDemo = !hudDemo;
                    button.setMessage(Text.literal("HUD: " + (hudDemo ? "ON" : "OFF")));
                    JustRaidClient.showNotice("HUD demo " + (hudDemo ? "ativado" : "desativado"));
                }).dimensions(left, startY, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Cosméticos: " + (cosmeticsDemo ? "ON" : "OFF")),
                button -> {
                    cosmeticsDemo = !cosmeticsDemo;
                    button.setMessage(Text.literal("Cosméticos: " + (cosmeticsDemo ? "ON" : "OFF")));
                    JustRaidClient.showNotice("Cosméticos: protótipo de interface");
                }).dimensions(left, startY + 25, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Animações: " + (animationsDemo ? "ON" : "OFF")),
                button -> {
                    animationsDemo = !animationsDemo;
                    button.setMessage(Text.literal("Animações: " + (animationsDemo ? "ON" : "OFF")));
                    JustRaidClient.showNotice("Animações: protótipo de interface");
                }).dimensions(left, startY + 50, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Créditos"),
                button -> this.client.setScreen(new JustRaidCreditsScreen(this))
        ).dimensions(left, startY + 79, buttonWidth, 20).build());

        addDrawableChild(ButtonWidget.builder(
                Text.literal("Fechar"),
                button -> this.close()
        ).dimensions(left, startY + 108, buttonWidth, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        // Avoid Minecraft's background blur pipeline: some Android/OpenGL
        // launchers can throw "Can only blur once per frame" when opening screens.
        context.fill(0, 0, this.width, this.height, 0xD9000000);
        int centerX = this.width / 2;
        int panelWidth = 250;
        int panelHeight = 205;
        int x = centerX - panelWidth / 2;
        int y = this.height / 2 - 83;

        context.fill(x, y, x + panelWidth, y + panelHeight, 0xE6101420);
        context.fill(x, y, x + panelWidth, y + 2, 0xFF258BFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("JUSTRAID"), centerX, y + 12, 0xFFFFFFFF);
        context.drawCenteredTextWithShadow(textRenderer, Text.literal("Client  •  1.21.11"), centerX, y + 27, 0xFF9BBDEB);
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
