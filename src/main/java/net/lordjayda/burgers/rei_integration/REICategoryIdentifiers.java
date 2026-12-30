package net.lordjayda.burgers.rei_integration;

import me.shedaniel.rei.api.common.category.CategoryIdentifier;
import net.lordjayda.burgers.Burgers;
import net.lordjayda.burgers.rei_integration.display.BurgeringDisplay;
import net.lordjayda.burgers.rei_integration.display.CuttingDisplay;

public class REICategoryIdentifiers {
    public static final CategoryIdentifier<BurgeringDisplay> BURGERING = CategoryIdentifier.of(Burgers.res ("plugin/burgering"));
    public static final CategoryIdentifier<CuttingDisplay> CUTTING = CategoryIdentifier.of(Burgers.res("plugin/cutting"));
}
