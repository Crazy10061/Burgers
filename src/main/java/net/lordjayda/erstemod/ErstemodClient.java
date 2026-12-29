package net.lordjayda.erstemod;

import dev.architectury.registry.client.gui.MenuScreenRegistry;
import dev.architectury.registry.client.rendering.BlockEntityRendererRegistry;
import net.fabricmc.api.ClientModInitializer;
import net.lordjayda.erstemod.block.entity.ModBlockEntities;
import net.lordjayda.erstemod.block.entity.custom.AssemblerBlockEntity;
import net.lordjayda.erstemod.block.entity.custom.CuttingBoardBlockEntity;
import net.lordjayda.erstemod.block.entity.renderer.AssemblerBlockEntityRenderer;
import net.lordjayda.erstemod.menu.ModMenuTypes;
import net.lordjayda.erstemod.menu.custom.AssemblerScreen;

public class ErstemodClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        BlockEntityRendererRegistry.register(
                ModBlockEntities.cuttingboard_be,
                AssemblerBlockEntityRenderer::new
        );
        MenuScreenRegistry.registerScreenFactory(
                ModMenuTypes.ASSEMBLER_MENU,
                AssemblerScreen::new
        );
    }
}
