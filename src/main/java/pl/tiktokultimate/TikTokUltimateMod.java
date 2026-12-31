package pl.tiktokultimate;

import net.fabricmc.api.ModInitializer;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

public class TikTokUltimateMod implements ModInitializer {
    public static final String MOD_ID = "tiktokultimate";

    public static Item KARAMBIT;
    public static Item KARAMBIT_RED;
    public static Item KARAMBIT_GOLD;
    public static Item BUTTERFLY_KNIFE;
    public static Item M9_BAYONET;
    public static Item NEON_KNIFE;

    private static Item register(String name) {
        return Registry.register(
            Registries.ITEM,
            Identifier.of(MOD_ID, name),
            new Item(new Item.Settings().maxCount(1))
        );
    }

    @Override
    public void onInitialize() {
        KARAMBIT = register("karambit");
        KARAMBIT_RED = register("karambit_red");
        KARAMBIT_GOLD = register("karambit_gold");
        BUTTERFLY_KNIFE = register("butterfly_knife");
        M9_BAYONET = register("m9_bayonet");
        NEON_KNIFE = register("neon_knife");
    }
}
