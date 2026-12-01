package com.xiaobaih2o.inkreverie.item;

import com.xiaobaih2o.inkreverie.Inkreverie;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.util.Identifier;


public class ModItems {

    public static final Item First_item = registerItems("first_item", new Item(new Item.Settings()));

    private static Item registerItems(String id, Item item){
        return Registry.register(Registries.ITEM, Identifier.of(Inkreverie.MOD_ID, id), item);
    }

    public static void registerModItems(){
        Inkreverie.LOGGER.info("Registering Items");
    }
}
