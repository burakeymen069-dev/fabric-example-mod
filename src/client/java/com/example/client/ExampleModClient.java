package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.Minecraft;

public class ExampleModClient implements ClientModInitializer {
    // Renkler 0xAARRGGBB: AA saydamlık, sonra kırmızı-yeşil-mavi
    static final int ARKA = 0x30A855F7;
    static final int PARLAMA = 0x55A855F7;
    static final int CERCEVE = 0xFFA855F7;

    @Override
    public void onInitializeClient() {
        HudRenderCallback.EVENT.register((ctx, tickCounter) -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null || mc.options.hideGui) return;

            int x = ctx.guiWidth() / 2 - 91;
            int y = ctx.guiHeight() - 22;

            ctx.fill(x, y, x + 182, y + 22, ARKA);

            int s = mc.player.getInventory().selected;
            int sx = x - 1 + s * 20;
            ctx.fill(sx, y - 1, sx + 24, y + 23, PARLAMA);
            ctx.renderOutline(sx, y - 1, 24, 24, CERCEVE);
        });
    }
}
