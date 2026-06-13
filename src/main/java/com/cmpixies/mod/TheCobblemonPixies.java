package com.cmpixies.mod;

import com.cmpixies.mod.item.TheCobblemonPixiesGroups;
import com.cmpixies.mod.item.TheCobblemonPixiesItems;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TheCobblemonPixies implements ModInitializer {
	public static final String MOD_ID = "cmpixies";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        TheCobblemonPixiesGroups.registerCmPixiesGroups();
        TheCobblemonPixiesItems.registerCmpItems();

	}
}