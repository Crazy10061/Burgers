package net.lordjayda.burgers;

import net.fabricmc.api.ModInitializer;

import net.lordjayda.burgers.block.ModBlocks;
import net.lordjayda.burgers.block.entity.ModBlockEntities;
import net.lordjayda.burgers.crafting.ModRecipeType;
import net.lordjayda.burgers.creativemodetab.ModCreativeModeTabs;
import net.lordjayda.burgers.menu.ModMenuTypes;
import net.lordjayda.burgers.villager.ModVillagers;
import net.lordjayda.burgers.item.ModItems;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Burgers implements ModInitializer {
	public static final String MOD_ID = "erstemod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModMenuTypes.registerModMenuTypes();
		ModCreativeModeTabs.registerModCreativeModeTabs();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
		ModBlockEntities.registerBlockEntities();
		ModVillagers.register();
		ModRecipeType.registerRecipes();
    }
}
