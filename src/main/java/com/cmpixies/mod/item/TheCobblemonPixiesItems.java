package com.cmpixies.mod.item;

import com.cmpixies.mod.TheCobblemonPixies;
import net.minecraft.item.*;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;


public class TheCobblemonPixiesItems {

    // Items
    public static final Item DARK_CAT_EYE = registerCmPixiesItems( "dark_cat_eye", new Item(new Item.Settings().maxCount(1)));


    private static Item registerCmPixiesItems(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(TheCobblemonPixies.MOD_ID, name), item);
    }

    public static void registerCmpItems(){

    }
}

