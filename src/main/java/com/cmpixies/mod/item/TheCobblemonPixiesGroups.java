package com.cmpixies.mod.item;

import com.cmpixies.mod.TheCobblemonPixies;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;


// Creative Menu Item Group Tab
public class TheCobblemonPixiesGroups {
    public static final ItemGroup CMPIXIES_ITEM_GROUP = Registry.register(Registries.ITEM_GROUP,
            Identifier.of(TheCobblemonPixies.MOD_ID, "cmp_items"),
            FabricItemGroup.builder().icon(() -> new ItemStack(TheCobblemonPixiesItems.DARK_CAT_EYE))
                    .displayName(Text.translatable("itemgroup.cmpixies.cmp_items"))
                    .entries((displayContext, entries) -> {

                        // Items
                    entries.add(TheCobblemonPixiesItems.DARK_CAT_EYE);
                    }).build());




    public static void registerCmPixiesGroups() {
        TheCobblemonPixies.LOGGER.info("Registering Item Groups for " + TheCobblemonPixies.MOD_ID);
    }
}
