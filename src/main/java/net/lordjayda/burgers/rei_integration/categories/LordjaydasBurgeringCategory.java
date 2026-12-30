package net.lordjayda.burgers.rei_integration.categories;

import me.shedaniel.math.Point;
import me.shedaniel.math.Rectangle;
import me.shedaniel.rei.api.client.gui.Renderer;
import me.shedaniel.rei.api.client.gui.widgets.Widget;
import me.shedaniel.rei.api.client.gui.widgets.Widgets;
import me.shedaniel.rei.api.client.registry.display.DisplayCategory;
import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import me.shedaniel.rei.api.common.util.EntryStacks;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.rei_integration.REICategoryIdentifiers;
import net.lordjayda.burgers.rei_integration.display.BurgeringDisplay;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

import java.util.ArrayList;
import java.util.List;


public class LordjaydasBurgeringCategory implements DisplayCategory<BurgeringDisplay>{
    private static final Identifier BACKGROUND = Burgers.res("textures/gui/assembler/assembler_gui_rei.png");

    @Override
    public CategoryIdentifier<? extends BurgeringDisplay> getCategoryIdentifier() {
        return REICategoryIdentifiers.BURGERING;
    }

    @Override
    public Component getTitle() {
        return Component.translatable("rei.integration.burgers.title");
    }

    @Override
    public Renderer getIcon() {
        return EntryStacks.of(ModBlocks.ASSEMBLER);
    }

    @Override
    public int getDisplayWidth(BurgeringDisplay display) {
        return 176;
    }

    @Override
    public int getDisplayHeight() {
        return 94;
    }

    @Override
    public List<Widget> setupDisplay(BurgeringDisplay display, Rectangle bounds) {
        List<Widget> widgets = new ArrayList<>();
        widgets.add(Widgets.createTexturedWidget(BACKGROUND, bounds.x, bounds.y, 0, 0, 176, 94));
        int[][] slotPositions = {
                {73, 65}, // bottom bun
                {16, 39}, {35, 39}, {54, 39}, {73, 39}, {92, 39}, // ingredients
                {92, 13}, {92, 65}, // sauces
                {73, 13} // top bun
        };
        for (int i = 0; i < display.getInputEntries().size(); i++) {
            widgets.add(Widgets.createSlot(new Point(bounds.x + slotPositions[i][0], bounds.y + slotPositions[i][1]))
                    .entries(display.getInputEntries().get(i))
                    .markInput());
        }

        if (!display.getOutputEntries().isEmpty()) {
            widgets.add(Widgets.createArrow(new Point(bounds.x + 115, bounds.y + 36)));
            widgets.add(Widgets.createSlot(new Point(bounds.x + 141, bounds.y + 36))
                    .entries(display.getOutputEntries().getFirst())
                    .markOutput());
        }

        return widgets;
    }
}
