package net.DiamondKing2100.all_in_one.Item;

import net.DiamondKing2100.all_in_one.all_in_one;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;import net.minecraftforge.registries.RegistryObject;

public class Mod_items {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, all_in_one.MOD_ID);

    public static final RegistryObject<Item> MINING_GLASSES = ITEMS.register("miningglasses",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus){
        ITEMS.register(eventBus);
    }
}
